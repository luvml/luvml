package luvml;

import static luvml.A.*;
import static luvml.E.*;

import luvml.o.HtmlRenderer;

/** spellcheck, draggable and aria-hidden take "true"/"false"; checked, hidden and the other boolean attributes are present or absent. */
public class TrueFalseAttributeVerification {
    static int failures;

    static void check(String expected, luvx.Frag_I<?> frag) {
        var html = HtmlRenderer.asString(frag);
        var ok = html.equals(expected);
        System.out.println((ok ? "PASS  " : "FAIL  ") + html + (ok ? "" : "   expected " + expected));
        if (!ok) failures++;
    }

    public static void main(String[] args) {
        check("<textarea spellcheck=\"false\"></textarea>", textarea(spellcheck(false)));
        check("<textarea spellcheck=\"true\"></textarea>", textarea(spellcheck()));
        check("<textarea spellcheck=\"true\"></textarea>", textarea(spellcheck(true)));
        check("<div draggable=\"false\"></div>", div(draggable(false)));
        check("<div draggable=\"true\"></div>", div(draggable()));
        check("<span aria-hidden=\"true\"></span>", span(ariaHidden()));
        check("<span aria-hidden=\"false\"></span>", span(ariaHidden(false)));
        check("<input type=\"checkbox\" />", input(typeCheckbox(), checked(false)));
        check("<input type=\"checkbox\" checked=\"checked\" />", input(typeCheckbox(), checked()));
        check("<div hidden=\"hidden\"></div>", div(hidden()));
        System.out.println(failures == 0 ? "all true/false attribute checks passed" : failures + " FAILED");
        if (failures > 0) System.exit(1);
    }
}
