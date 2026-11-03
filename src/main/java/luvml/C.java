package luvml;

import luvml.element.BlockRawTextElement;

import java.util.Arrays;
import java.util.stream.Collectors;
import static java.util.stream.Collectors.joining;
import java.util.stream.Stream;

public class C {
    public static HtmlAttribute classAttr(CharSequence ... cs) {
        return class_(cs);
    }
    
    // PROTOTYPE compile-time catch: a fragment as the first argument binds here, and the result type is not a fragment.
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
            Stream.of(cs).map(__->__.toString()).toArray(String[]::new)
        );
    }
    
    public static HtmlAttribute spaceSeparatedAttrVals(String attrName, String ... vals){
        var valsStr = vals==null?"":Stream.of(vals)
                .filter(__->__!=null && !__.isBlank())
                .flatMap(__->Stream.of(__.strip().split("\\s+")))
                .distinct()
                .collect(joining(" "));
        return strAttr(attrName,valsStr);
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
        String styleValue = Arrays.stream(properties)
            .map(e->e.toString())
            .collect(Collectors.joining(" "));
        return new HtmlAttribute("style", styleValue);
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
