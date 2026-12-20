# luvml

**A type-safe, fluent, composable Java DSL for generating HTML/XHTML — Java code mirrors the (X)HTML syntax it produces almost exactly.**

```java
import static luvml.E.*;       // elements
import static luvml.A.*;       // attributes
import static luvml.Frags.*;   // frags(), if_()
import static luvml.D.*;       // doctypes
import luvml.o.HtmlRenderer;

var page = frags(html5(),
    html(
        head(meta(charset("UTF-8")), title("Hello")),
        body(
            div(id("app"),
                h1("Hello World"),
                p("Built with ", strong("luvml"), ".")))));

System.out.println(HtmlRenderer.asString(page));
```

```html
<!DOCTYPE html><html><head><meta charset="UTF-8" /><title>Hello</title></head><body><div id="app"><h1>Hello World</h1><p>Built with <strong>luvml</strong>.</p></div></body></html>
```

```xml
<dependency>
    <groupId>io.github.luvml</groupId>
    <artifactId>luvml</artifactId>
    <version>2.8</version>
</dependency>
```

**Requires:** JDK 21+. Apart from luvml's own small foundation modules it brings no dependencies.

## It is just Java

Loops, conditions, methods and composition work as they do everywhere else in your code. A component is a method that returns a fragment:

```java
record Task(String name, boolean done) {}

static Frag_I<?> taskList(List<Task> tasks) {
    return ul(class_("tasks"),
        frags(tasks.stream().map(t ->
            li(if_(t.done(), () -> class_("done")), t.name()))));
}
```

`taskList(List.of(new Task("Write", true), new Task("Test", false)))` renders `<ul class="tasks"><li class="done">Write</li><li>Test</li></ul>`. The return type is `luvx.Frag_I`.

## Why luvml?

- **Type-safe** — an element or attribute that doesn't exist in HTML is a compile error, not a typo you find at runtime. Every element of the HTML standard and every attribute of HTML and WAI-ARIA 1.2 has its function; a test checks the attributes against the standards' own lists.
- **IDE-native** — rename-symbol, find-all-references and ctrl+click work on tags and attributes the same way they work on any other Java identifier.
- **No template syntax** — there is no second language to learn, and no template to keep in step with the code that fills it.
- **Safe text** — content is escaped when it is rendered. `T.raw(...)` is the explicit way out for text you already trust.

## Core Concepts

Static imports give the compact, HTML-like reading order:

```java
import static luvml.E.*;      // Elements and text: div(), span(), p(), a(), text() ...
import static luvml.A.*;      // Attributes: id(), class_(), href(), ...
import static luvml.Frags.*;  // Groups and conditions: frags(), if_(), dynamicFrag()
import static luvml.D.*;      // Doctypes: html5(), xhtml1_1()
import static luvml.T.*;      // Rare nodes: raw(), comment(), CDATA
```

Attributes go first, then children; strings and elements mix freely in one call. A few HTML names collide with Java keywords or with each other, so they carry a trailing underscore or a small rename: `class_` for the `class` attribute, `for_` for `for`, and `titleAttr(...)` for the tooltip, because `title(...)` is the `<title>` element.

## In the browser

The same view can run in the page. Event functions are Java listeners, and [luvtea](https://github.com/luvml/luvtea) (luvml compiled to JavaScript with TeaVM) redraws the view after each one:

```java
class Counter {
    int count;
    Frag_I<?> view() {
        return div(p("Count: " + count), button(onclick(() -> count++), "+"));
    }
}
```

A string renderer leaves listeners out, so the server can render this view and the browser can take it over.

## Documentation

- [`luvml_tutorial.md`](luvml_tutorial.md) — the full tutorial: every concept, the naming rules, escape hatches, rendering, custom elements.
- [`ai-expectations.md`](ai-expectations.md) — where the API differs from what a coding agent (or a person) writes by guess. Read it when something surprises you.
- [`luvml_internals.md`](luvml_internals.md) — the `Frag_I` hierarchy and its exhaustive pattern matching, for writing a renderer or a parser.
- [`PERFORMANCE.md`](PERFORMANCE.md) — the measurements.

## Performance

luvml streams directly to its output instead of concatenating strings, and holds its own against comparable Java HTML libraries — competitive with, and on one real workload faster than, htmlflow. We've never chased raw throughput as a priority (our own real sites built with luvml are already snappy), but it's been measured honestly and improved where it mattered. Full numbers, method, and why performance was never the main focus: **[PERFORMANCE.md](PERFORMANCE.md)**.

## What people are saying

> "It's interesting to see the JavalinVue philosophy taken to its logical conclusion with full type-safety."
>
> — David Åse ([@tipsy](https://github.com/tipsy)), creator of [Javalin](https://javalin.io) and [j2html](https://github.com/tipsy/j2html), on [luvml's origin story](https://github.com/javalin/javalin/issues/2582#issuecomment-4255228002)

## Related Projects

- **[luvs](https://github.com/luvml/luvs)** — type-safe CSS generation, the same DSL approach applied to stylesheets. Use luvs 2.6 with luvml 2.7.
- **[luvtea](https://github.com/luvml/luvtea)** — luvml in the browser, through TeaVM
- **[luvue](https://github.com/luvml/luvue)** — type-safe Vue.js template directives on top of luvml
- **[luvml-jsoup](https://github.com/luvml/luvml-jsoup)** — parse arbitrary HTML with JSoup, then work with it as luvml's typed DSL
- **[luvdocx](https://github.com/luvml/luvdocx)** — the same fluent-DSL idea, applied to DOCX generation via docx4j
- **[luvjfx](https://github.com/luvml/luvjfx)** — a construction DSL in the same spirit, for JavaFX
- **[luvx-base](https://github.com/luvml/luvx-base)** — the foundation luvml is built on

All of them are listed, with their state, on the [organisation page](https://github.com/luvml).

## License

Apache License 2.0 — see [LICENSE](LICENSE).
