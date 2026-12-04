package luvml;

import luvx.Ref_I;

/** The attribute that fills a {@link Ref}: what {@code A.ref(r)} returns. No markup. */
public final class RefAttr implements Ref_I<RefAttr> {
    final Ref<?> ref;

    public RefAttr(Ref<?> ref) { this.ref = ref; }

    @Override public String name() { return "ref"; }
    @Override public void attach(Object liveNode) { ref.set(liveNode); }
    @Override public RefAttr self() { return this; }
    @Override public String toString() { return "ref=<ref>"; }
}
