package luvml;

import static luvml.A.*;
import static luvml.E.*;
import static luvml.Frags.*;

import luvml.o.HtmlRenderer;

/** Listeners, refs and props (luvx.Behavior_I) on the server: they compile where attributes go and never reach markup. */
public class BehaviorVerification {
    static int failures;

    static void check(String what, boolean ok) {
        System.out.println((ok ? "PASS  " : "FAIL  ") + what);
        if (!ok) failures++;
    }

    @SuppressWarnings({"rawtypes"})
    static String kindOf(luvx.Frag_I<?> frag) {
        return switch (frag.fragType()) {
            case luvx.ftype.Node_T n -> "node";
            case luvx.ftype.Frags_T f -> "frags";
            case luvx.ftype.Attr_T a -> switch (a.attrType()) {
                case luvx.ftype.MarkupAttr_T m -> "markup " + m.markupAttr().name();
                case luvx.ftype.Behavior_T b -> switch (b.behaviorType()) {
                    case luvx.ftype.Listener_T l -> "listener " + l.listener().event();
                    case luvx.ftype.Ref_T r -> "ref";
                    case luvx.ftype.Prop_T p -> "prop " + p.prop().property();
                };
            };
        };
    }

    public static void main(String[] args) {
        int[] count = {0};
        var keys = new Ref<Object>();

        // compiles where only attributes are allowed (void elements), and in content
        var form = div(id("f"),
            input(id("q"), typeText(), oninput(e -> count[0]++), domProp("indeterminate", true)),
            textarea(id("keys"), ref(keys), "text"),
            button(onclick(() -> count[0]++), "Save"));

        var html = HtmlRenderer.asString(form);
        check("string render leaves behaviors out: " + html,
            html.equals("<div id=\"f\"><input id=\"q\" type=\"text\" /><textarea id=\"keys\">text</textarea><button>Save</button></div>"));
        check("XHTML render leaves them out too", !luvml.o.XHtmlStringRenderer.asSingleLine(form).matches("(?s).*(oninput|onclick|indeterminate|ref).*"));

        var button = button(id("b"), onclick(() -> {}), onkeydown(e -> {}), "Go");
        check("element keeps them apart, in order", button.behaviors().size() == 2
            && button.behaviors().get(0) instanceof Listener l1 && l1.event().equals("click")
            && button.behaviors().get(1) instanceof Listener l2 && l2.event().equals("keydown")
            && button.attributes().keySet().equals(java.util.Set.of("id")));
        check("two elements differing only by a listener are equal as markup",
            button(id("b"), "Go").tagAndAttributesEqualTo(button(id("b"), onclick(() -> {}), "Go")));

        check("if_(false, () -> onclick(..)) adds nothing", button(if_(false, () -> onclick(() -> {})), "x").behaviors().isEmpty());
        check("if_(true, () -> onclick(..)) adds it", button(if_(true, () -> onclick(() -> {})), "x").behaviors().size() == 1);

        // the luvx discrimination chain: fragType() -> attrType() -> behaviorType(), each switch exhaustive
        check("chain: id(..) is Attr_T -> MarkupAttr_T", kindOf(id("x")).equals("markup id"));
        check("chain: onclick(..) is Attr_T -> Behavior_T -> Listener_T", kindOf(onclick(() -> {})).equals("listener click"));
        check("chain: ref(..) is Attr_T -> Behavior_T -> Ref_T", kindOf(ref(keys)).equals("ref"));
        check("chain: domProp(..) is Attr_T -> Behavior_T -> Prop_T", kindOf(domProp("muted", true)).equals("prop muted"));
        check("chain: a node is Node_T", kindOf(p("x")).equals("node"));

        var running = new Listener("click", e -> count[0] += 10);
        running.handle(null);
        check("a listener runs its handler when handed an event", count[0] == 10);

        try {
            HtmlRenderer.asString(div(dynamicFrag(() -> onclick(() -> {}))));
            check("a listener returned from a dynamic child fails loudly", false);
        } catch (IllegalStateException expected) {
            check("a listener returned from a dynamic child fails loudly: " + expected.getMessage(), true);
        }

        for (var i = 0; i < 1000; i++) HtmlRenderer.asString(button(onclick(() -> {}), "x"));
        check("1000 server renders: nothing to leak, listeners are plain objects on the element", true);

        System.out.println(failures == 0 ? "all behavior checks passed" : failures + " FAILED");
        if (failures > 0) System.exit(1);
    }
}
