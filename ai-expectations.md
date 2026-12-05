# What an AI expected, and what luvml / luvs did

This file is where coding agents (and people) record each place the API surprised them: what they wrote by instinct, what actually happened, and what was done about it. It is meant to shrink. The goal is an API an AI can write by pure guess and be right, so every entry ends in one of two ways: the API changes to match the guess, or the gotcha is taught in the tutorials until it stops being a surprise.

**How to add an entry.** One heading per surprise, then four short lines:

- **Expected:** the code an AI wrote first, by instinct (usually what JSX, React, plain HTML or plain CSS habits produce).
- **Happened:** the compile error or the wrong output, quoted exactly.
- **Did:** the workaround used, so the next reader can copy it today.
- **Proposal:** `FIX` (change the API to meet the guess) or `TEACH` (keep the API, document it), with the reason.

When a fix ships, move the entry to "Resolved" with the version, and delete the workaround from the tutorials.

**Measuring.** Guesses are measured, not imagined: `ai-bias/` holds 80 HTML snippets and a grader that compiles a model's answers against this build and compares the HTML. Run a small model several times on them, with and without the tutorial, before and after a change (`ai-bias/README.md`).

## Correctness (wrong output that compiles)

### A `CssVariable` passed as a value writes its bare name

- **Expected:** `color(primary)`, where `primary` is a `CssVariable`.
- **Happened:** it emits `color: primary;`, invalid CSS that the browser drops. Only `primary.ref()` gives `var(--primary)`.
- **Did:** `.ref()` everywhere.
- **Proposal: FIX:** make the variable's text `var(--primary)`.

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

### Values that are not in `V`, or are named differently

- **Expected:** `flex(ONE)`, `flex_wrap(WRAP)`, `gap(px(8), px(14))`, `font_variant_numeric(TABULAR_NUMS)`.
- **Happened:** `Flex` is not re-exported in `V`; `WRAP` exists only as `FW_WRAP` while `NONE` and `FLEX` have no prefix; `gap` takes one value; there is no `font_variant_numeric`.
- **Did:** `flex(Flex.ONE)`, `flex_wrap(FW_WRAP)`, `row_gap(..), column_gap(..)`, `prop("font-variant-numeric", "tabular-nums")`.
- **Proposal: FIX:** export every value enum through `V`, unprefixed aliases where unambiguous, varargs `gap`, the missing property.

### Typed values exist for some properties and not for others

- **Expected:** `text_transform(UPPERCASE)`, `vertical_align(TOP)`, `text_decoration(NONE)`.
- **Happened:** these take only a string, so a typo is never caught.
- **Proposal: FIX** gradually; meanwhile pass the CSS keyword as a string.

### Prefixed value constants cannot be guessed

- **Expected:** `justify_content(JC_SPACE_BETWEEN)`, `font_style(ITALIC)`.
- **Happened:** `SPACE_BETWEEN` is unprefixed, `ITALIC` is `FS_ITALIC`.
- **Proposal: FIX**, with "Values that are not in `V`".

### `placeholder(...)` and `checked()` resolve to luvs `Selector` pseudo-classes when `luvs.Selector.*` is imported

- **Expected:** `textarea(placeholder("Type here"))` with `luvml.A.*` and `luvs.Selector.*` both imported.
- **Happened:** `method placeholder in interface PseudoElementMixin cannot be applied to given types; required: no arguments`.
- **Did:** `placeholder_("...")` (the `_` forms added for the CssClass-enum case cover this too).
- **Proposal: TEACH.**

### No attribute selector on a `CssClass`, `Selector` has no `and()`, no id selectors

- **Expected:** `kb.attr("disabled")`, `line.and(cut).and(reading)`, a selector for `#lanes`.
- **Did:** `kb.disabled()`, `line.and(cut, reading)`, classes instead of ids.
- **Proposal: FIX** `attr(..)` and `Selector.and(..)`; TEACH "style by class, ids are for scripts".

### No `::highlight(name)` pseudo-element

- **Expected:** `highlight("word").____(background_color(..))` for the CSS Custom Highlight API (`::highlight(word)`), like `before()` and `selection()`.
- **Happened:** there is none; `PseudoElementMixin` has only the fixed pseudo-elements.
- **Did:** `selector("::highlight(" + name + ")").____(...)`, with the name in a shared constant.
- **Proposal: FIX:** `highlight(name)` on `Selector` (and a static one for the bare `::highlight(..)` rule), next to `selection()`.

### `important(..)` takes no number

- **Expected:** `z_index(important(2147483000))`, as `z_index(10)` takes a number.
- **Happened:** `incompatible types: int cannot be converted to java.lang.CharSequence`.
- **Did:** `z_index(important("2147483000"))`.
- **Proposal: FIX:** `important(Number)` (or `importantly` on the property: `z_index(10).important()`).

## Resolved in 2.6 (luvml, not yet released)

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
