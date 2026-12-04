package luvml;

import java.util.function.Consumer;
import luvx.Listener_I;

/** An event listener in the tree: {@code button(onclick(() -> count++), "+")}. Not markup; see {@link luvx.Behavior_I}. */
public final class Listener implements Listener_I<Listener> {
    private final String event;
    private final Consumer<DomEvent> handler;

    public Listener(String event, Consumer<DomEvent> handler) {
        this.event = event;
        this.handler = handler;
    }

    public static Listener of(String event, Runnable handler) {
        return new Listener(event, e -> handler.run());
    }

    public static Listener of(String event, Consumer<DomEvent> handler) {
        return new Listener(event, handler);
    }

    @Override public String name() { return "on" + event; }
    @Override public String event() { return event; }
    @Override public void handle(Object event) { handler.accept((DomEvent) event); }
    @Override public Listener self() { return this; }
    @Override public String toString() { return name() + "=<listener>"; }
}
