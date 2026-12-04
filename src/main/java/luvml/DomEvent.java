package luvml;

/**
 * The event a listener receives, owned by luvml so that view code shared with a server does not name any
 * browser API. luvtea implements it in the browser; on a server no event ever happens.
 * {@code input(oninput(e -> text = e.value()))}, {@code input(typeCheckbox(), onchange(e -> on = e.checked()))}.
 */
public interface DomEvent {
    /** {@code event.target.value}: what is in the input, textarea or select the event came from. */
    String value();
    /** {@code event.target.checked}. */
    boolean checked();
    /** {@code event.key} for keyboard events ("Enter", "a"), otherwise "". */
    String key();
    void preventDefault();
    void stopPropagation();
    /** The browser's own event object, for anything else: cast it to the TeaVM type you need. */
    Object raw();
}
