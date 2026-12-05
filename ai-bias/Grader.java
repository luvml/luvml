import java.net.URI;
import java.net.URLClassLoader;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;
import javax.tools.*;
import org.jsoup.Jsoup;
import org.jsoup.nodes.*;
import org.jsoup.parser.Parser;

/**
 * java -cp <luvml + jsoup> Grader.java tasks.txt answers.txt [more answers...]
 * Each answer line "NN: <luvml expression>" becomes a method; failing methods are reported with javac's message and dropped,
 * the rest are rendered with HtmlRenderer and compared, structurally, with the task's HTML.
 */
public class Grader {
    public static void main(String[] args) throws Exception {
        var tasks = lines(Path.of(args[0]));
        for (var i = 1; i < args.length; i++) grade(tasks, Path.of(args[i]));
    }

    static Map<String, String> lines(Path p) throws Exception {
        var m = new TreeMap<String, String>();
        for (var l : Files.readAllLines(p)) {
            var c = l.indexOf(':');
            if (c > 0 && l.substring(0, c).trim().matches("\\d+")) m.put("%02d".formatted(Integer.parseInt(l.substring(0, c).trim())), l.substring(c + 1).trim());
        }
        return m;
    }

    static void grade(Map<String, String> tasks, Path answersFile) throws Exception {
        var answers = lines(answersFile);
        var failed = new TreeMap<String, String>();
        var compiled = (Class<?>) null;
        for (var round = 0; round < 60 && compiled == null; round++) {
            var src = source(answers, failed.keySet());
            var diags = new DiagnosticCollector<JavaFileObject>();
            var out = Files.createTempDirectory("grader");
            var file = new SimpleJavaFileObject(URI.create("string:///Answers.java"), JavaFileObject.Kind.SOURCE) {
                @Override public CharSequence getCharContent(boolean b) { return src; }
            };
            var ok = ToolProvider.getSystemJavaCompiler().getTask(null, null, diags, List.of("-d", out.toString(), "-cp", System.getProperty("java.class.path"), "-Xmaxerrs", "1000"), null, List.of(file)).call();
            if (ok) {
                compiled = new URLClassLoader(new java.net.URL[]{out.toUri().toURL()}, Grader.class.getClassLoader()).loadClass("Answers");
                break;
            }
            for (var d : diags.getDiagnostics()) {
                if (d.getKind() != Diagnostic.Kind.ERROR) continue;
                var task = taskAtLine(src, (int) d.getLineNumber());
                if (task != null && !failed.containsKey(task)) failed.put(task, "COMPILE: " + d.getMessage(null).lines().findFirst().orElse(""));
            }
        }
        var results = new TreeMap<String, String>();
        for (var t : tasks.keySet()) {
            if (!answers.containsKey(t)) { results.put(t, "MISSING ANSWER"); continue; }
            if (failed.containsKey(t)) { results.put(t, failed.get(t)); continue; }
            try {
                var frag = (luvx.Frag_I<?>) compiled.getMethod("t" + t).invoke(null);
                var html = luvml.o.HtmlRenderer.asString(frag);
                var want = canon(tasks.get(t));
                var got = canon(html);
                results.put(t, want.equals(got) ? "OK" : "WRONG HTML: " + html);
            } catch (java.lang.reflect.InvocationTargetException e) {
                results.put(t, "THROWS: " + e.getCause());
            }
        }
        var okCount = results.values().stream().filter("OK"::equals).count();
        System.out.println("== " + answersFile.getFileName() + ": " + okCount + " of " + tasks.size() + " right");
        for (var e : results.entrySet()) if (!e.getValue().equals("OK")) System.out.println(e.getKey() + "  " + answers.getOrDefault(e.getKey(), "") + "\n      -> " + e.getValue());
    }

    static String source(Map<String, String> answers, Set<String> skip) {
        var b = new StringBuilder("import static luvml.E.*;\nimport static luvml.A.*;\nimport static luvml.Frags.*;\nimport luvml.E;\nimport luvml.A;\npublic class Answers {\n");
        for (var e : answers.entrySet()) {
            var expr = skip.contains(e.getKey()) ? "null" : e.getValue().replaceAll(";\\s*$", "");
            b.append("// task ").append(e.getKey()).append("\npublic static Object t").append(e.getKey()).append("() { return ").append(expr).append("; }\n");
        }
        return b.append("}\n").toString();
    }

    static String taskAtLine(String src, int line) {
        var ls = src.lines().toList();
        for (var i = Math.min(line, ls.size()) - 1; i >= 0; i--) if (ls.get(i).startsWith("// task ")) return ls.get(i).substring(8).trim();
        return null;
    }

    /** Elements, attributes (sorted; a boolean attribute's value as "") and trimmed text, through jsoup's lenient XML parser. */
    static String canon(String html) {
        var doc = Jsoup.parse(html, "", Parser.xmlParser());
        var b = new StringBuilder();
        for (var n : doc.childNodes()) canon(n, b);
        return b.toString();
    }

    static void canon(Node n, StringBuilder b) {
        if (n instanceof TextNode t) { var s = t.getWholeText().trim(); if (!s.isEmpty()) b.append('"').append(s).append('"'); return; }
        if (n instanceof DataNode d) { b.append('"').append(d.getWholeData().trim()).append('"'); return; }
        if (!(n instanceof Element e)) return;
        b.append('<').append(e.tagName().toLowerCase());
        e.attributes().asList().stream().sorted(Comparator.comparing(Attribute::getKey))
            .forEach(a -> b.append(' ').append(a.getKey().toLowerCase()).append("=").append(a.getValue().equalsIgnoreCase(a.getKey()) ? "" : a.getValue()));
        b.append('>');
        for (var c : e.childNodes()) canon(c, b);
        b.append("</>");
    }
}
