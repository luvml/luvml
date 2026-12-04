package luvml;

import luvx.Prop_I;

/** A DOM property with no attribute, set on the live element: {@code input(typeCheckbox(), domProp("indeterminate", true))}. */
public final class Prop implements Prop_I<Prop> {
    private final String property;
    private final Object value;

    public Prop(String property, Object value) {
        this.property = property;
        this.value = value;
    }

    @Override public String name() { return "prop:" + property; }
    @Override public String property() { return property; }
    @Override public Object propertyValue() { return value; }
    @Override public Prop self() { return this; }
    @Override public String toString() { return name() + "=" + value; }
}
