package luvml;

import java.util.stream.Stream;

import static java.util.stream.Collectors.joining;

/** class_ and the other space separated attributes no longer use a regular expression; the output must equal the old regex version. */
public class SpaceSeparatedAttrValsVerification {
    static int failures;

    static String old(String... vals) {
        return vals == null ? "" : Stream.of(vals)
                .filter(__ -> __ != null && !__.isBlank())
                .flatMap(__ -> Stream.of(__.strip().split("\\s+")))
                .distinct()
                .collect(joining(" "));
    }

    static void check(String... vals) {
        var expected = old(vals);
        var actual = C.spaceSeparatedAttrVals("class", vals).toString();
        var ok = actual.equals(C.strAttr("class", expected).toString());
        if (!ok) failures++;
        System.out.println((ok ? "PASS  " : "FAIL  ") + java.util.Arrays.toString(vals) + " -> " + actual);
    }

    public static void main(String[] args) {
        check((String[]) null);
        check();
        check("");
        check((String) null);
        check(null, "a", null);
        check("a");
        check("a b c");
        check("  a  b  ");
        check("a\tb\nc\rd\fe\u000Bf");
        check("\t\n a \n\t");
        check("a a b a");
        check("a", "b", "a", "c b");
        check("a", "", "  ", "\t\n", "b");
        check("a b", "c d", " e ", "f\u001Cg", "\u001Ch\u001D");
        check("a-b_c:d", "w-1/2", "hover:bg-red", "a\r\nb");
        check("\"q\"", "<x>", "a&b");
        check("\u000Ba\u000B", "\fb\f", "c\u000B\fd");
        check("a  ", "  a", " a ");
        System.out.println(failures == 0 ? "all space separated attribute checks passed" : failures + " FAILED");
        if (failures > 0) System.exit(1);
    }
}
