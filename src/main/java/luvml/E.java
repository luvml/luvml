package luvml;

import static luvml.ContentCategory.*;
import static luvml.Context.*;
import static luvml.DisplayType.*;
import static luvml.ElementType.*;

import java.lang.CharSequence;
import java.lang.Iterable;
import java.lang.String;
import java.util.ArrayList;
import java.util.Collection;
import luvml.element.BlockContainerElement;
import luvml.element.BlockEscapableRawTextElement;
import luvml.element.BlockRawTextElement;
import luvml.element.BlockVoidElement;
import luvml.element.InlineContainerElement;
import luvml.element.InlineEscapableRawTextElement;
import luvml.element.InlineVoidElement;
import luvx.Attr_I;
import luvx.Frag_I;

public final class E {
  private E() {
    // Utility class;
  }

  public static BlockContainerElement blockContainer(String tagName, Frag_I<?>... fragments) {
    return new BlockContainerElement(tagName).addContent(fragments);
  }

  public static BlockContainerElement blockContainer(String tagName,
      Iterable<Frag_I<?>> fragments) {
    if (fragments instanceof Collection<Frag_I<?>>) {
      var fragArray = ((Collection<Frag_I<?>>) fragments).toArray(new Frag_I<?>[0]);
      return new BlockContainerElement(tagName).addContent(fragArray);
    } else {
      var fragList = new ArrayList<Frag_I<?>>();
      fragments.forEach(fragList::add);
      return new BlockContainerElement(tagName).addContent(fragList.toArray(new Frag_I<?>[0]));
    }
  }

  public static BlockContainerElement blockContainer(String tagName, CharSequence... textContent) {
    return new BlockContainerElement(tagName).addContent(textContent);
  }

  public static BlockContainerElement blockContainer(String tagName) {
    return new BlockContainerElement(tagName);
  }

  public static InlineContainerElement inlineContainer(String tagName, Frag_I<?>... fragments) {
    return new InlineContainerElement(tagName).addContent(fragments);
  }

  public static InlineContainerElement inlineContainer(String tagName,
      Iterable<Frag_I<?>> fragments) {
    if (fragments instanceof Collection<Frag_I<?>>) {
      var fragArray = ((Collection<Frag_I<?>>) fragments).toArray(new Frag_I<?>[0]);
      return new InlineContainerElement(tagName).addContent(fragArray);
    } else {
      var fragList = new ArrayList<Frag_I<?>>();
      fragments.forEach(fragList::add);
      return new InlineContainerElement(tagName).addContent(fragList.toArray(new Frag_I<?>[0]));
    }
  }

  public static InlineContainerElement inlineContainer(String tagName,
      CharSequence... textContent) {
    return new InlineContainerElement(tagName).addContent(textContent);
  }

  public static InlineContainerElement inlineContainer(String tagName) {
    return new InlineContainerElement(tagName);
  }

  public static BlockVoidElement blockVoidElement(String tagName, Attr_I<?>... attributes) {
    return new BlockVoidElement(tagName).addAttributes(attributes);
  }

  public static BlockVoidElement blockVoidElement(String tagName) {
    return new BlockVoidElement(tagName);
  }

  public static InlineVoidElement inlineVoidElement(String tagName, Attr_I<?>... attributes) {
    return new InlineVoidElement(tagName).addAttributes(attributes);
  }

  public static InlineVoidElement inlineVoidElement(String tagName) {
    return new InlineVoidElement(tagName);
  }

  public static InlineText text(String content) {
    return new InlineText(content);
  }

  public static InlineText t(String content) {
    return new InlineText(content);
  }

  public static InlineContainerElement a(Frag_I<?>... fragments) {
    return inlineContainer("a", fragments);
  }

  public static InlineContainerElement a(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("a", fragments);
  }

  public static InlineContainerElement a(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("a", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("a", all);
  }

  public static InlineContainerElement a(CharSequence... textContent) {
    return inlineContainer("a", textContent);
  }

  public static InlineContainerElement a() {
    return inlineContainer("a");
  }

  public static InlineContainerElement abbr(Frag_I<?>... fragments) {
    return inlineContainer("abbr", fragments);
  }

  public static InlineContainerElement abbr(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("abbr", fragments);
  }

  public static InlineContainerElement abbr(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("abbr", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("abbr", all);
  }

  public static InlineContainerElement abbr(CharSequence... textContent) {
    return inlineContainer("abbr", textContent);
  }

  public static InlineContainerElement abbr() {
    return inlineContainer("abbr");
  }

  public static BlockContainerElement address(Frag_I<?>... fragments) {
    return blockContainer("address", fragments);
  }

  public static BlockContainerElement address(Iterable<Frag_I<?>> fragments) {
    return blockContainer("address", fragments);
  }

  public static BlockContainerElement address(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("address", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("address", all);
  }

  public static BlockContainerElement address(CharSequence... textContent) {
    return blockContainer("address", textContent);
  }

  public static BlockContainerElement address() {
    return blockContainer("address");
  }

  public static InlineVoidElement area(Attr_I<?>... attributes) {
    return inlineVoidElement("area", attributes);
  }

  public static InlineVoidElement area() {
    return inlineVoidElement("area");
  }

  public static BlockContainerElement article(Frag_I<?>... fragments) {
    return blockContainer("article", fragments);
  }

  public static BlockContainerElement article(Iterable<Frag_I<?>> fragments) {
    return blockContainer("article", fragments);
  }

  public static BlockContainerElement article(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("article", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("article", all);
  }

  public static BlockContainerElement article(CharSequence... textContent) {
    return blockContainer("article", textContent);
  }

  public static BlockContainerElement article() {
    return blockContainer("article");
  }

  public static BlockContainerElement aside(Frag_I<?>... fragments) {
    return blockContainer("aside", fragments);
  }

  public static BlockContainerElement aside(Iterable<Frag_I<?>> fragments) {
    return blockContainer("aside", fragments);
  }

  public static BlockContainerElement aside(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("aside", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("aside", all);
  }

  public static BlockContainerElement aside(CharSequence... textContent) {
    return blockContainer("aside", textContent);
  }

  public static BlockContainerElement aside() {
    return blockContainer("aside");
  }

  public static InlineContainerElement audio(Frag_I<?>... fragments) {
    return inlineContainer("audio", fragments);
  }

  public static InlineContainerElement audio(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("audio", fragments);
  }

  public static InlineContainerElement audio(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("audio", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("audio", all);
  }

  public static InlineContainerElement audio(CharSequence... textContent) {
    return inlineContainer("audio", textContent);
  }

  public static InlineContainerElement audio() {
    return inlineContainer("audio");
  }

  public static InlineContainerElement b(Frag_I<?>... fragments) {
    return inlineContainer("b", fragments);
  }

  public static InlineContainerElement b(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("b", fragments);
  }

  public static InlineContainerElement b(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("b", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("b", all);
  }

  public static InlineContainerElement b(CharSequence... textContent) {
    return inlineContainer("b", textContent);
  }

  public static InlineContainerElement b() {
    return inlineContainer("b");
  }

  public static BlockVoidElement base(Attr_I<?>... attributes) {
    return blockVoidElement("base", attributes);
  }

  public static BlockVoidElement base() {
    return blockVoidElement("base");
  }

  public static InlineContainerElement bdi(Frag_I<?>... fragments) {
    return inlineContainer("bdi", fragments);
  }

  public static InlineContainerElement bdi(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("bdi", fragments);
  }

  public static InlineContainerElement bdi(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("bdi", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("bdi", all);
  }

  public static InlineContainerElement bdi(CharSequence... textContent) {
    return inlineContainer("bdi", textContent);
  }

  public static InlineContainerElement bdi() {
    return inlineContainer("bdi");
  }

  public static InlineContainerElement bdo(Frag_I<?>... fragments) {
    return inlineContainer("bdo", fragments);
  }

  public static InlineContainerElement bdo(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("bdo", fragments);
  }

  public static InlineContainerElement bdo(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("bdo", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("bdo", all);
  }

  public static InlineContainerElement bdo(CharSequence... textContent) {
    return inlineContainer("bdo", textContent);
  }

  public static InlineContainerElement bdo() {
    return inlineContainer("bdo");
  }

  public static BlockContainerElement blockquote(Frag_I<?>... fragments) {
    return blockContainer("blockquote", fragments);
  }

  public static BlockContainerElement blockquote(Iterable<Frag_I<?>> fragments) {
    return blockContainer("blockquote", fragments);
  }

  public static BlockContainerElement blockquote(Frag_I<?> first,
      Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("blockquote", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("blockquote", all);
  }

  public static BlockContainerElement blockquote(CharSequence... textContent) {
    return blockContainer("blockquote", textContent);
  }

  public static BlockContainerElement blockquote() {
    return blockContainer("blockquote");
  }

  public static BlockContainerElement body(Frag_I<?>... fragments) {
    return blockContainer("body", fragments);
  }

  public static BlockContainerElement body(Iterable<Frag_I<?>> fragments) {
    return blockContainer("body", fragments);
  }

  public static BlockContainerElement body(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("body", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("body", all);
  }

  public static BlockContainerElement body(CharSequence... textContent) {
    return blockContainer("body", textContent);
  }

  public static BlockContainerElement body() {
    return blockContainer("body");
  }

  public static InlineVoidElement br(Attr_I<?>... attributes) {
    return inlineVoidElement("br", attributes);
  }

  public static InlineVoidElement br() {
    return inlineVoidElement("br");
  }

  public static InlineContainerElement button(Frag_I<?>... fragments) {
    return inlineContainer("button", fragments);
  }

  public static InlineContainerElement button(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("button", fragments);
  }

  public static InlineContainerElement button(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("button", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("button", all);
  }

  public static InlineContainerElement button(CharSequence... textContent) {
    return inlineContainer("button", textContent);
  }

  public static InlineContainerElement button() {
    return inlineContainer("button");
  }

  public static InlineContainerElement canvas(Frag_I<?>... fragments) {
    return inlineContainer("canvas", fragments);
  }

  public static InlineContainerElement canvas(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("canvas", fragments);
  }

  public static InlineContainerElement canvas(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("canvas", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("canvas", all);
  }

  public static InlineContainerElement canvas(CharSequence... textContent) {
    return inlineContainer("canvas", textContent);
  }

  public static InlineContainerElement canvas() {
    return inlineContainer("canvas");
  }

  public static BlockContainerElement caption(Frag_I<?>... fragments) {
    return blockContainer("caption", fragments);
  }

  public static BlockContainerElement caption(Iterable<Frag_I<?>> fragments) {
    return blockContainer("caption", fragments);
  }

  public static BlockContainerElement caption(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("caption", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("caption", all);
  }

  public static BlockContainerElement caption(CharSequence... textContent) {
    return blockContainer("caption", textContent);
  }

  public static BlockContainerElement caption() {
    return blockContainer("caption");
  }

  public static InlineContainerElement cite(Frag_I<?>... fragments) {
    return inlineContainer("cite", fragments);
  }

  public static InlineContainerElement cite(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("cite", fragments);
  }

  public static InlineContainerElement cite(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("cite", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("cite", all);
  }

  public static InlineContainerElement cite(CharSequence... textContent) {
    return inlineContainer("cite", textContent);
  }

  public static InlineContainerElement cite() {
    return inlineContainer("cite");
  }

  public static InlineContainerElement code(Frag_I<?>... fragments) {
    return inlineContainer("code", fragments);
  }

  public static InlineContainerElement code(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("code", fragments);
  }

  public static InlineContainerElement code(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("code", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("code", all);
  }

  public static InlineContainerElement code(CharSequence... textContent) {
    return inlineContainer("code", textContent);
  }

  public static InlineContainerElement code() {
    return inlineContainer("code");
  }

  public static BlockVoidElement col(Attr_I<?>... attributes) {
    return blockVoidElement("col", attributes);
  }

  public static BlockVoidElement col() {
    return blockVoidElement("col");
  }

  public static BlockContainerElement colgroup(Frag_I<?>... fragments) {
    return blockContainer("colgroup", fragments);
  }

  public static BlockContainerElement colgroup(Iterable<Frag_I<?>> fragments) {
    return blockContainer("colgroup", fragments);
  }

  public static BlockContainerElement colgroup(Frag_I<?> first,
      Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("colgroup", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("colgroup", all);
  }

  public static BlockContainerElement colgroup(CharSequence... textContent) {
    return blockContainer("colgroup", textContent);
  }

  public static BlockContainerElement colgroup() {
    return blockContainer("colgroup");
  }

  public static InlineContainerElement data(Frag_I<?>... fragments) {
    return inlineContainer("data", fragments);
  }

  public static InlineContainerElement data(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("data", fragments);
  }

  public static InlineContainerElement data(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("data", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("data", all);
  }

  public static InlineContainerElement data(CharSequence... textContent) {
    return inlineContainer("data", textContent);
  }

  public static InlineContainerElement data() {
    return inlineContainer("data");
  }

  public static InlineContainerElement datalist(Frag_I<?>... fragments) {
    return inlineContainer("datalist", fragments);
  }

  public static InlineContainerElement datalist(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("datalist", fragments);
  }

  public static InlineContainerElement datalist(Frag_I<?> first,
      Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("datalist", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("datalist", all);
  }

  public static InlineContainerElement datalist(CharSequence... textContent) {
    return inlineContainer("datalist", textContent);
  }

  public static InlineContainerElement datalist() {
    return inlineContainer("datalist");
  }

  public static BlockContainerElement dd(Frag_I<?>... fragments) {
    return blockContainer("dd", fragments);
  }

  public static BlockContainerElement dd(Iterable<Frag_I<?>> fragments) {
    return blockContainer("dd", fragments);
  }

  public static BlockContainerElement dd(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("dd", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("dd", all);
  }

  public static BlockContainerElement dd(CharSequence... textContent) {
    return blockContainer("dd", textContent);
  }

  public static BlockContainerElement dd() {
    return blockContainer("dd");
  }

  public static InlineContainerElement del(Frag_I<?>... fragments) {
    return inlineContainer("del", fragments);
  }

  public static InlineContainerElement del(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("del", fragments);
  }

  public static InlineContainerElement del(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("del", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("del", all);
  }

  public static InlineContainerElement del(CharSequence... textContent) {
    return inlineContainer("del", textContent);
  }

  public static InlineContainerElement del() {
    return inlineContainer("del");
  }

  public static BlockContainerElement details(Frag_I<?>... fragments) {
    return blockContainer("details", fragments);
  }

  public static BlockContainerElement details(Iterable<Frag_I<?>> fragments) {
    return blockContainer("details", fragments);
  }

  public static BlockContainerElement details(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("details", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("details", all);
  }

  public static BlockContainerElement details(CharSequence... textContent) {
    return blockContainer("details", textContent);
  }

  public static BlockContainerElement details() {
    return blockContainer("details");
  }

  public static InlineContainerElement dfn(Frag_I<?>... fragments) {
    return inlineContainer("dfn", fragments);
  }

  public static InlineContainerElement dfn(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("dfn", fragments);
  }

  public static InlineContainerElement dfn(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("dfn", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("dfn", all);
  }

  public static InlineContainerElement dfn(CharSequence... textContent) {
    return inlineContainer("dfn", textContent);
  }

  public static InlineContainerElement dfn() {
    return inlineContainer("dfn");
  }

  public static BlockContainerElement dialog(Frag_I<?>... fragments) {
    return blockContainer("dialog", fragments);
  }

  public static BlockContainerElement dialog(Iterable<Frag_I<?>> fragments) {
    return blockContainer("dialog", fragments);
  }

  public static BlockContainerElement dialog(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("dialog", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("dialog", all);
  }

  public static BlockContainerElement dialog(CharSequence... textContent) {
    return blockContainer("dialog", textContent);
  }

  public static BlockContainerElement dialog() {
    return blockContainer("dialog");
  }

  public static BlockContainerElement div(Frag_I<?>... fragments) {
    return blockContainer("div", fragments);
  }

  public static BlockContainerElement div(Iterable<Frag_I<?>> fragments) {
    return blockContainer("div", fragments);
  }

  public static BlockContainerElement div(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("div", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("div", all);
  }

  public static BlockContainerElement div(CharSequence... textContent) {
    return blockContainer("div", textContent);
  }

  public static BlockContainerElement div() {
    return blockContainer("div");
  }

  public static BlockContainerElement dl(Frag_I<?>... fragments) {
    return blockContainer("dl", fragments);
  }

  public static BlockContainerElement dl(Iterable<Frag_I<?>> fragments) {
    return blockContainer("dl", fragments);
  }

  public static BlockContainerElement dl(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("dl", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("dl", all);
  }

  public static BlockContainerElement dl(CharSequence... textContent) {
    return blockContainer("dl", textContent);
  }

  public static BlockContainerElement dl() {
    return blockContainer("dl");
  }

  public static BlockContainerElement dt(Frag_I<?>... fragments) {
    return blockContainer("dt", fragments);
  }

  public static BlockContainerElement dt(Iterable<Frag_I<?>> fragments) {
    return blockContainer("dt", fragments);
  }

  public static BlockContainerElement dt(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("dt", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("dt", all);
  }

  public static BlockContainerElement dt(CharSequence... textContent) {
    return blockContainer("dt", textContent);
  }

  public static BlockContainerElement dt() {
    return blockContainer("dt");
  }

  public static InlineContainerElement em(Frag_I<?>... fragments) {
    return inlineContainer("em", fragments);
  }

  public static InlineContainerElement em(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("em", fragments);
  }

  public static InlineContainerElement em(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("em", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("em", all);
  }

  public static InlineContainerElement em(CharSequence... textContent) {
    return inlineContainer("em", textContent);
  }

  public static InlineContainerElement em() {
    return inlineContainer("em");
  }

  public static InlineVoidElement embed(Attr_I<?>... attributes) {
    return inlineVoidElement("embed", attributes);
  }

  public static InlineVoidElement embed() {
    return inlineVoidElement("embed");
  }

  public static BlockContainerElement fieldset(Frag_I<?>... fragments) {
    return blockContainer("fieldset", fragments);
  }

  public static BlockContainerElement fieldset(Iterable<Frag_I<?>> fragments) {
    return blockContainer("fieldset", fragments);
  }

  public static BlockContainerElement fieldset(Frag_I<?> first,
      Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("fieldset", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("fieldset", all);
  }

  public static BlockContainerElement fieldset(CharSequence... textContent) {
    return blockContainer("fieldset", textContent);
  }

  public static BlockContainerElement fieldset() {
    return blockContainer("fieldset");
  }

  public static BlockContainerElement figcaption(Frag_I<?>... fragments) {
    return blockContainer("figcaption", fragments);
  }

  public static BlockContainerElement figcaption(Iterable<Frag_I<?>> fragments) {
    return blockContainer("figcaption", fragments);
  }

  public static BlockContainerElement figcaption(Frag_I<?> first,
      Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("figcaption", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("figcaption", all);
  }

  public static BlockContainerElement figcaption(CharSequence... textContent) {
    return blockContainer("figcaption", textContent);
  }

  public static BlockContainerElement figcaption() {
    return blockContainer("figcaption");
  }

  public static BlockContainerElement figure(Frag_I<?>... fragments) {
    return blockContainer("figure", fragments);
  }

  public static BlockContainerElement figure(Iterable<Frag_I<?>> fragments) {
    return blockContainer("figure", fragments);
  }

  public static BlockContainerElement figure(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("figure", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("figure", all);
  }

  public static BlockContainerElement figure(CharSequence... textContent) {
    return blockContainer("figure", textContent);
  }

  public static BlockContainerElement figure() {
    return blockContainer("figure");
  }

  public static BlockContainerElement footer(Frag_I<?>... fragments) {
    return blockContainer("footer", fragments);
  }

  public static BlockContainerElement footer(Iterable<Frag_I<?>> fragments) {
    return blockContainer("footer", fragments);
  }

  public static BlockContainerElement footer(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("footer", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("footer", all);
  }

  public static BlockContainerElement footer(CharSequence... textContent) {
    return blockContainer("footer", textContent);
  }

  public static BlockContainerElement footer() {
    return blockContainer("footer");
  }

  public static BlockContainerElement form(Frag_I<?>... fragments) {
    return blockContainer("form", fragments);
  }

  public static BlockContainerElement form(Iterable<Frag_I<?>> fragments) {
    return blockContainer("form", fragments);
  }

  public static BlockContainerElement form(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("form", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("form", all);
  }

  public static BlockContainerElement form(CharSequence... textContent) {
    return blockContainer("form", textContent);
  }

  public static BlockContainerElement form() {
    return blockContainer("form");
  }

  public static BlockContainerElement h1(Frag_I<?>... fragments) {
    return blockContainer("h1", fragments);
  }

  public static BlockContainerElement h1(Iterable<Frag_I<?>> fragments) {
    return blockContainer("h1", fragments);
  }

  public static BlockContainerElement h1(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("h1", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("h1", all);
  }

  public static BlockContainerElement h1(CharSequence... textContent) {
    return blockContainer("h1", textContent);
  }

  public static BlockContainerElement h1() {
    return blockContainer("h1");
  }

  public static BlockContainerElement h2(Frag_I<?>... fragments) {
    return blockContainer("h2", fragments);
  }

  public static BlockContainerElement h2(Iterable<Frag_I<?>> fragments) {
    return blockContainer("h2", fragments);
  }

  public static BlockContainerElement h2(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("h2", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("h2", all);
  }

  public static BlockContainerElement h2(CharSequence... textContent) {
    return blockContainer("h2", textContent);
  }

  public static BlockContainerElement h2() {
    return blockContainer("h2");
  }

  public static BlockContainerElement h3(Frag_I<?>... fragments) {
    return blockContainer("h3", fragments);
  }

  public static BlockContainerElement h3(Iterable<Frag_I<?>> fragments) {
    return blockContainer("h3", fragments);
  }

  public static BlockContainerElement h3(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("h3", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("h3", all);
  }

  public static BlockContainerElement h3(CharSequence... textContent) {
    return blockContainer("h3", textContent);
  }

  public static BlockContainerElement h3() {
    return blockContainer("h3");
  }

  public static BlockContainerElement h4(Frag_I<?>... fragments) {
    return blockContainer("h4", fragments);
  }

  public static BlockContainerElement h4(Iterable<Frag_I<?>> fragments) {
    return blockContainer("h4", fragments);
  }

  public static BlockContainerElement h4(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("h4", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("h4", all);
  }

  public static BlockContainerElement h4(CharSequence... textContent) {
    return blockContainer("h4", textContent);
  }

  public static BlockContainerElement h4() {
    return blockContainer("h4");
  }

  public static BlockContainerElement h5(Frag_I<?>... fragments) {
    return blockContainer("h5", fragments);
  }

  public static BlockContainerElement h5(Iterable<Frag_I<?>> fragments) {
    return blockContainer("h5", fragments);
  }

  public static BlockContainerElement h5(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("h5", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("h5", all);
  }

  public static BlockContainerElement h5(CharSequence... textContent) {
    return blockContainer("h5", textContent);
  }

  public static BlockContainerElement h5() {
    return blockContainer("h5");
  }

  public static BlockContainerElement h6(Frag_I<?>... fragments) {
    return blockContainer("h6", fragments);
  }

  public static BlockContainerElement h6(Iterable<Frag_I<?>> fragments) {
    return blockContainer("h6", fragments);
  }

  public static BlockContainerElement h6(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("h6", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("h6", all);
  }

  public static BlockContainerElement h6(CharSequence... textContent) {
    return blockContainer("h6", textContent);
  }

  public static BlockContainerElement h6() {
    return blockContainer("h6");
  }

  public static BlockContainerElement head(Frag_I<?>... fragments) {
    return blockContainer("head", fragments);
  }

  public static BlockContainerElement head(Iterable<Frag_I<?>> fragments) {
    return blockContainer("head", fragments);
  }

  public static BlockContainerElement head(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("head", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("head", all);
  }

  public static BlockContainerElement head(CharSequence... textContent) {
    return blockContainer("head", textContent);
  }

  public static BlockContainerElement head() {
    return blockContainer("head");
  }

  public static BlockContainerElement header(Frag_I<?>... fragments) {
    return blockContainer("header", fragments);
  }

  public static BlockContainerElement header(Iterable<Frag_I<?>> fragments) {
    return blockContainer("header", fragments);
  }

  public static BlockContainerElement header(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("header", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("header", all);
  }

  public static BlockContainerElement header(CharSequence... textContent) {
    return blockContainer("header", textContent);
  }

  public static BlockContainerElement header() {
    return blockContainer("header");
  }

  public static BlockContainerElement hgroup(Frag_I<?>... fragments) {
    return blockContainer("hgroup", fragments);
  }

  public static BlockContainerElement hgroup(Iterable<Frag_I<?>> fragments) {
    return blockContainer("hgroup", fragments);
  }

  public static BlockContainerElement hgroup(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("hgroup", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("hgroup", all);
  }

  public static BlockContainerElement hgroup(CharSequence... textContent) {
    return blockContainer("hgroup", textContent);
  }

  public static BlockContainerElement hgroup() {
    return blockContainer("hgroup");
  }

  public static BlockVoidElement hr(Attr_I<?>... attributes) {
    return blockVoidElement("hr", attributes);
  }

  public static BlockVoidElement hr() {
    return blockVoidElement("hr");
  }

  public static BlockContainerElement html(Frag_I<?>... fragments) {
    return blockContainer("html", fragments);
  }

  public static BlockContainerElement html(Iterable<Frag_I<?>> fragments) {
    return blockContainer("html", fragments);
  }

  public static BlockContainerElement html(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("html", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("html", all);
  }

  public static BlockContainerElement html(CharSequence... textContent) {
    return blockContainer("html", textContent);
  }

  public static BlockContainerElement html() {
    return blockContainer("html");
  }

  public static InlineContainerElement i(Frag_I<?>... fragments) {
    return inlineContainer("i", fragments);
  }

  public static InlineContainerElement i(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("i", fragments);
  }

  public static InlineContainerElement i(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("i", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("i", all);
  }

  public static InlineContainerElement i(CharSequence... textContent) {
    return inlineContainer("i", textContent);
  }

  public static InlineContainerElement i() {
    return inlineContainer("i");
  }

  public static InlineContainerElement iframe(Frag_I<?>... fragments) {
    return inlineContainer("iframe", fragments);
  }

  public static InlineContainerElement iframe(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("iframe", fragments);
  }

  public static InlineContainerElement iframe(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("iframe", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("iframe", all);
  }

  public static InlineContainerElement iframe(CharSequence... textContent) {
    return inlineContainer("iframe", textContent);
  }

  public static InlineContainerElement iframe() {
    return inlineContainer("iframe");
  }

  public static InlineVoidElement img(Attr_I<?>... attributes) {
    return inlineVoidElement("img", attributes);
  }

  public static InlineVoidElement img() {
    return inlineVoidElement("img");
  }

  public static InlineVoidElement input(Attr_I<?>... attributes) {
    return inlineVoidElement("input", attributes);
  }

  public static InlineVoidElement input() {
    return inlineVoidElement("input");
  }

  public static InlineContainerElement ins(Frag_I<?>... fragments) {
    return inlineContainer("ins", fragments);
  }

  public static InlineContainerElement ins(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("ins", fragments);
  }

  public static InlineContainerElement ins(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("ins", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("ins", all);
  }

  public static InlineContainerElement ins(CharSequence... textContent) {
    return inlineContainer("ins", textContent);
  }

  public static InlineContainerElement ins() {
    return inlineContainer("ins");
  }

  public static InlineContainerElement kbd(Frag_I<?>... fragments) {
    return inlineContainer("kbd", fragments);
  }

  public static InlineContainerElement kbd(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("kbd", fragments);
  }

  public static InlineContainerElement kbd(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("kbd", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("kbd", all);
  }

  public static InlineContainerElement kbd(CharSequence... textContent) {
    return inlineContainer("kbd", textContent);
  }

  public static InlineContainerElement kbd() {
    return inlineContainer("kbd");
  }

  public static InlineContainerElement label(Frag_I<?>... fragments) {
    return inlineContainer("label", fragments);
  }

  public static InlineContainerElement label(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("label", fragments);
  }

  public static InlineContainerElement label(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("label", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("label", all);
  }

  public static InlineContainerElement label(CharSequence... textContent) {
    return inlineContainer("label", textContent);
  }

  public static InlineContainerElement label() {
    return inlineContainer("label");
  }

  public static BlockContainerElement legend(Frag_I<?>... fragments) {
    return blockContainer("legend", fragments);
  }

  public static BlockContainerElement legend(Iterable<Frag_I<?>> fragments) {
    return blockContainer("legend", fragments);
  }

  public static BlockContainerElement legend(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("legend", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("legend", all);
  }

  public static BlockContainerElement legend(CharSequence... textContent) {
    return blockContainer("legend", textContent);
  }

  public static BlockContainerElement legend() {
    return blockContainer("legend");
  }

  public static BlockContainerElement li(Frag_I<?>... fragments) {
    return blockContainer("li", fragments);
  }

  public static BlockContainerElement li(Iterable<Frag_I<?>> fragments) {
    return blockContainer("li", fragments);
  }

  public static BlockContainerElement li(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("li", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("li", all);
  }

  public static BlockContainerElement li(CharSequence... textContent) {
    return blockContainer("li", textContent);
  }

  public static BlockContainerElement li() {
    return blockContainer("li");
  }

  public static InlineVoidElement link(Attr_I<?>... attributes) {
    return inlineVoidElement("link", attributes);
  }

  public static InlineVoidElement link() {
    return inlineVoidElement("link");
  }

  public static BlockContainerElement main(Frag_I<?>... fragments) {
    return blockContainer("main", fragments);
  }

  public static BlockContainerElement main(Iterable<Frag_I<?>> fragments) {
    return blockContainer("main", fragments);
  }

  public static BlockContainerElement main(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("main", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("main", all);
  }

  public static BlockContainerElement main(CharSequence... textContent) {
    return blockContainer("main", textContent);
  }

  public static BlockContainerElement main() {
    return blockContainer("main");
  }

  public static InlineContainerElement map(Frag_I<?>... fragments) {
    return inlineContainer("map", fragments);
  }

  public static InlineContainerElement map(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("map", fragments);
  }

  public static InlineContainerElement map(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("map", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("map", all);
  }

  public static InlineContainerElement map(CharSequence... textContent) {
    return inlineContainer("map", textContent);
  }

  public static InlineContainerElement map() {
    return inlineContainer("map");
  }

  public static InlineContainerElement mark(Frag_I<?>... fragments) {
    return inlineContainer("mark", fragments);
  }

  public static InlineContainerElement mark(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("mark", fragments);
  }

  public static InlineContainerElement mark(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("mark", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("mark", all);
  }

  public static InlineContainerElement mark(CharSequence... textContent) {
    return inlineContainer("mark", textContent);
  }

  public static InlineContainerElement mark() {
    return inlineContainer("mark");
  }

  public static InlineContainerElement math(Frag_I<?>... fragments) {
    return inlineContainer("math", fragments);
  }

  public static InlineContainerElement math(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("math", fragments);
  }

  public static InlineContainerElement math(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("math", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("math", all);
  }

  public static InlineContainerElement math(CharSequence... textContent) {
    return inlineContainer("math", textContent);
  }

  public static InlineContainerElement math() {
    return inlineContainer("math");
  }

  public static BlockContainerElement menu(Frag_I<?>... fragments) {
    return blockContainer("menu", fragments);
  }

  public static BlockContainerElement menu(Iterable<Frag_I<?>> fragments) {
    return blockContainer("menu", fragments);
  }

  public static BlockContainerElement menu(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("menu", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("menu", all);
  }

  public static BlockContainerElement menu(CharSequence... textContent) {
    return blockContainer("menu", textContent);
  }

  public static BlockContainerElement menu() {
    return blockContainer("menu");
  }

  public static BlockVoidElement meta(Attr_I<?>... attributes) {
    return blockVoidElement("meta", attributes);
  }

  public static BlockVoidElement meta() {
    return blockVoidElement("meta");
  }

  public static InlineContainerElement meter(Frag_I<?>... fragments) {
    return inlineContainer("meter", fragments);
  }

  public static InlineContainerElement meter(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("meter", fragments);
  }

  public static InlineContainerElement meter(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("meter", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("meter", all);
  }

  public static InlineContainerElement meter(CharSequence... textContent) {
    return inlineContainer("meter", textContent);
  }

  public static InlineContainerElement meter() {
    return inlineContainer("meter");
  }

  public static BlockContainerElement nav(Frag_I<?>... fragments) {
    return blockContainer("nav", fragments);
  }

  public static BlockContainerElement nav(Iterable<Frag_I<?>> fragments) {
    return blockContainer("nav", fragments);
  }

  public static BlockContainerElement nav(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("nav", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("nav", all);
  }

  public static BlockContainerElement nav(CharSequence... textContent) {
    return blockContainer("nav", textContent);
  }

  public static BlockContainerElement nav() {
    return blockContainer("nav");
  }

  public static InlineContainerElement noscript(Frag_I<?>... fragments) {
    return inlineContainer("noscript", fragments);
  }

  public static InlineContainerElement noscript(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("noscript", fragments);
  }

  public static InlineContainerElement noscript(Frag_I<?> first,
      Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("noscript", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("noscript", all);
  }

  public static InlineContainerElement noscript(CharSequence... textContent) {
    return inlineContainer("noscript", textContent);
  }

  public static InlineContainerElement noscript() {
    return inlineContainer("noscript");
  }

  public static InlineContainerElement object(Frag_I<?>... fragments) {
    return inlineContainer("object", fragments);
  }

  public static InlineContainerElement object(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("object", fragments);
  }

  public static InlineContainerElement object(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("object", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("object", all);
  }

  public static InlineContainerElement object(CharSequence... textContent) {
    return inlineContainer("object", textContent);
  }

  public static InlineContainerElement object() {
    return inlineContainer("object");
  }

  public static BlockContainerElement ol(Frag_I<?>... fragments) {
    return blockContainer("ol", fragments);
  }

  public static BlockContainerElement ol(Iterable<Frag_I<?>> fragments) {
    return blockContainer("ol", fragments);
  }

  public static BlockContainerElement ol(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("ol", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("ol", all);
  }

  public static BlockContainerElement ol(CharSequence... textContent) {
    return blockContainer("ol", textContent);
  }

  public static BlockContainerElement ol() {
    return blockContainer("ol");
  }

  public static BlockContainerElement optgroup(Frag_I<?>... fragments) {
    return blockContainer("optgroup", fragments);
  }

  public static BlockContainerElement optgroup(Iterable<Frag_I<?>> fragments) {
    return blockContainer("optgroup", fragments);
  }

  public static BlockContainerElement optgroup(Frag_I<?> first,
      Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("optgroup", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("optgroup", all);
  }

  public static BlockContainerElement optgroup(CharSequence... textContent) {
    return blockContainer("optgroup", textContent);
  }

  public static BlockContainerElement optgroup() {
    return blockContainer("optgroup");
  }

  public static BlockContainerElement option(Frag_I<?>... fragments) {
    return blockContainer("option", fragments);
  }

  public static BlockContainerElement option(Iterable<Frag_I<?>> fragments) {
    return blockContainer("option", fragments);
  }

  public static BlockContainerElement option(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("option", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("option", all);
  }

  public static BlockContainerElement option(CharSequence... textContent) {
    return blockContainer("option", textContent);
  }

  public static BlockContainerElement option() {
    return blockContainer("option");
  }

  public static InlineContainerElement output(Frag_I<?>... fragments) {
    return inlineContainer("output", fragments);
  }

  public static InlineContainerElement output(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("output", fragments);
  }

  public static InlineContainerElement output(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("output", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("output", all);
  }

  public static InlineContainerElement output(CharSequence... textContent) {
    return inlineContainer("output", textContent);
  }

  public static InlineContainerElement output() {
    return inlineContainer("output");
  }

  public static BlockContainerElement p(Frag_I<?>... fragments) {
    return blockContainer("p", fragments);
  }

  public static BlockContainerElement p(Iterable<Frag_I<?>> fragments) {
    return blockContainer("p", fragments);
  }

  public static BlockContainerElement p(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("p", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("p", all);
  }

  public static BlockContainerElement p(CharSequence... textContent) {
    return blockContainer("p", textContent);
  }

  public static BlockContainerElement p() {
    return blockContainer("p");
  }

  public static InlineContainerElement picture(Frag_I<?>... fragments) {
    return inlineContainer("picture", fragments);
  }

  public static InlineContainerElement picture(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("picture", fragments);
  }

  public static InlineContainerElement picture(Frag_I<?> first,
      Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("picture", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("picture", all);
  }

  public static InlineContainerElement picture(CharSequence... textContent) {
    return inlineContainer("picture", textContent);
  }

  public static InlineContainerElement picture() {
    return inlineContainer("picture");
  }

  public static BlockContainerElement pre(Frag_I<?>... fragments) {
    return blockContainer("pre", fragments);
  }

  public static BlockContainerElement pre(Iterable<Frag_I<?>> fragments) {
    return blockContainer("pre", fragments);
  }

  public static BlockContainerElement pre(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("pre", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("pre", all);
  }

  public static BlockContainerElement pre(CharSequence... textContent) {
    return blockContainer("pre", textContent);
  }

  public static BlockContainerElement pre() {
    return blockContainer("pre");
  }

  public static InlineContainerElement progress(Frag_I<?>... fragments) {
    return inlineContainer("progress", fragments);
  }

  public static InlineContainerElement progress(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("progress", fragments);
  }

  public static InlineContainerElement progress(Frag_I<?> first,
      Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("progress", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("progress", all);
  }

  public static InlineContainerElement progress(CharSequence... textContent) {
    return inlineContainer("progress", textContent);
  }

  public static InlineContainerElement progress() {
    return inlineContainer("progress");
  }

  public static InlineContainerElement q(Frag_I<?>... fragments) {
    return inlineContainer("q", fragments);
  }

  public static InlineContainerElement q(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("q", fragments);
  }

  public static InlineContainerElement q(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("q", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("q", all);
  }

  public static InlineContainerElement q(CharSequence... textContent) {
    return inlineContainer("q", textContent);
  }

  public static InlineContainerElement q() {
    return inlineContainer("q");
  }

  public static BlockContainerElement rp(Frag_I<?>... fragments) {
    return blockContainer("rp", fragments);
  }

  public static BlockContainerElement rp(Iterable<Frag_I<?>> fragments) {
    return blockContainer("rp", fragments);
  }

  public static BlockContainerElement rp(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("rp", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("rp", all);
  }

  public static BlockContainerElement rp(CharSequence... textContent) {
    return blockContainer("rp", textContent);
  }

  public static BlockContainerElement rp() {
    return blockContainer("rp");
  }

  public static BlockContainerElement rt(Frag_I<?>... fragments) {
    return blockContainer("rt", fragments);
  }

  public static BlockContainerElement rt(Iterable<Frag_I<?>> fragments) {
    return blockContainer("rt", fragments);
  }

  public static BlockContainerElement rt(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("rt", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("rt", all);
  }

  public static BlockContainerElement rt(CharSequence... textContent) {
    return blockContainer("rt", textContent);
  }

  public static BlockContainerElement rt() {
    return blockContainer("rt");
  }

  public static InlineContainerElement ruby(Frag_I<?>... fragments) {
    return inlineContainer("ruby", fragments);
  }

  public static InlineContainerElement ruby(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("ruby", fragments);
  }

  public static InlineContainerElement ruby(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("ruby", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("ruby", all);
  }

  public static InlineContainerElement ruby(CharSequence... textContent) {
    return inlineContainer("ruby", textContent);
  }

  public static InlineContainerElement ruby() {
    return inlineContainer("ruby");
  }

  public static InlineContainerElement s(Frag_I<?>... fragments) {
    return inlineContainer("s", fragments);
  }

  public static InlineContainerElement s(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("s", fragments);
  }

  public static InlineContainerElement s(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("s", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("s", all);
  }

  public static InlineContainerElement s(CharSequence... textContent) {
    return inlineContainer("s", textContent);
  }

  public static InlineContainerElement s() {
    return inlineContainer("s");
  }

  public static InlineContainerElement samp(Frag_I<?>... fragments) {
    return inlineContainer("samp", fragments);
  }

  public static InlineContainerElement samp(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("samp", fragments);
  }

  public static InlineContainerElement samp(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("samp", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("samp", all);
  }

  public static InlineContainerElement samp(CharSequence... textContent) {
    return inlineContainer("samp", textContent);
  }

  public static InlineContainerElement samp() {
    return inlineContainer("samp");
  }

  public static BlockRawTextElement script(Attr_I<?>... attrs) {
    return new BlockRawTextElement("script").addAttributes(attrs);
  }

  public static BlockRawTextElement script(CharSequence... textContent) {
    return new BlockRawTextElement("script").addContent(textContent);
  }

  public static BlockRawTextElement script() {
    return new BlockRawTextElement("script");
  }

  public static BlockContainerElement search(Frag_I<?>... fragments) {
    return blockContainer("search", fragments);
  }

  public static BlockContainerElement search(Iterable<Frag_I<?>> fragments) {
    return blockContainer("search", fragments);
  }

  public static BlockContainerElement search(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("search", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("search", all);
  }

  public static BlockContainerElement search(CharSequence... textContent) {
    return blockContainer("search", textContent);
  }

  public static BlockContainerElement search() {
    return blockContainer("search");
  }

  public static BlockContainerElement section(Frag_I<?>... fragments) {
    return blockContainer("section", fragments);
  }

  public static BlockContainerElement section(Iterable<Frag_I<?>> fragments) {
    return blockContainer("section", fragments);
  }

  public static BlockContainerElement section(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("section", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("section", all);
  }

  public static BlockContainerElement section(CharSequence... textContent) {
    return blockContainer("section", textContent);
  }

  public static BlockContainerElement section() {
    return blockContainer("section");
  }

  public static InlineContainerElement select(Frag_I<?>... fragments) {
    return inlineContainer("select", fragments);
  }

  public static InlineContainerElement select(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("select", fragments);
  }

  public static InlineContainerElement select(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("select", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("select", all);
  }

  public static InlineContainerElement select(CharSequence... textContent) {
    return inlineContainer("select", textContent);
  }

  public static InlineContainerElement select() {
    return inlineContainer("select");
  }

  public static InlineContainerElement selectedcontent(Frag_I<?>... fragments) {
    return inlineContainer("selectedcontent", fragments);
  }

  public static InlineContainerElement selectedcontent(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("selectedcontent", fragments);
  }

  public static InlineContainerElement selectedcontent(Frag_I<?> first,
      Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("selectedcontent", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("selectedcontent", all);
  }

  public static InlineContainerElement selectedcontent(CharSequence... textContent) {
    return inlineContainer("selectedcontent", textContent);
  }

  public static InlineContainerElement selectedcontent() {
    return inlineContainer("selectedcontent");
  }

  public static InlineContainerElement slot(Frag_I<?>... fragments) {
    return inlineContainer("slot", fragments);
  }

  public static InlineContainerElement slot(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("slot", fragments);
  }

  public static InlineContainerElement slot(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("slot", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("slot", all);
  }

  public static InlineContainerElement slot(CharSequence... textContent) {
    return inlineContainer("slot", textContent);
  }

  public static InlineContainerElement slot() {
    return inlineContainer("slot");
  }

  public static InlineContainerElement small(Frag_I<?>... fragments) {
    return inlineContainer("small", fragments);
  }

  public static InlineContainerElement small(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("small", fragments);
  }

  public static InlineContainerElement small(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("small", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("small", all);
  }

  public static InlineContainerElement small(CharSequence... textContent) {
    return inlineContainer("small", textContent);
  }

  public static InlineContainerElement small() {
    return inlineContainer("small");
  }

  public static BlockVoidElement source(Attr_I<?>... attributes) {
    return blockVoidElement("source", attributes);
  }

  public static BlockVoidElement source() {
    return blockVoidElement("source");
  }

  public static InlineContainerElement span(Frag_I<?>... fragments) {
    return inlineContainer("span", fragments);
  }

  public static InlineContainerElement span(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("span", fragments);
  }

  public static InlineContainerElement span(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("span", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("span", all);
  }

  public static InlineContainerElement span(CharSequence... textContent) {
    return inlineContainer("span", textContent);
  }

  public static InlineContainerElement span() {
    return inlineContainer("span");
  }

  public static InlineContainerElement strong(Frag_I<?>... fragments) {
    return inlineContainer("strong", fragments);
  }

  public static InlineContainerElement strong(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("strong", fragments);
  }

  public static InlineContainerElement strong(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("strong", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("strong", all);
  }

  public static InlineContainerElement strong(CharSequence... textContent) {
    return inlineContainer("strong", textContent);
  }

  public static InlineContainerElement strong() {
    return inlineContainer("strong");
  }

  public static BlockRawTextElement style(Attr_I<?>... attrs) {
    return new BlockRawTextElement("style").addAttributes(attrs);
  }

  public static BlockRawTextElement style(CharSequence... textContent) {
    return new BlockRawTextElement("style").addContent(textContent);
  }

  public static BlockRawTextElement style() {
    return new BlockRawTextElement("style");
  }

  public static InlineContainerElement sub(Frag_I<?>... fragments) {
    return inlineContainer("sub", fragments);
  }

  public static InlineContainerElement sub(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("sub", fragments);
  }

  public static InlineContainerElement sub(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("sub", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("sub", all);
  }

  public static InlineContainerElement sub(CharSequence... textContent) {
    return inlineContainer("sub", textContent);
  }

  public static InlineContainerElement sub() {
    return inlineContainer("sub");
  }

  public static BlockContainerElement summary(Frag_I<?>... fragments) {
    return blockContainer("summary", fragments);
  }

  public static BlockContainerElement summary(Iterable<Frag_I<?>> fragments) {
    return blockContainer("summary", fragments);
  }

  public static BlockContainerElement summary(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("summary", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("summary", all);
  }

  public static BlockContainerElement summary(CharSequence... textContent) {
    return blockContainer("summary", textContent);
  }

  public static BlockContainerElement summary() {
    return blockContainer("summary");
  }

  public static InlineContainerElement sup(Frag_I<?>... fragments) {
    return inlineContainer("sup", fragments);
  }

  public static InlineContainerElement sup(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("sup", fragments);
  }

  public static InlineContainerElement sup(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("sup", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("sup", all);
  }

  public static InlineContainerElement sup(CharSequence... textContent) {
    return inlineContainer("sup", textContent);
  }

  public static InlineContainerElement sup() {
    return inlineContainer("sup");
  }

  public static InlineContainerElement svg(Frag_I<?>... fragments) {
    return inlineContainer("svg", fragments);
  }

  public static InlineContainerElement svg(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("svg", fragments);
  }

  public static InlineContainerElement svg(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("svg", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("svg", all);
  }

  public static InlineContainerElement svg(CharSequence... textContent) {
    return inlineContainer("svg", textContent);
  }

  public static InlineContainerElement svg() {
    return inlineContainer("svg");
  }

  public static BlockContainerElement table(Frag_I<?>... fragments) {
    return blockContainer("table", fragments);
  }

  public static BlockContainerElement table(Iterable<Frag_I<?>> fragments) {
    return blockContainer("table", fragments);
  }

  public static BlockContainerElement table(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("table", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("table", all);
  }

  public static BlockContainerElement table(CharSequence... textContent) {
    return blockContainer("table", textContent);
  }

  public static BlockContainerElement table() {
    return blockContainer("table");
  }

  public static BlockContainerElement tbody(Frag_I<?>... fragments) {
    return blockContainer("tbody", fragments);
  }

  public static BlockContainerElement tbody(Iterable<Frag_I<?>> fragments) {
    return blockContainer("tbody", fragments);
  }

  public static BlockContainerElement tbody(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("tbody", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("tbody", all);
  }

  public static BlockContainerElement tbody(CharSequence... textContent) {
    return blockContainer("tbody", textContent);
  }

  public static BlockContainerElement tbody() {
    return blockContainer("tbody");
  }

  public static BlockContainerElement td(Frag_I<?>... fragments) {
    return blockContainer("td", fragments);
  }

  public static BlockContainerElement td(Iterable<Frag_I<?>> fragments) {
    return blockContainer("td", fragments);
  }

  public static BlockContainerElement td(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("td", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("td", all);
  }

  public static BlockContainerElement td(CharSequence... textContent) {
    return blockContainer("td", textContent);
  }

  public static BlockContainerElement td() {
    return blockContainer("td");
  }

  public static InlineContainerElement template(Frag_I<?>... fragments) {
    return inlineContainer("template", fragments);
  }

  public static InlineContainerElement template(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("template", fragments);
  }

  public static InlineContainerElement template(Frag_I<?> first,
      Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("template", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("template", all);
  }

  public static InlineContainerElement template(CharSequence... textContent) {
    return inlineContainer("template", textContent);
  }

  public static InlineContainerElement template() {
    return inlineContainer("template");
  }

  public static InlineEscapableRawTextElement textarea(Attr_I<?>... attrs) {
    return new InlineEscapableRawTextElement("textarea").addAttributes(attrs);
  }

  public static InlineEscapableRawTextElement textarea(CharSequence... textContent) {
    return new InlineEscapableRawTextElement("textarea").addContent(textContent);
  }

  public static InlineEscapableRawTextElement textarea() {
    return new InlineEscapableRawTextElement("textarea");
  }

  public static BlockContainerElement tfoot(Frag_I<?>... fragments) {
    return blockContainer("tfoot", fragments);
  }

  public static BlockContainerElement tfoot(Iterable<Frag_I<?>> fragments) {
    return blockContainer("tfoot", fragments);
  }

  public static BlockContainerElement tfoot(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("tfoot", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("tfoot", all);
  }

  public static BlockContainerElement tfoot(CharSequence... textContent) {
    return blockContainer("tfoot", textContent);
  }

  public static BlockContainerElement tfoot() {
    return blockContainer("tfoot");
  }

  public static BlockContainerElement th(Frag_I<?>... fragments) {
    return blockContainer("th", fragments);
  }

  public static BlockContainerElement th(Iterable<Frag_I<?>> fragments) {
    return blockContainer("th", fragments);
  }

  public static BlockContainerElement th(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("th", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("th", all);
  }

  public static BlockContainerElement th(CharSequence... textContent) {
    return blockContainer("th", textContent);
  }

  public static BlockContainerElement th() {
    return blockContainer("th");
  }

  public static BlockContainerElement thead(Frag_I<?>... fragments) {
    return blockContainer("thead", fragments);
  }

  public static BlockContainerElement thead(Iterable<Frag_I<?>> fragments) {
    return blockContainer("thead", fragments);
  }

  public static BlockContainerElement thead(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("thead", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("thead", all);
  }

  public static BlockContainerElement thead(CharSequence... textContent) {
    return blockContainer("thead", textContent);
  }

  public static BlockContainerElement thead() {
    return blockContainer("thead");
  }

  public static InlineContainerElement time(Frag_I<?>... fragments) {
    return inlineContainer("time", fragments);
  }

  public static InlineContainerElement time(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("time", fragments);
  }

  public static InlineContainerElement time(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("time", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("time", all);
  }

  public static InlineContainerElement time(CharSequence... textContent) {
    return inlineContainer("time", textContent);
  }

  public static InlineContainerElement time() {
    return inlineContainer("time");
  }

  public static BlockEscapableRawTextElement title(Attr_I<?>... attrs) {
    return new BlockEscapableRawTextElement("title").addAttributes(attrs);
  }

  public static BlockEscapableRawTextElement title(CharSequence... textContent) {
    return new BlockEscapableRawTextElement("title").addContent(textContent);
  }

  public static BlockEscapableRawTextElement title() {
    return new BlockEscapableRawTextElement("title");
  }

  public static BlockContainerElement tr(Frag_I<?>... fragments) {
    return blockContainer("tr", fragments);
  }

  public static BlockContainerElement tr(Iterable<Frag_I<?>> fragments) {
    return blockContainer("tr", fragments);
  }

  public static BlockContainerElement tr(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("tr", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("tr", all);
  }

  public static BlockContainerElement tr(CharSequence... textContent) {
    return blockContainer("tr", textContent);
  }

  public static BlockContainerElement tr() {
    return blockContainer("tr");
  }

  public static BlockVoidElement track(Attr_I<?>... attributes) {
    return blockVoidElement("track", attributes);
  }

  public static BlockVoidElement track() {
    return blockVoidElement("track");
  }

  public static InlineContainerElement u(Frag_I<?>... fragments) {
    return inlineContainer("u", fragments);
  }

  public static InlineContainerElement u(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("u", fragments);
  }

  public static InlineContainerElement u(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("u", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("u", all);
  }

  public static InlineContainerElement u(CharSequence... textContent) {
    return inlineContainer("u", textContent);
  }

  public static InlineContainerElement u() {
    return inlineContainer("u");
  }

  public static BlockContainerElement ul(Frag_I<?>... fragments) {
    return blockContainer("ul", fragments);
  }

  public static BlockContainerElement ul(Iterable<Frag_I<?>> fragments) {
    return blockContainer("ul", fragments);
  }

  public static BlockContainerElement ul(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return blockContainer("ul", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return blockContainer("ul", all);
  }

  public static BlockContainerElement ul(CharSequence... textContent) {
    return blockContainer("ul", textContent);
  }

  public static BlockContainerElement ul() {
    return blockContainer("ul");
  }

  public static InlineContainerElement var(Frag_I<?>... fragments) {
    return inlineContainer("var", fragments);
  }

  public static InlineContainerElement var(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("var", fragments);
  }

  public static InlineContainerElement var(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("var", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("var", all);
  }

  public static InlineContainerElement var() {
    return inlineContainer("var");
  }

  public static InlineContainerElement video(Frag_I<?>... fragments) {
    return inlineContainer("video", fragments);
  }

  public static InlineContainerElement video(Iterable<Frag_I<?>> fragments) {
    return inlineContainer("video", fragments);
  }

  public static InlineContainerElement video(Frag_I<?> first, Iterable<? extends Frag_I<?>> rest) {
    if (rest == null) {
      return inlineContainer("video", new Frag_I<?>[] {first, null});
    }
    var all = new ArrayList<Frag_I<?>>();
    all.add(first);
    rest.forEach(all::add);
    return inlineContainer("video", all);
  }

  public static InlineContainerElement video(CharSequence... textContent) {
    return inlineContainer("video", textContent);
  }

  public static InlineContainerElement video() {
    return inlineContainer("video");
  }

  public static InlineVoidElement wbr(Attr_I<?>... attributes) {
    return inlineVoidElement("wbr", attributes);
  }

  public static InlineVoidElement wbr() {
    return inlineVoidElement("wbr");
  }
}
