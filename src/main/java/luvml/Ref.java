package luvml;

/**
 * A reference to the element a render created or kept, for what the tree cannot say (focus, scrolling, reading a
 * file input). {@code var keys = new Ref<HTMLTextAreaElement>(); ... textarea(ref(keys)); ... keys.get().focus();}
 * Set after every render; null before the first one and on a server.
 */
public final class Ref<T> {
    T node;

    public T get() { return node; }

    @SuppressWarnings("unchecked")
    void set(Object liveNode) { this.node = (T) liveNode; }
}
