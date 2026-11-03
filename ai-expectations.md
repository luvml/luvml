# What an AI expected, and what luvml / luvs did

This file is where coding agents (and people) record each place the API surprised them: what they wrote by instinct, what actually happened, and what was done about it. It is meant to shrink. The goal is an API an AI can write by pure guess and be right, so every entry ends in one of two ways: the API changes to match the guess, or the gotcha is taught in the tutorials until it stops being a surprise.

**How to add an entry.** One heading per surprise, then four short lines:

- **Expected:** the code an AI wrote first, by instinct (usually what JSX, React, plain HTML or plain CSS habits produce).
- **Happened:** the compile error or the wrong output, quoted exactly.
- **Did:** the workaround used, so the next reader can copy it today.
- **Proposal:** `FIX` (change the API to meet the guess) or `TEACH` (keep the API, document it), with the reason.

When a fix ships, move the entry to "Resolved" with the version, and delete the workaround from the tutorials.

## Correctness (wrong output that compiles)

### `checked(false)` / `selected(false)` render as present

- **Expected:** `input(typeCheckbox(), checked(isAdmin))`.
- **Happened:** `checked=""` is written for false too, so every box renders ticked.
- **Did:** `on ? input(typeCheckbox(), checked()) : input(typeCheckbox())`. Inside container elements `if_(on, () -> selected())` also works: `option(value("a"), if_(on, () -> selected()), "A")`. Inside `input(...)` it does not compile, because `input` takes attributes only.
- **Proposal: FIX** (PRP 02): a boolean attribute that is false must not be emitted.

### A `CssVariable` passed as a value writes its bare name

- **Expected:** `color(primary)`, where `primary` is a `CssVariable`.
- **Happened:** it emits `color: primary;`, invalid CSS that the browser drops. Only `primary.ref()` gives `var(--primary)`.
- **Did:** `.ref()` everywhere.
- **Proposal: FIX:** make the variable's text `var(--primary)`.

### luvs `animation(keyframes, ...)` writes the whole `@keyframes` block

- **Expected:** `animation(fadeIn, s(0.3))` with `fadeIn` a `Keyframes`.
- **Happened:** the property value is the entire `@keyframes` block.
- **Did:** `animation(fadeIn.getName(), ...)`.
- **Proposal: FIX:** a `Keyframes` used as a value is its name.

### `p(style(...))` builds a stray `<style>` element

- **Expected:** inline CSS on the paragraph.
- **Happened:** a `<style>` element inside the `<p>`, silently. The inline form is `styleAttr(...)`.
- **Proposal: TEACH** for now (`<style>` is legal in `<body>`, so it cannot simply be refused).

## Compile friction (the compiler catches it, but the guess was wrong)

### `frags(a, b)` infers a type the caller cannot see

- **Expected:** `return frags(meta(...), link(...));` from a method returning `Frag_I<?>`.
- **Happened:** `incompatible types: formal varargs element type MutableVoidElement_A<? extends MutableVoidElement_A<?>> is not accessible`.
- **Did:** `Frags.<Frag_I<?>>frags(...)`, or wrap in a real element.
- **Proposal: FIX:** make the factory return `Frags<Frag_I<?>>`.

### Custom attributes: `C.strAttr`

- **Expected:** `attr("crossorigin", "")`.
- **Happened:** no such method; it is `luvml.C.strAttr(name, value)`.
- **Proposal: FIX (cheap):** add `A.attr(name, value)`.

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

### `placeholder(...)` and `checked()` resolve to luvs `Selector` pseudo-classes

- **Expected:** `textarea(placeholder("Type here"))` with `luvml.A.*` and `luvs.Selector.*` both imported.
- **Happened:** `method placeholder in interface PseudoElementMixin cannot be applied to given types; required: no arguments`.
- **Did:** `A.placeholder("...")`.
- **Proposal: TEACH**, or FIX by renaming the pseudo-class helpers (breaks style code).

### No attribute selector on a `CssClass`, `Selector` has no `and()`, no id selectors

- **Expected:** `kb.attr("disabled")`, `line.and(cut).and(reading)`, a selector for `#lanes`.
- **Did:** `kb.disabled()`, `line.and(cut, reading)`, classes instead of ids.
- **Proposal: FIX** `attr(..)` and `Selector.and(..)`; TEACH "style by class, ids are for scripts".

### `rule(cssClassEnum, ...)` drops the dot

- **Expected:** `rule(card, color(RED))` renders `.card { ... }`.
- **Happened:** it renders `card { ... }`.
- **Did:** `card.____(...)` or `rule(card.getSelector(), ...)`.
- **Proposal: FIX** (luvs PRP 10).

## Resolved (on the prototype branch `proto/charsequence-varargs`, not yet released)

- **Strings and fragments cannot be mixed in one call.** Content now takes strings and fragments mixed: `div(class_(x), "Signed in as ", strong(name))`. Any other `CharSequence` (a `CssClass`, `CssRules`, a `StringBuilder`) is refused at runtime with a message naming where it belongs. The `Object...` overload once proposed here was rejected for this design.
- **`script` / `style` / `textarea` take attributes or content, not both.** They now take both: `script(id("data"), strAttr("type", "application/json"), json)`.
- **`head(title("Page"))` rendered `<head title="Page">` (and `label`, `span`, `form` likewise), silently.** Elements keep their names; clashing attributes are `titleAttr`, `labelAttr`, `spanAttr`, `formAttr`, `styleAttr`. A `<title>` outside `<head>`/`<svg>` throws "For a tooltip use titleAttr(...)".
- **`text(...)` ambiguous when both `E.*` and `T.*` are imported.** `text` now lives only in `E`.
- **A second `class_(..)` replaced the first.** It now adds: `li(class_("item"), if_(on, () -> class_("on")))` gives `class="item on"`.
- **`color(..)` / `border(..)` in CSS bound to HTML attributes when `luvml.A.*` was imported.** The obsolete presentational attributes moved to `luvml.legacy.A`. Modern clashes have a `_` form in luvs: `width_`, `height_`, `content_`, `size_`, `translate_`.
- **The tutorial's `form(method().Post(), ...)` and luvs' `luvml.C.style(..)` did not exist.** Tutorials corrected: `methodPost()`, `E.style(rules)`.
- **A helper method hides a static-imported DSL method of the same name; jbang default-package code cannot static-import a `CssClass` enum.** Both are taught in the tutorials now.
