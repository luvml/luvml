# LUVML Tutorial

A concise guide to LUVML (Luv Markup Language), a type-safe Java DSL for HTML/XML. The Java you write mirrors the HTML it produces.

> **Surprised by the API? Read [ai-expectations.md](ai-expectations.md), and add to it.** It lists each place where what an AI writes by instinct differs from what luvml / luvs does, with the workaround and a proposed fix. The aim is an API that can be written by guess.

## Maven co-ordinates
```
<dependency>
	<groupId>io.github.luvml</groupId>
	<artifactId>luvml</artifactId>
	<version>2.7</version>
</dependency>
```

GitHub repo: https://github.com/luvml/luvml. Related: **[luvs](https://github.com/luvml/luvs/blob/main/luvs_tutorial.md)** (type-safe CSS), **[luvtea](https://github.com/luvml/luvtea)** (luvml in the browser), **[luvue](https://github.com/luvml/luvue)** (Vue templates).

**A stale jar looks like a luvml bug.** Versions move only on deliberate releases, so Maven never re-resolves and an old jar can sit in `~/.m2` for months. When output changes for no visible reason, compare the jar's date with the source (`ls -la ~/.m2/repository/io/github/luvml/luvml/2.7/luvml-2.7.jar`) and rebuild in order: `luvx-char_sequence`, `luvx-base`, `luvml`, `luvs`, each `mvn -o install -DskipTests`.

## Looking things up: `jacli`

This tutorial teaches the model, not every signature. [`jacli`](https://github.com/littlejlib/jacli) answers from the compiler in ~300ms; coding agents should use it instead of javap or reading jars:

```
jacli api luvml.E                        what a type declares
jacli api --name div                     search declaration names
jacli def 'luvml.E#div'                  every overload of one member
jacli impls luvx.Frag_I --scope luvml    the type hierarchy
```

`--scope luvml` spans luvml, luvs and luvx-base. Use it before writing a raw string where a typed call might exist.

## Imports

```java
import static luvml.E.*;      // elements: div(), span(), p(), title(), text() ...
import static luvml.A.*;      // attributes: id(), class_(), href(), titleAttr() ...
import static luvml.Frags.*;  // frags(), if_(), dynamicFrag()
import static luvml.D.*;      // doctypes: html5()
import luvx.Frag_I;           // the type your helper methods return: static Frag_I<?> header(..)

// in a file that also builds CSS with luvs:
import static luvs.P.*;       // properties: color(..), margin(..)
import static luvs.V.*;       // values: px(..), rem(..), FLEX
import luvs.*;                // CssClass, CssRules
```

This block is complete: with it nothing needs qualifying.

`luvml.T` holds the rare nodes: `raw(...)`, `comment(...)`, CDATA.

## Names: the whole rule set

- **Every attribute of HTML and of WAI-ARIA is its own name in camelCase:** `async()`, `defer()`, `loading("lazy")`, `srcdoc(html)`, `datetime("2026-12-05")`, `role("dialog")`, `ariaModal(true)`, `ariaLabelledby("h")`, `popover()`, `property("og:title")` (Open Graph meta). A boolean attribute takes no argument, or a `boolean`; an attribute that takes `"true"`/`"false"` also takes a `boolean` and writes it out. `StandardAttributeCoverageVerification` keeps this true against the standard's attribute index.
- **Elements keep their HTML name.** When an attribute has the same name as an element, the attribute gets `Attr`: `titleAttr`, `styleAttr`, `spanAttr`, `labelAttr`, `formAttr`, `citeAttr`, `slotAttr`, `abbrAttr`, `dataAttr`. So `title("Page")` is always the `<title>` element and `button(titleAttr("Save"), "Save")` is the tooltip. Careful with `cite` and `slot`: `blockquote(cite(url))` compiles and puts a `<cite>` ELEMENT inside the quotation; the attribute is `blockquote(citeAttr(url))`, and `span(slotAttr("x"))`. `data(name, value)` is the `data-*` attribute, `data(value("8"), "Eight")` the `<data>` element, and `object(dataAttr("/f.pdf"))` the `data` attribute of `<object>`; `data("x")` alone does not compile.
- **Java keywords get `_`:** `class_`, `for_`, `switch_` (`input(typeCheckbox(), switch_())`).
- **Inside an enum, a few attributes are hidden by the enum's own methods** (`Enum.name()`, and a luvs `CssClass`'s pseudo-classes `checked()`, `disabled()`, `required()`, `placeholder()`). Use the `_` form there: `name_(..)`, `checked_(..)`, `disabled_()`, `required_()`, `placeholder_(..)`. The `_` forms work everywhere.
- **`type` takes any value, and the common ones have a helper:** `script(type("module"))`, `script(type("application/json"), json)`, `source(type("video/webm"))`; `typeText()`, `typeEmail()`, `typeCheckbox()`, `typeSubmit()`, `typeTextCss()` ... (`jacli api --name type`).
- **Obsolete presentational attributes** (`align`, `bgcolor`, `border`, `cellpadding`, `cellspacing`, `color`, `face`) are in `luvml.legacy.A`, for HTML email and similar. Plain `color(..)` and `border(..)` are therefore luvs CSS.
- **With luvs imported too**, a CSS property whose name is also an HTML attribute has a `_` form: `width_`, `height_`, `content_`, `size_`, `translate_`. Plain `width("48")` is the `img` attribute.
- **Your own names** can hide these imports (a helper called `header` or a constant called `TEXT`). Check with `jacli api --name <name> --scope luvml` before naming.

## Writing markup

Content is strings and fragments, mixed freely in one call. Attributes go first.

```java
div("Hello World")
p("Signed in as ", strong(user.name()), ".")
div(id("main"), class_("card"),
    h1("Title"),
    p("Paragraph content"),
    "trailing text")
img(src("/logo.png"), alt("Logo"))        // void elements take attributes only
```

Text is escaped at render time, so never pre-escape it.

Anything else is refused when the tree is built, with a message saying where it belongs: a luvs `CssClass` goes in `class_(...)`, CSS goes in `style(...)` or `styleAttr(...)`, a `<title>` outside `<head>` should be `titleAttr(...)`. So every page must be rendered by at least one test.

### Indentation

Few attributes: on the element's line, children below. Many attributes: one per line, then a blank line, then children. Childless elements stay on one line. Do not double-indent children.

```java
div(class_(card), id("bar"),
    p("child"))

div(
    class_(card),
    id("bar"),
    vFor("item in items"),

    p("child"))
```

### Attributes

```java
div(id("main"), class_("btn", "btn-primary"))   // several class names
li(class_("item"), if_(current, () -> class_("on")))   // a second class_ adds: class="item on"
input(typeCheckbox(), checked(isAdmin))         // boolean attributes: absent when false
div(styleAttr("color: red"))                     // or styleAttr(luvs properties...)
div(data("user-id", "123"))
div(event("click", "handleClick()"))
form(action("/login"), methodPost())
a(href("/x"), attr("hx-get", "/y"))             // any attribute by name
```

## Fragments

`frags(...)` is a group of fragments that flattens into its parent, and mixes strings and fragments like element content. Use it instead of `List<Frag_I<?>>`; `frags(list)` wraps a list. Since 2.8 an element also takes one leading child or attribute and then a collection: `ul(id("l"), rows)` with `rows` any `List` or `Set` of fragments.

```java
var items = frags(li("Apple"), li("Banana"));

var rows = frags();                                   // loops: ____() adds
for (var u : users) rows.____(tr(td(u.name()), td(u.email())));
table(thead(tr(th("Name"), th("Email"))), tbody(rows))
```

**Do not transcribe `append(...)` into `____()` when migrating string-built HTML.** Build the tree in one expression and keep `____()` for loops:

```java
return head(
    meta(charset("utf-8")),
    if_(autoRefresh > 0, () -> meta(httpEquiv("refresh"), content("" + autoRefresh))),
    title(pageTitle));
```

### Conditions

`if_(condition, () -> fragment)` emits the fragment or nothing. It works for attributes as well as elements, also inside `input(...)`: `input(typeCheckbox(), if_(on, () -> checked()))`.

```java
li(a(href(url), if_(current, () -> class_("on")), label))
```

`optionalAttr("data-user", () -> value)` is different: on a null value it writes a comment marker instead of nothing. Prefer `if_` when the output must stay clean.

## Rendering

```java
import luvml.o.HtmlRenderer;

var page = frags(html5(),                             // the doctype is a node: never prepend a string
    html(
        head(meta(charset("UTF-8")), title("My Page")),
        body(h1("Hello"), p("Content"))));

HtmlRenderer.asString(page);                          // compact
HtmlRenderer.asFormattedString(page);                 // indented
HtmlRenderer.toWriter(page, writer, RenderConfig.builder().htmlMode().build());   // stream to a socket or file
```

- XHTML is the default (`<meta ... />`); `htmlMode()` drops the self-closing slash.
- `XHtmlStringRenderer.asFormatted(page, "    ")` is the XHTML path with your own indent string.
- To render into your own `Out`: `var out = new StringBuilderOut(Out_A.formatted()); HtmlRenderer.render(page, out); out.render();`. The page is always the argument; an `Out` is only the destination.
- `<style>` and `<script>` content is emitted verbatim, so luvs `CssRules` go straight into `style(...)`.
- `<pre>` content is reproduced exactly; elsewhere whitespace is collapsed, as a browser does.
- `T.raw(content)` skips escaping. It is unsafe with user input; use it only for trusted text where escaping was measured to cost.
- Stream large pages rather than building one String. Benchmarks and the design history are in [luvml_performance.md](luvml_performance.md).

## Listeners, and luvml in the browser

Event functions are listeners, not text: `onclick(() -> count++)`, `oninput(e -> text = e.value())`, `onkeydown(e -> { if (e.key().equals("Enter")) send(); })`, and `on("fullscreenchange", () -> ...)` for any event without its own function. They go wherever attributes go, `input(...)` included. `e` is a `luvml.DomEvent`: `value()`, `checked()`, `key()`, `preventDefault()`, `raw()`.

They are attributes with no markup (`luvx.Behavior_I`), so every string renderer leaves them out: `button(onclick(() -> save()), "Save")` renders `<button>Save</button>`. JavaScript text in an attribute is still `attr("onclick", "save()")`. Two more attributes without markup: `ref(r)` fills a `luvml.Ref` with the element after every render (`var box = new Ref<HTMLTextAreaElement>(); textarea(ref(box))`, then `box.get().getValue()`), and `domProp("indeterminate", true)` sets a DOM property that has no attribute (not `prop`: that is luvs' CSS escape hatch, `prop("-webkit-line-clamp", "3")`).

In the browser, compiled to JavaScript with TeaVM, `luvtea` (artifact `luvtea-dom`, 2.6) runs the page. State is plain fields; the view is a method that reads them:

```java
class Counter {
    int count;
    Frag_I<?> view() {
        return div(p("Count: " + count), button(onclick(() -> count++), "+"));
    }
}
var c = new Counter();
var app = App.mount(document.getElementById("app"), c::view);
```

- After every handler the view is built again and the DOM is changed to match it. Every element that still matches is kept, so focus, caret and typed text survive. Write the view as plain Java: `"Count: " + count`, an ordinary `if` or `if_(...)`, a stream over a list.
- Anything else that changes state (a timer, a promise, a message) goes through `app.update(() -> ...)`: the change, then a redraw. `app.redraw()` alone redraws.
- Give list items an `id` when they can move, so each keeps its element.
- Mounted on HTML that a server rendered from the same view, it adopts the HTML and attaches the listeners.
- A listener returned from a dynamic child (`dynamicFrag(() -> onclick(..))`) throws, because it cannot reach the element: put it on the element, where `if_(on, () -> onclick(..))` works.

## Keep JS and CSS out of Java strings

Do not paste JavaScript or CSS into Java (and do not use text blocks for it). Put it in `src/main/resources/`, load it once, and hand it to `script(...)` / `style(...)`:

```java
static String resource(String path) {
    try (var in = MyView.class.getResourceAsStream(path)) {
        if (in == null) throw new IllegalStateException("Missing classpath resource: " + path);
        return new String(in.readAllBytes(), StandardCharsets.UTF_8);
    } catch (IOException e) { throw new UncheckedIOException(e); }
}
private static final String JS = resource("/html-view.js");
... script(JS) ...
```

With luvs, build CSS in Java instead.

## Verify the output, not the compile

luvml guarantees the markup is what you wrote, not that the page is right. After generating:

1. **Read the generated `.html`/`.css`** when the markup is in doubt, rather than reasoning about what the DSL should have produced.
2. **Screenshot the page and read the image.** Say what you expect before looking.
   ```
   chrome --headless=new --disable-gpu --hide-scrollbars --virtual-time-budget=4000 --window-size=1440,1500 --screenshot=shot.png "file:///abs/path/index.html"
   ```
   `--virtual-time-budget` lets web fonts load. Chrome clamps the width to ~489px and crops, which looks like overflow and is not: test narrow layouts with `<iframe width="390">`, and check overflow with `scrollWidth` vs `clientWidth`.
3. **Walk the links:** every relative `href`/`src` must resolve to a file.

## Custom elements

```java
import luvml.element.SemanticElementTagNameClassNameMapping.*;   // the naming markers

public class MyButton_E extends SemanticInlineContainerElement<MyButton_E>
    implements LowerKebabFromCamelCase_E {                       // MyButton_E -> <my-button>
    public MyButton_E() { super(MyButton_E.class); }
}
new MyButton_E().____(id("submit"), "Click Me")                  // <my-button id="submit">Click Me</my-button>
```

Other naming markers: `CamelCase_E`, `LowerKebabAtUnderscores_E`, `XmlNamespaceColonAtUnderscores_E` (`Svg_Circle_E` -> `<svg:circle>`), `XmlNamespaceColonFromParentPackage_E`, `LowerCase_E`, `UpperCase_E`, `PreserveCase_E`, `PreserveClassName`.

## A complete form

```java
var loginForm = form(action("/login"), methodPost(),
    div(class_("form-group"),
        label(for_("username"), "Username"),
        input(typeText(), id("username"), name("username"), required())),
    div(class_("form-group"),
        label(for_("password"), "Password"),
        input(typePassword(), id("password"), name("password"), required())),
    button(typeSubmit(), titleAttr("Sign in"), "Login"));
```

## Internals

Everything in a luvml tree is a `Frag_I` (attribute, node or fragment group), and an element sorts incoming fragments by type. Writing a renderer, parser or printer over a tree needs the full hierarchy and its exhaustive pattern matching: [luvml_internals.md](luvml_internals.md).
