package luvml;

import static luvml.A.*;
import static luvml.E.*;
import static luvml.Frags.*;

import java.util.List;

/**
 * Calls that compiled before the first-and-rest overload (ul(first, collection)). Compile this file against the E.java
 * before and after the generator change; `javap -c -p` of both must show the same invoke lines
 * (see ListOverloadVerification for the command). It is not run.
 */
class ListOverloadBefore {
    static Object calls(List<luvx.Frag_I<?>> list, luvx.Frag_I<?> one, String s) {
        return List.of(
            ul(),
            ul(li("a")),
            ul(li("a"), li("b")),
            ul(id("l"), li("a")),
            ul(id("l"), class_("c"), li("a")),
            ul(list),
            ul(one, one),
            ul(one, one, one),
            ul(s),
            ul(s, s),
            ul("a", "b"),
            ul(li(), "text"),
            ul(frags(list)),
            ul(id("l"), frags(list)),
            div(id("d"), p("x")),
            div(list),
            span("a", "b"),
            span(id("s"), em("e")));
    }
}
