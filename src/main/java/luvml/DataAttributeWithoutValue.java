package luvml;

/**
 * What {@code data("user-id")} returns: nothing usable. A {@code data-*} attribute needs a value,
 * {@code data("user-id", "7")}, and the {@code <data>} element needs its value attribute,
 * {@code data(value("8"), "Eight")}. This type fits in no element, so the mistake is a compile error
 * instead of a silent {@code <data>user-id</data>}.
 */
public final class DataAttributeWithoutValue {
    private DataAttributeWithoutValue() {}
}
