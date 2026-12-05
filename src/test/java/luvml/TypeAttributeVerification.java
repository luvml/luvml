package luvml;

import static luvml.A.*;
import static luvml.E.*;

import luvml.o.HtmlRenderer;

/** type(String) takes any value; typeText() and the other input-type helpers are unchanged. */
public class TypeAttributeVerification {
    static int failures;

    static void check(String expected, luvx.Frag_I<?> frag) {
        var html = HtmlRenderer.asString(frag);
        var ok = html.equals(expected);
        System.out.println((ok ? "PASS  " : "FAIL  ") + html + (ok ? "" : "   expected " + expected));
        if (!ok) failures++;
    }

    public static void main(String[] args) {
        check("<script type=\"application/json\">{\"a\":1}</script>", script(type("application/json"), "{\"a\":1}"));
        check("<input type=\"text\" />", input(type("text")));
        check("<input type=\"text\" />", input(typeText()));
        System.out.println(failures == 0 ? "all type attribute checks passed" : failures + " FAILED");
        if (failures > 0) System.exit(1);
    }
}
