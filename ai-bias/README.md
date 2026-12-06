# Measuring what a model guesses

`ai-expectations.md` says the goal is an API a model can write by pure guess. This folder measures it instead of imagining it. The CSS side has the same in luvs' own `ai-bias/`.

- `tasks.txt`: 50 HTML snippets. `tasks2.txt`: 30 more, held out, to check that a fix generalises beyond the cases it was made from.
- `Grader.java`: compiles each answer against this build, drops the ones that fail with javac's message, renders the rest with `HtmlRenderer` and compares the HTML structurally (attribute order and `async` versus `async="async"` do not matter).

## Run it

1. Give a small fast model, several runs at once, one of two prompts and both task files, and ask for one luvml expression per snippet, written to a file as `NN: <expression>` per line, with no other files read and nothing compiled:
   - **minimal:** "luvml is a Java DSL for HTML. Elements are static methods in `luvml.E` and attributes are static methods in `luvml.A`, used with `import static luvml.E.*; import static luvml.A.*;`. Arguments mix attributes, children and text: `div(id("main"), p("Hello"), a(href("/x"), "Link"))` renders `<div id="main"><p>Hello</p><a href="/x">Link</a></div>`."
   - **tutorial:** "Read `luvml_tutorial.md` first."
2. Build luvml (`mvn install`), then from this folder:

       java -cp "../target/classes;<luvx-base jar>;<luvx-char_sequence jar>;<jsoup jar>" Grader.java tasks.txt answers-1.txt answers-2.txt ...

   (`;` on Windows, `:` elsewhere.) It prints the score per answer file and every miss: COMPILE (the name a model guessed does not exist), WRONG HTML (it compiled and wrote something else, the worst kind), THROWS.

A miss that several runs share is an entry for `ai-expectations.md`: change the API to meet it, or teach it in the tutorial, then measure again with fresh runs.

## Results

2026-12-05, Claude Haiku, the same answers graded before and after the 2.6 attribute work:

- minimal prompt: 27 to 29 of 50 became 43 to 44; held out, 5 of 30 became 26
- tutorial: 32 to 36 of 50 became 48 to 50; held out, 5 to 6 of 30 became 30

What is left is attributes named like an element (`cite`, `slot`, `abbr`, `style`, `title`) when the model has not read the tutorial.
