# What an AI expected, and what luvml / luvs did

This file is where coding agents (and people) record each place the API surprised them: what they wrote by instinct, what actually happened, and what was done about it. It is meant to shrink. The goal is an API an AI can write by pure guess and be right, so every entry ends in one of two ways: the API changes to match the guess, or the gotcha is taught in the tutorials until it stops being a surprise.

**How to add an entry.** One heading per surprise, then four short lines:

- **Expected:** the code an AI wrote first, by instinct (usually what JSX, React, plain HTML or plain CSS habits produce).
- **Happened:** the compile error or the wrong output, quoted exactly.
- **Did:** the workaround used, so the next reader can copy it today.
- **Proposal:** `FIX` (change the API to meet the guess) or `TEACH` (keep the API, document it), with the reason.

When a fix ships, move the entry to "Resolved" with the version, and delete the workaround from the tutorials.

**Measuring.** Guesses are measured, not imagined: `ai-bias/` holds 80 HTML snippets and a grader that compiles a model's answers against this build and compares the HTML; luvs has the same for CSS in its own `ai-bias/` (80 CSS snippets). Run a small model several times on them, with and without the tutorial, before and after a change (`ai-bias/README.md` in each).

## Correctness (wrong output that compiles)

### `blockquote(cite(url))`, `div(slot("x"))`, `th(abbr("Qty"))` build an element, silently

- **Expected:** the `cite`, `slot`, `abbr` attribute. Every model run guessed it this way (2026-12-05, see "Measuring" below).
- **Happened:** `<blockquote><cite>https://x.org</cite>Q</blockquote>`: the element of the same name, which is also valid HTML, so nothing fails. Same family as `title` (which throws outside `<head>`) and `style`.
- **Did:** `citeAttr(..)`, `slotAttr(..)`, `abbrAttr(..)`, `dataAttr(..)`, the rule every element-named attribute follows.
- **Proposal: TEACH:** the tutorial's name rules list all of them and warn about `cite` and `slot`. Measured: with that tutorial, no run made this mistake; without it, it is the only mistake left. A guard is not possible, because the element is legitimate in exactly these places.

### `p(style(...))` builds a stray `<style>` element

- **Expected:** inline CSS on the paragraph.
- **Happened:** a `<style>` element inside the `<p>`, silently. The inline form is `styleAttr(...)`.
- **Proposal: TEACH** for now (`<style>` is legal in `<body>`, so it cannot simply be refused).

## luvs

### `content("")` is luvml's `meta` attribute when luvml is imported

- **Expected:** `clearfix.after().____(content(""), ...)` for `content: ""`. Both runs without the tutorial wrote it.
- **Happened:** `method ____ in class luvs.Selector cannot be applied to given types`: `content(String)` is `luvml.A.content`, more specific than luvs' `content(CharSequence)`.
- **Did:** `content_("")`, which writes `content: ""` (plain text is quoted since luvs 2.6).
- **Proposal: TEACH**, with `width_`, `height_`, `size_`, `translate_`. A luvs `content(String)` would make `meta(content(".."))` ambiguous in every file that imports both.

### The universal selector written `ALL` or `ANY`

- **Expected:** `stack.child(ALL)`, `ALL.____(..)`, `group(ANY, ANY.before())` for `*`, by runs that had not read the tutorial.
- **Happened:** `ANY` does not exist; `ALL` is the keyword `all`, and in a selector it throws since luvs 2.6 (it wrote `.stack > all` before).
- **Did:** `$all`, as `$root` is `:root`.
- **Proposal: TEACH.**

### No id selector, no `attr(..)` on a `CssClass`

- **Expected:** `id("app").____(..)` for `#app` (luvml's `id` attribute answers), `kb.attr("disabled")` on a class.
- **Did:** `selector("#app")`; `kb.withAttr("disabled")`. Tags and selectors have `attr(..)` since 2.6.
- **Proposal: TEACH** "style by class, ids are for scripts". `attr(..)` stays off `CssClass`: inside an enum that implements it, the method would hide luvml's `attr(..)` in markup.

### `placeholder(...)` and `checked()` resolve to luvs `Selector` pseudo-classes when `luvs.Selector.*` is imported

- **Expected:** `textarea(placeholder("Type here"))` with `luvml.A.*` and `luvs.Selector.*` both imported.
- **Happened:** `method placeholder in interface PseudoElementMixin cannot be applied to given types; required: no arguments`.
- **Did:** `placeholder_("...")` (the `_` forms added for the CssClass-enum case cover this too).
- **Proposal: TEACH.**

## Resolved in luvs 2.6 (with luvml 2.7)

Measured with luvs' `ai-bias/` (Claude Haiku, 2026-12-06, two runs per prompt): the same answers graded against 2.5 and 2.6 went from 14 and 10 of 50 to 44 and 43 without the tutorial, from 36 and 36 to 48 and 50 with it; held out, 5 and 4 of 30 to 29 and 29, 18 and 15 to 30 and 30. Fresh runs written for 2.6: 39 and 43 of 50 without the tutorial, 50 and 50 with it; held out 26 and 28, 30 and 30.

- **Wrong CSS that compiled.** `font_weight(600)` wrote `font-weight: 6` (the hundreds digit): it writes the number now. `transition(BACKGROUND_COLOR, s(0.2), EASE, TRANSFORM, s(0.2), EASE)` paired its arguments and wrote `background-color 0.2s, ease transform, 0.2s ease`: a new transition starts at each property after a duration or timing function. A `CssVariable` passed as a value wrote its bare name (`color(primary)` was `color: primary`): it writes `var(--primary)`, as `.ref()` does. `content_("")` wrote `content: ;` and `content_("→")` an unquoted `→`: plain text is quoted, keywords and functions stay.
- **Keywords under their CSS names.** `WRAP`, `NOWRAP`, `ITALIC`, `COVER`, `CONTAIN`, `TABLE`, `BALANCE`, `MONOSPACE`, `TABULAR_NUMS`, `INFINITE`, `FORWARDS`, `ODD` did not exist (some only as `FW_WRAP`, `FS_ITALIC`, `OF_COVER`), while `NONE` and `SPACE_BETWEEN` had no prefix and the tutorial taught `JC_CENTER`, so models also wrote `JC_SPACE_BETWEEN` and `OV_HIDDEN`. Every value-enum constant is in `V` under its plain name, the prefixed families are complete, and about 165 keywords of everyday properties are constants (`css-keywords.txt` in luvs' tests lists them, and a test fails if one goes missing). This also answers "typed values for some properties and not others": a constant is checked by the compiler whatever the property takes.
- **`ALL` and `COLOR` were ambiguous** with the tutorial's own import block (`V` and `CssProp` both declared them): `transition(ALL, s(0.15), EASE_IN_OUT)` did not compile. Both classes now carry the same constants, and `V` alone brings the property names.
- **Several parts as several arguments.** `gap(px(8), px(16))`, `grid_template_columns(px(200), fr(1))`, `transform(translateY(px(1)), scale(0.98))`, `filter(grayscale(1), brightness(0.8))`, `outline(px(2), SOLID, ..)`, `box_shadow(shadow(..), shadow(..))` (comma separated), `flex(0, 0, px(240))`.
- **Numbers.** `flex(1)`, `flex_shrink(0)`, `grid_column(1, 3)`, `z_index(important(9999))`, `display(NONE).important()`, and `0` for a length: `margin(0)`, `margin(0, AUTO)`, `inset(0)`, `top(0)` (another bare number for a length throws, naming `px(..)`).
- **Value functions a model writes.** `hex("#222")`, `var(primary)`, `calc(percent(100).minus(rem(2)))`, `repeat(3, fr(1))`, `minmax(..)`, `span(2)`, `shadow(..)`, `url(..)`, `cubic_bezier(..)`, `steps(..)`, and every hyphenated CSS function in snake_case too (`linear_gradient`, `drop_shadow`, `translate_y`).
- **Every property.** `font_variant_numeric` was one of 332 CSS properties without a function. Every property of the W3C list at REC, CR, CRD or WD status has one now, plus the shipped editor's-draft ones (`zoom`, `field-sizing`); a test checks the list.
- **Selectors.** `focus_visible()`/`focusVisible()`, `focusWithin()`, `visited()`, `nthChild(2)`, `has(..)`, `where(..)`, `backdrop()`, `highlight(name)` (and a bare `highlight("word")` in `CssRules`), every hyphenated pseudo-class also in snake_case, `attr_starts_with(..)`, `h1.or(h2, h3)` and `group(..)`; on tags and selectors `attr(..)`, `and(..)` (`line.hover().and(cut)`), `target()`, `marker()`, `is(..)`.
- **Media queries.** `media(max_width(px(600)), ..)` (a declaration is the feature), `min_width(..).and(max_width(..))`, `prefers_reduced_motion()`, `prefers_color_scheme(DARK)`, `REDUCE`.
- **`.btn-primary` written as `btn_primary` gave `.btn_primary`, silently.** Every run guessed it so, as a `CssVariable` constant `main_color` is `--main-color`. A `_` in a class constant is a `-` now (`btn_primary` is `.btn-primary`), and a double `__` stays (`card__title`, a BEM element). It needs luvml 2.7 too: `class_(..)` wrote an enum with `toString()`, its bare name, and now writes the CharSequence's text, so the HTML says `btn-primary` as the CSS does. With it the tutorial runs answer all 30 held-out snippets.

## Resolved in 2.6

- **About a third of HTML's attributes, and most of ARIA's, had no function.** `script(src(..), async())`, `img(loading("lazy"))`, `iframe(srcdoc(html))`, `time(datetime(..))`, `meta(property("og:title"), ..)`, `div(role("dialog"), ariaModal(true))` did not compile. The attribute table was a hand-picked subset: 54 of the 145 attributes in the HTML standard's index and 41 of the 46 in WAI-ARIA 1.2 were missing, plus `role`, `property` and `controlslist`. All are generated now, named the way a model guesses (the attribute's name in camelCase; `Attr` when an element has the same name; `switch_` for the keyword), and `StandardAttributeCoverageVerification` fails if one goes missing. `selectedcontent`, the one element the standard has and `E` lacked, was added too.
- **No `type(String)`.** `script(type("module"))` did not compile. The generator treated `type` as a "conflicting" attribute and named its free-form setter after a scope (`typeForm(String)`, `typeLink(String)`, which nobody guesses), and the table knew `type` only for `<input>` and for links, not for `script`, `style`, `button`, `ol`, `source`, `object`. The tutorial then taught the gap ("`type` is spelled out"). `type(String)` takes any value now; the helpers (`typeEmail()` ...) stay.
- **`ariaExpanded(true)` did not compile.** Every attribute that takes `"true"`/`"false"` among other values also takes a `boolean` now (`ariaExpanded`, `ariaCurrent`, `ariaPressed`, `contenteditable` ...).
- **`aria_label(..)` did not compile.** One run in four writes hyphenated names in snake_case, as luvs does for CSS (`font_size`). Every hyphenated attribute has that spelling too (`aria_modal(true)`, `http_equiv(..)`, `accept_charset(..)`).
- **`crossorigin()` wrote `crossorigin="anonymous"` and `popover()` would have written `popover="auto"`.** They write the bare attribute (`crossorigin=""`, `popover=""`), which HTML treats the same way and which is what a model means by them. An enum attribute added from now on gets a no-argument form only when HTML gives the bare attribute a meaning, never an arbitrary value (`ariaSort()` does not exist).

- **`dynamicFrag(...)` was not in `Frags`, though the tutorial's import block lists it there.** `import static luvml.Frags.*` now brings it (it delegates to `DynamicFrag.dynamicFrag`, which still works).
- **Event attributes had no functions in `A`.** `onclick(() -> ...)`, `oninput(e -> e.value())` and the other common events exist as listeners, plus `on(event, ...)`, `ref(...)` and `domProp(...)` (named so because luvs.P has `prop(..)` for CSS, and both are imported together); see "Listeners, and luvml in the browser" in the tutorial. JavaScript text stays `attr("onclick", "...")`.
- **`spellcheck(false)`, `draggable(..)` and `ariaHidden()` wrote invalid HTML.** They were typed as boolean attributes, so false was left out (the browser default: spellchecking stays on) and true was written as `spellcheck="spellcheck"`, an invalid value that is also ignored (`aria-hidden="aria-hidden"` hid nothing from screen readers). They take `"true"`/`"false"`: `spellcheck(false)` gives `spellcheck="false"`, `ariaHidden()` gives `aria-hidden="true"`.

## Resolved in 2.5 (luvml and luvs)

- **Strings and fragments cannot be mixed in one call.** Content takes strings and fragments mixed, and so does `frags(...)`. Any other `CharSequence` is refused at runtime with a message naming where it belongs.
- **`checked(false)` / `selected(false)` rendered as present.** A false boolean attribute is now absent, and clears an earlier true one: `input(typeCheckbox(), checked(isAdmin))` just works. `if_(on, () -> checked())` also compiles inside `input(...)` now.
- **`frags(a, b)` inferred a type the caller cannot see.** `frags(...)` returns `Frags<Frag_I<?>>`: `return frags(meta(..), link(..))` compiles, and `frags(list)` wraps any list of fragments.
- **No `attr(name, value)`.** `A.attr(name, value)` exists (same as `C.strAttr`).
- **`data` the attribute and `<data>` the element.** `data("user-id", "7")` is the attribute, `data(value("8"), "Eight")` the element, and `data("user-id")` without a value is a compile error (it used to be a silent `<data>user-id</data>`).
- **`script` / `style` / `textarea` took attributes or content, not both.** They take both.
- **`head(title("Page"))` rendered `<head title="Page">` (and `label`, `span`, `form` likewise), silently.** Elements keep their names; clashing attributes are `titleAttr`, `labelAttr`, `spanAttr`, `formAttr`, `styleAttr`. A `<title>` outside `<head>`/`<svg>` throws "For a tooltip use titleAttr(...)".
- **`text(...)` ambiguous with both `E.*` and `T.*` imported.** `text` lives only in `E`.
- **A second `class_(..)` replaced the first.** It adds: `li(class_("item"), if_(on, () -> class_("on")))` gives `class="item on"`.
- **`color(..)` / `border(..)` in CSS bound to HTML attributes.** The obsolete presentational attributes moved to `luvml.legacy.A`. Modern clashes have a luvs `_` form: `width_`, `height_`, `content_`, `size_`, `translate_`.
- **`opacity(..)` and `rotate(..)` ambiguous between luvs `P` and `V`.** `opacity(..)` is the property (the filter function is `opacityFilter(..)`); `rotate(..)` is the transform function (the property is `rotate_(..)`).
- **`rule(cssClassEnum, ...)` dropped the dot.** It renders `.card { ... }`.
- **`animation(keyframes, ...)` wrote the whole `@keyframes` block.** A `Keyframes` used as a value is its name.
- **Inside an enum implementing `CssClass`, `checked`, `disabled`, `required`, `placeholder` (and `name`) were hidden by inherited methods.** Each has a `_` form that works everywhere: `checked_(on)`, `required_()`.
- **The tutorial's `form(method().Post(), ...)` and luvs' `luvml.C.style(..)` did not exist.** Tutorials corrected: `methodPost()`, `E.style(rules)`.
- **A helper method hides a static-imported DSL method of the same name; jbang default-package code cannot static-import a `CssClass` enum.** Both are taught in the tutorials.

### `div(class_("x"), listOfFrags)` does not compile

- **Expected:** an element takes attributes and then a `List<Frag_I<?>>` of children, as JSX takes an array.
- **Happened:** `no suitable method found for div(luvml.HtmlAttribute,java.util.List<luvx.Frag_I<?>>)`; only `div(Iterable)` alone or `div(Frag_I<?>...)` exist.
- **Did:** returned `frags(list.toArray(Frag_I<?>[]::new))` from the helper that builds the children.
- **Proposal: TEACH** (or FIX with a fragment form that takes an `Iterable`): show the list-plus-attributes case in the tutorial.
- **Fixed in 2.8**: every container element has `el(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest)`, generated, so `ul(id("l"), rows)` works with any `List`, `Set` or other `Iterable` of fragments (a `List<BlockContainerElement>` too). The first argument is one child (usually an attribute); `frags(list)` still works. Not added: a `Stream` form (with it `ul(x, null)` stops compiling as ambiguous) and a widened one-argument `ul(Iterable<? extends Frag_I<?>>)` (same erasure as the existing one), so `ul(listOfLi)` with a `List<BlockContainerElement>` alone still needs `frags(list)`.

### A `CssVariable` named after an HTML tag is ambiguous next to `HtmlTag.*`

- **Expected:** `enum Theme implements CssVariable { mark }` then `mark.def("#fd0")` with `import static luvs.HtmlTag.*;`.
- **Happened:** `reference to mark is ambiguous: both variable mark in luvs.HtmlTag and variable mark in Theme`. Also `min_width(0)` does not compile (`int cannot be converted to CharSequence`), though `margin(0)` does.
- **Did:** renamed the variable to `accent`; wrote `min_width(ZERO)`.
- **Proposal: TEACH** the tag-name rule for variables as it is taught for class constants; **FIX** `min_width` and `min_height` to take the bare `0`.
