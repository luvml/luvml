package luvml;

import luvx.Attr_I;

/**
 * What {@code if_(false, () -> someAttribute())} returns: an attribute that is not there. Elements skip it, so the
 * conditional form works wherever an attribute is accepted, including void elements such as {@code input(...)}.
 */
public final class NoAttribute implements Attr_I<NoAttribute> {
    static final NoAttribute INSTANCE = new NoAttribute();
    private NoAttribute() {}
    @Override public String name() { return ""; }
    @Override public String value() { return ""; }
    @Override public NoAttribute self() { return this; }
    @Override public String toString() { return ""; }
}
