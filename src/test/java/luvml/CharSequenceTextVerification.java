package luvml;

import static luvml.A.*;
import static luvml.E.*;

import luvml.o.HtmlRenderer;

/**
 * class_(..) and styleAttr(..) write a CharSequence's characters, not its toString(): an enum that is a CharSequence
 * (a luvs CssClass) has toString() as its bare name, so class_(btn_primary) wrote btn_primary while luvs wrote .btn-primary.
 */
public class CharSequenceTextVerification {
    enum Cls implements luvx.NamedEnumCharSeq {
        btn_primary, card;

        @Override
        public String delegatedCharSeqVal() { return name().replace('_', '-'); }
    }

    static int failures;

    static void check(String what, Object actual, String expected) {
        var got = actual instanceof luvx.Frag_I<?> f ? HtmlRenderer.asString(f) : String.valueOf(actual);
        var ok = got.equals(expected);
        if (!ok) failures++;
        System.out.println((ok ? "PASS  " : "FAIL  ") + what + " -> " + got);
    }

    public static void main(String[] args) {
        check("an enum's text, not its name", p(class_(Cls.btn_primary, Cls.card)), "<p class=\"btn-primary card\"></p>");
        check("strings as before", p(class_("a b", "c")), "<p class=\"a b c\"></p>");
        check("mixed", p(class_(Cls.btn_primary, "x")), "<p class=\"btn-primary x\"></p>");
        check("styleAttr joins with a space", p(styleAttr("color: red;", "padding: 0;")), "<p style=\"color: red; padding: 0;\"></p>");
        System.out.println(failures == 0 ? "all CharSequence text checks passed" : failures + " FAILED");
        if (failures > 0) System.exit(1);
    }
}
