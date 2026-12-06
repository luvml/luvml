package luvml;

import luvml.element.BlockRawTextElement;

import java.util.LinkedHashSet;
import java.util.stream.Stream;

public class C {
    public static HtmlAttribute classAttr(CharSequence ... cs) {
        return class_(cs);
    }
    
    // Compile-time catch: a fragment as the first argument binds here, and the result type is not a fragment.
    @Deprecated(forRemoval = true)
    public static FragmentPassedAsText classAttr(luvx.Frag_I<?> fragment, CharSequence... more) { throw FragmentPassedAsText.error("classAttr(...)"); }
    @Deprecated(forRemoval = true)
    public static FragmentPassedAsText class_(luvx.Frag_I<?> fragment, CharSequence... more) { throw FragmentPassedAsText.error("class_(...)"); }
    @Deprecated(forRemoval = true)
    public static FragmentPassedAsText styleAttr(luvx.Frag_I<?> fragment, CharSequence... more) { throw FragmentPassedAsText.error("styleAttr(...)"); }

    public static HtmlAttribute class_(CharSequence ... cs) {
        if(cs==null)return strAttr("class", "");
        luvx.NameOnlyCharSeq.requireText(cs, "class_(...)");
        return spaceSeparatedAttrVals("class",
            Stream.of(cs).map(C::text).toArray(String[]::new)
        );
    }

    /** The characters of a CharSequence: an enum that is one (a luvs CssClass) has toString() as its bare name, so its text is read instead. */
    static String text(CharSequence cs) {
        return cs instanceof luvx.DelegatedCharSeq d ? d.delegatedCharSeqVal() : cs.toString();
    }
    
    public static HtmlAttribute spaceSeparatedAttrVals(String attrName, String ... vals){
        var names = new LinkedHashSet<String>();
        if (vals != null) for (var v : vals) {
            if (v == null || v.isBlank()) continue;
            var s = v.strip();
            for (int i = 0, from = 0; i <= s.length(); i++) {
                if (i < s.length() && " \t\n\u000B\f\r".indexOf(s.charAt(i)) < 0) continue;
                if (i > from) names.add(s.substring(from, i));
                from = i + 1;
            }
        }
        return strAttr(attrName, String.join(" ", names));
    }
    
    public static HtmlAttribute strAttr(String attr, String val){
        return new HtmlAttribute(attr, val);
    }
     
    /**
     * Creates an luvml HtmlAttribute for inline styles.
     * @param properties The CSS properties to apply inline.
     */
    public static HtmlAttribute styleAttr(CharSequence ... properties) {
        luvx.NameOnlyCharSeq.requireText(properties, "styleAttr(...)");
        var styleValue = new StringBuilder(); // a loop, not Collectors: under TeaVM 0.17 Collectors can crash the build (luvs TeaVmFriendlyTest)
        for (var i = 0; i < properties.length; i++) styleValue.append(i > 0 ? " " : "").append(text(properties[i]));
        return new HtmlAttribute("style", styleValue.toString());
    }

    /**
     * Creates a &lt;style&gt; element with CSS content.
     * Accepts CharSequence for type-safe integration with CSS DSL.
     *
     * @param cssContent CSS rules or Style objects from luvs
     * @return BlockRawTextElement representing &lt;style&gt; tag
     */
    public static BlockRawTextElement styleEle(CharSequence... cssContent) {
        return new BlockRawTextElement("style").addContent(cssContent);
    }

}
