package luvml;

import luvx.Frag_I;
import luvx.Frags_I;

import java.util.*;
import java.util.function.Supplier;
import java.util.stream.Stream;
import static luvml.A.stringAttribute;
import static luvml.T.comment;
import static luvml.E.text;
import luvx.Attr_I;
import luvx.Node_I;

/**
 * Concrete implementation of a fragment collection.
 * This class holds a list of fragments that can be rendered together.
 * 
 * Usage examples:
 * - Group multiple elements without a wrapper container
 * - Return multiple fragments from a single method
 * - Build complex document structures incrementally
 * 
 * Factory method usage:
 * - Frags.of(element1, element2, element3)
 * - Frags.of(fragmentList)
 * - Frags.empty()
 */
public final class Frags<T extends Frag_I<?>> implements Frags_I<Frags<T>> {

    private final ArrayList<T> fragments = new ArrayList<>();

    @Override
    public List<Frag_I> fragments() {
        return Collections.unmodifiableList((List) fragments);
    }
    
    /**
     * Type-safe access to fragments with proper generic type.
     */
    public List<T> typedFragments() {
        return Collections.unmodifiableList(fragments);
    }

    @Override
    public Frags<T> self() {
        return this;
    }
    
    @SafeVarargs
    public final Frags<T> add(T... moreFragments) {
        for (var f : moreFragments) {
            fragments.add(f);
        }
        return this;
    }
    
    
    public final Frags<T> add(Iterable<T> moreFragments) {
        for (var f : moreFragments) {
            fragments.add(f);
        }
        return this;
    }
    
    
    public final Frags<T> add(Stream<T> moreFragments) {
        moreFragments.forEach((e)->fragments.add(e));
        
        return this;
    }
    
    public final Frags<T> add(String ... txtFrags){
        for (var f : txtFrags) {
            fragments.add((T)text(f));
        }
        return this;
    }
    
    public final Frags<T> ____(String ... frags){return add(frags);}

    /** Strings and fragments mixed. Any other CharSequence (a CssClass, CssRules, a StringBuilder) is refused. */
    @SuppressWarnings("unchecked")
    public final Frags<T> ____(CharSequence ... parts){
        for (int i = 0; i < parts.length; i++) {
            var p = parts[i];
            if (p == null || p instanceof String) fragments.add((T) text((String) p));
            else if (p instanceof Frag_I<?> f) fragments.add((T) f);
            else throw new IllegalArgumentException("frags(...) argument " + (i + 1) + " is a " + p.getClass().getSimpleName()
                + " (" + p + "). Fragments take strings and fragments only"
                + (p instanceof Enum<?> ? "; a CSS class goes in class_(...)." : "."));
        }
        return this;
    }
    public final Frags<T> ____(Iterable<T> frags){return add(frags);}
    public final Frags<T> ____(T ... frags){return add(frags);}

    // Static factory methods
    
    /**
     * Creates a typed fragment collection from multiple fragments.
     */
    @SafeVarargs
    public static <T extends Frag_I<?>> Frags<T> of(T... fragments) {
        return new Frags<T>().add(fragments);
    }
    
    // The frags(...) factories return Frags<Frag_I<?>> rather than inferring a type from the arguments: an inferred
    // type was often an internal class (MutableVoidElement_A<...>), which made `return frags(meta(..), link(..))`
    // fail with "not accessible", and pinned `var h = frags(meta(..))` so a later h.____(title(..)) was rejected.
    // For a precisely typed collection use Frags.of(...).

    public static Frags<Frag_I<?>> frags() {
        return new Frags<>();
    }

    public static Frags<Frag_I<?>> frags(Frag_I<?>... fragments) {
        return new Frags<Frag_I<?>>().add(fragments);
    }

    /** Strings and fragments mixed, as in element content: frags("Signed in as ", strong(name)). */
    public static Frags<Frag_I<?>> frags(CharSequence... parts) {
        return new Frags<Frag_I<?>>().____(parts);
    }

    public static Frags<Frag_I<?>> frags(Stream<? extends Frag_I> fragments){
        var f = new Frags<Frag_I<?>>();
        fragments.forEach(x -> f.fragments.add((Frag_I<?>) x));
        return f;
    }

    public static Frags<Frag_I<?>> frags(Iterable<? extends Frag_I> fragments){
        var f = new Frags<Frag_I<?>>();
        for (var x : fragments) f.fragments.add((Frag_I<?>) x);
        return f;
    }
    
    /**
     * Creates an empty typed fragment collection.
     */
    public static <T extends Frag_I<?>> Frags<T> empty() {
        return new Frags<>();
    }
    
    /**
     * Conditional fragment. When the condition is false nothing is emitted at all.
     * Attributes are fragments too, so this covers conditional attributes as well as
     * conditional elements - there is no separate attribute form.
     *
     * <pre>
     * div(if_(loggedIn, () -&gt; p("Welcome back")))
     * a(href(u), if_(current, () -&gt; class_("sidebar_on")), text(s))
     * </pre>
     */
    /** A child evaluated again on every render (and every morph in the browser). Same as {@link DynamicFrag#dynamicFrag}, here because the tutorial's import block names it. */
    public static DynamicFrag dynamicFrag(Supplier<Frag_I> dynamicFrag) {
        return DynamicFrag.dynamicFrag(dynamicFrag);
    }

    public static Frags_I if_(boolean condition, Supplier<? extends Frag_I> frag){
        if(condition)return frags((Frag_I)frag.get());
        return frags();
    }

    /** Conditional attribute: an attribute when true, nothing when false. Works in void elements too:
     *  input(typeCheckbox(), if_(on, () -> checked())). */
    @SuppressWarnings("unchecked")
    public static Attr_I<?> if_(boolean condition, AttrSupplier attr){
        return condition ? attr.get() : NoAttribute.INSTANCE;
    }

    public static Frags_I optionalAttr(String attrType, Supplier<String> attrValue){
        String attrVal = null;
        if(attrValue!=null)
            attrVal = attrValue.get();
        if(attrVal==null || attrVal.isBlank()) 
            return frags(comment((attrType==null?"null":attrType)+"=null")); 
        // luvml will automatically push this to body of the node
        if(attrType==null || attrType.isBlank()) {
            return frags(comment("null="+attrVal )); 
        }
            
        return frags(stringAttribute(attrType,attrVal));
    }
    
    
}