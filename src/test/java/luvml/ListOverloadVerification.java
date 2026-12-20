package luvml;

import static luvml.A.*;
import static luvml.E.*;

import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashSet;
import java.util.stream.Stream;
import luvml.element.BlockContainerElement;

/**
 * ul(id("l"), rows). Run with main.
 * The proof that nothing else changed: compile ListOverloadBefore against the old and the new E.java and
 * compare `javap -c -p luvml.ListOverloadBefore` (the invoke lines must be identical).
 */
public class ListOverloadVerification {
    static int failures;

    static void check(String what, Object actual, String expected) {
        boolean ok = expected.equals(String.valueOf(actual));
        System.out.println((ok ? "PASS  " : "FAIL  ") + what + (ok ? "" : "  got: " + actual));
        if (!ok) failures++;
    }

    public static void main(String[] args) {
        List<luvx.Frag_I<?>> plain = new ArrayList<>(List.of(li("a"), li("b")));
        var rows = Stream.of("x", "y").map(s -> li(s)).toList();   // List<BlockContainerElement>

        String expected = "<ul id=\"l\"><li>a</li><li>b</li></ul>";
        check("ul(attr, List<Frag_I<?>>)", render(ul(id("l"), plain)), expected);
        check("ul(attr, List<BlockContainerElement>)", render(ul(id("l"), rows)), "<ul id=\"l\"><li>x</li><li>y</li></ul>");
        check("ul(attr, Set)", render(ul(id("l"), new LinkedHashSet<>(rows))), "<ul id=\"l\"><li>x</li><li>y</li></ul>");
        check("ul(li, List) first child, then list", render(ul(li("0"), rows)), "<ul><li>0</li><li>x</li><li>y</li></ul>");
        check("ul(attr, empty list)", render(ul(id("l"), List.<BlockContainerElement>of())), "<ul id=\"l\"></ul>");
        check("span(attr, List) inline", render(span(class_("c"), List.of(em("a"), em("b")))), "<span class=\"c\"><em>a</em><em>b</em></span>");
        check("old: ul(attr, li)", render(ul(id("l"), li("a"))), "<ul id=\"l\"><li>a</li></ul>");
        check("old: ul(List<Frag_I<?>>)", render(ul(plain)), "<ul><li>a</li><li>b</li></ul>");
        try { ul(li("a"), null); check("2.7 behaviour: ul(x, null) throws NullPointerException", "no exception", "NullPointerException"); }
        catch (NullPointerException e) { check("2.7 behaviour: ul(x, null) throws NullPointerException from the varargs form", String.valueOf(e.getMessage()).contains("fragType"), "true"); }
        System.out.println(failures == 0 ? "ALL PASS" : failures + " FAILED");
        if (failures > 0) System.exit(1);
    }

    static String render(luvx.Frag_I<?> e) { return luvml.o.HtmlRenderer.asString(e); }
}
