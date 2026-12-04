package luvml.element;

import luvx.mutable.*;
import luvx.*;
import java.util.*;
import luvml.*;

abstract class MutableElement_A<I extends MutableElement_A<I>> implements MutableElement_I<I>{
    
    final String tagName;
    final Map<String, String> attributes = new LinkedHashMap<>();
    // Listeners, refs and DOM properties: attributes with no markup, kept apart so that no markup renderer sees them.
    private List<Behavior_I<?>> behaviors = List.of();
    
    protected MutableElement_A(String tagName) {
        this.tagName = tagName;
    }
    
    MutableElement_A(Class<? extends SemanticElement_I> clss) {
        this.tagName = SemanticElementTagNameClassNameMapping.objTagName(this, clss);
    }
    
    @Override
    public final String tagName() {
        return tagName;
    }
    
    @Override
    public final Map<String, String> attributes() {
        return Collections.unmodifiableMap(attributes);
    }
    
    @Override
    public final List<Behavior_I<?>> behaviors() {
        return behaviors;
    }

    @Override
    public final String attr(String name) {
        return attributes.get(name);
    }
        
    // Every attribute goes through here. class is the one attribute that holds several values, so a second
    // class_(..) on the same element ADDS its names: div(class_("card"), if_(on, () -> class_("on"))) gives
    // class="card on". Every other attribute keeps the last value given, as before.
    final void putAttribute(Attr_I<?> attr) {
        var name = attr.name();
        var value = attr.value();
        // A boolean attribute that is false (checked(false), selected(isAdmin) with isAdmin false) is absent in HTML:
        // never store it, and let it clear an earlier true one. 2.1 stored it as "" and rendered checked="".
        if (attr instanceof luvml.NoAttribute) return;                     // if_(false, () -> attribute)
        switch (attr.attrType()) {
            case luvx.ftype.Behavior_T<?> b -> {                          // a listener, ref or prop: no markup, kept apart
                if (behaviors.isEmpty()) behaviors = new ArrayList<>();
                behaviors.add(b.behavior());
                return;
            }
            case luvx.ftype.MarkupAttr_T<?> m -> { }
        }
        if (attr instanceof luvml.BooleanAttribute b && !b.isPresent()) { attributes.remove(name); return; }
        if ("class".equals(name) && value != null && !value.isEmpty()) {
            var existing = attributes.get(name);
            if (existing != null && !existing.isEmpty()) value = existing + " " + value;
        }
        attributes.put(name, value);
    }

    @Override
    public final I addAttributes(Attr_I<?>... attrs) {
        for (var attr : attrs) {
            putAttribute(attr);
        }
        return self();
    }
    
    @Override
    public final I addAttributes(Iterable<Attr_I<?>> attrs) {
        for (var attr : attrs) {
            putAttribute(attr);
        }
        return self();
    }

    @Override
    public I addAttribute(String name, String value) {
        return addAttributes(new HtmlAttribute(name, value));
    }
    
    /**
     * Sub-classes can override this and return values specific to their behavior, this applies to #displayType #elementTypeEnum #contexts
     * @return value as per tagName or empty if this tag is not a standard known html5 tag
     */
    public Set<ContentCategory> contentCategories() {
        var data = HtmlElementData.get(tagName);
        return data != null ? data.contentCategories() : Set.of();
    }

    public DisplayType displayType() {
        var data = HtmlElementData.get(tagName);
        return data != null ? data.displayType() : null;
    }

    public ElementType elementTypeEnum() {
        var data = HtmlElementData.get(tagName);
        return data != null ? data.elementType() : null;
    }

    public Set<Context> contexts() {
        var data = HtmlElementData.get(tagName);
        return data != null ? data.contexts() : Set.of();
    }

    @Override
    public I self() {
        return (I)this;
    }
    
    
}