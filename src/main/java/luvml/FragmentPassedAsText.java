package luvml;

/**
 * PROTOTYPE. Returned only by the deprecated overloads that catch a fragment passed where text belongs
 * ({@code class_(span(...))}, {@code style(div(...))}). It is neither a fragment nor a CharSequence, so the call it
 * appears in fails to compile, and the error names this type. Fix the call: a fragment is not a class name or a style.
 */
public final class FragmentPassedAsText {
    private FragmentPassedAsText() {}

    static IllegalArgumentException error(String where) {
        return new IllegalArgumentException(where + " expects text (class names or CSS), but got a fragment");
    }
}
