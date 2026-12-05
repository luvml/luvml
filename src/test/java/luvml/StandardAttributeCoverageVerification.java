package luvml;

import static luvml.A.*;
import static luvml.E.*;

import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Stream;
import luvml.o.HtmlRenderer;

/**
 * Every attribute of the HTML standard's attribute index (html.spec.whatwg.org/multipage/indices.html, 2026-12-05; color on
 * link left out on purpose) and of WAI-ARIA 1.2 (deprecated aria-dropeffect and aria-grabbed left out) has a helper in A under
 * the name a coding agent guesses: the attribute's own name in camelCase, Attr when an element has the same name, _ for Java
 * keywords. Then a few renders of the names that are easy to get wrong.
 */
public class StandardAttributeCoverageVerification {
    static final String HTML = "abbr accept accept-charset accesskey action allow allowfullscreen alpha alt as async autocapitalize autocomplete autocorrect autofocus autoplay blocking charset checked cite class closedby colorspace cols colspan command commandfor content contenteditable controls coords crossorigin customelementregistry data datetime decoding default defer dir dirname disabled download draggable enctype enterkeyhint fetchpriority for form formaction formenctype formmethod formnovalidate formtarget headers headingoffset headingreset height hidden high href hreflang http-equiv id imagesizes imagesrcset inert inputmode integrity is ismap itemid itemprop itemref itemscope itemtype kind label lang list loading loop low max maxlength media method min minlength multiple muted name nomodule nonce novalidate open optimum pattern ping placeholder playsinline popover popovertarget popovertargetaction poster preload readonly referrerpolicy rel required reversed rows rowspan sandbox scope selected shadowrootclonable shadowrootcustomelementregistry shadowrootdelegatesfocus shadowrootmode shadowrootserializable shadowrootslotassignment shape size sizes slot span spellcheck src srcdoc srclang srcset start step style switch tabindex target title translate type usemap value width wrap writingsuggestions";
    static final String ARIA = "aria-activedescendant aria-atomic aria-autocomplete aria-busy aria-checked aria-colcount aria-colindex aria-colspan aria-controls aria-current aria-describedby aria-details aria-disabled aria-errormessage aria-expanded aria-flowto aria-haspopup aria-hidden aria-invalid aria-keyshortcuts aria-label aria-labelledby aria-level aria-live aria-modal aria-multiline aria-multiselectable aria-orientation aria-owns aria-placeholder aria-posinset aria-pressed aria-readonly aria-relevant aria-required aria-roledescription aria-rowcount aria-rowindex aria-rowspan aria-selected aria-setsize aria-sort aria-valuemax aria-valuemin aria-valuenow aria-valuetext";
    static final String OTHERS = "role property controlslist";

    static int failures;

    public static void main(String[] args) {
        var names = Stream.of(HTML, ARIA, OTHERS).flatMap(s -> Arrays.stream(s.split(" "))).toList();
        var missing = new ArrayList<String>();
        for (var attr : names) if (!hasHelper(guess(attr))) missing.add(attr + " -> " + guess(attr));
        check(names.size() + " attribute names each have a helper", missing.isEmpty(), "missing: " + missing);

        render("cite on a quotation is the attribute", blockquote(citeAttr("https://x.org"), "Q"), "<blockquote cite=\"https://x.org\">Q</blockquote>");
        render("slot, abbr and data likewise", span(slotAttr("x"), "y"), "<span slot=\"x\">y</span>");
        render("... abbr", th(abbrAttr("Qty"), "Quantity"), "<th abbr=\"Qty\">Quantity</th>");
        render("... data on an object", object(dataAttr("/f.pdf")), "<object data=\"/f.pdf\"></object>");
        render("async and defer are boolean attributes", script(src("/x.js"), async(), defer()), "<script src=\"/x.js\" async=\"async\" defer=\"defer\"></script>");
        render("type takes any value", script(type("module"), src("/m.js")), "<script type=\"module\" src=\"/m.js\"></script>");
        render("ariaExpanded(true) and (false) are written out", div(ariaExpanded(true), ariaModal(false)), "<div aria-expanded=\"true\" aria-modal=\"false\"></div>");
        render("popover() and crossorigin() write the bare attribute (the auto / anonymous state)", div(popover(), "Menu"), "<div popover=\"\">Menu</div>");
        render("... crossorigin", script(src("/x.js"), crossorigin()), "<script src=\"/x.js\" crossorigin=\"\"></script>");
        render("hyphenated names also in snake_case, as luvs spells them", div(aria_label("Close"), aria_modal(true), aria_expanded(false)), "<div aria-label=\"Close\" aria-modal=\"true\" aria-expanded=\"false\"></div>");
        render("... http_equiv", meta(http_equiv("refresh"), content("5")), "<meta http-equiv=\"refresh\" content=\"5\" />");
        render("switch is a keyword: switch_()", input(typeCheckbox(), switch_()), "<input type=\"checkbox\" switch=\"switch\" />");
        render("srcdoc, sandbox, loading", iframe(srcdoc("<p>Hi</p>"), sandbox("allow-scripts"), loading("lazy")), "<iframe srcdoc=\"&lt;p&gt;Hi&lt;/p&gt;\" sandbox=\"allow-scripts\" loading=\"lazy\"></iframe>");
        render("property on an Open Graph meta", meta(property("og:title"), content("Hello")), "<meta property=\"og:title\" content=\"Hello\" />");
        check("no arbitrary no-argument form for multi-valued enums added later (ariaSort, ariaLive)", !hasNoArg("ariaSort") && !hasNoArg("ariaLive") && !hasNoArg("ariaCurrent"), "");

        System.out.println(failures == 0 ? "all standard attribute checks passed" : failures + " FAILED");
        if (failures > 0) System.exit(1);
    }

    static String guess(String attr) {
        var parts = attr.split("-");
        var b = new StringBuilder(parts[0]);
        for (var i = 1; i < parts.length; i++) b.append(Character.toUpperCase(parts[i].charAt(0))).append(parts[i].substring(1));
        var camel = b.toString();
        if (HtmlElementData.ALL_ELEMENTS.containsKey(attr)) return camel + "Attr";
        return switch (attr) {
            case "class", "for", "switch" -> camel + "_";
            case "default" -> "defaultAttr";
            default -> camel;
        };
    }

    static boolean hasHelper(String method) {
        return Arrays.stream(A.class.getMethods()).anyMatch(m -> m.getName().equals(method) && Modifier.isStatic(m.getModifiers()));
    }

    static boolean hasNoArg(String method) {
        return Arrays.stream(A.class.getMethods()).anyMatch(m -> m.getName().equals(method) && m.getParameterCount() == 0);
    }

    static void render(String what, luvx.Frag_I<?> frag, String want) {
        var got = HtmlRenderer.asString(frag).trim();
        check(what, got.equals(want), got);
    }

    static void check(String what, boolean ok, String detail) {
        if (!ok) failures++;
        System.out.println((ok ? "PASS  " : "FAIL  ") + what + (ok ? "" : "  " + detail));
    }
}
