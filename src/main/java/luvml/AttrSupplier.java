package luvml;

import luvx.Attr_I;

/** The lambda in {@code if_(cond, () -> checked())}. Its own type so that this if_ returns an attribute. */
@FunctionalInterface
public interface AttrSupplier {
    Attr_I<?> get();
}
