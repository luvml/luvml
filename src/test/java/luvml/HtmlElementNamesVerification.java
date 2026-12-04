package luvml;

import java.util.TreeSet;

/** HtmlElementNames must hold exactly the keys of HtmlElementData.ALL_ELEMENTS. */
public class HtmlElementNamesVerification {
    public static void main(String[] args) {
        var data = new TreeSet<>(HtmlElementData.ALL_ELEMENTS.keySet());
        var names = new TreeSet<>(HtmlElementNames.ALL);
        var guard = E.head(E.title("x")) != null;
        try { E.div(E.title("x")); guard = false; } catch (IllegalArgumentException expected) { }
        if (!guard) { System.out.println("FAIL  the <title> guard: head(title(..)) must pass, div(title(..)) must throw"); System.exit(1); }
        if (data.equals(names)) {
            System.out.println("HtmlElementNames matches HtmlElementData (" + names.size() + " elements); the <title> guard still works");
            return;
        }
        var onlyData = new TreeSet<>(data); onlyData.removeAll(names);
        var onlyNames = new TreeSet<>(names); onlyNames.removeAll(data);
        System.out.println("FAIL  only in HtmlElementData: " + onlyData + "   only in HtmlElementNames: " + onlyNames);
        System.exit(1);
    }
}
