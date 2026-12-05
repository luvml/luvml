package luvml;

import static luvml.AttributeCategory.*;
import static luvml.AttributeScope.*;
import static luvml.AttributeType.*;

import java.lang.CharSequence;
import java.lang.Deprecated;
import java.lang.Runnable;
import java.lang.String;
import java.util.function.Consumer;
import luvx.Frag_I;

public final class A {
  private A() {
    // Utility class;
  }

  static HtmlAttribute stringAttribute(String name, String value) {
    return new HtmlAttribute(name, value);
  }

  static ScopedHtmlAttribute scopedStringAttribute(String name, String value,
      AttributeScope scope) {
    return new ScopedHtmlAttribute(name, value, scope);
  }

  static BooleanAttribute booleanAttribute(String name, boolean present) {
    return new BooleanAttribute(name, present);
  }

  static EnumAttribute enumAttribute(String name, String value) {
    return new EnumAttribute(name, value);
  }

  static ScopedEnumAttribute scopedEnumAttribute(String name, String value, AttributeScope scope) {
    return new ScopedEnumAttribute(name, value, scope);
  }

  public static HtmlAttribute accesskey(String value) {
    return stringAttribute("accesskey", value);
  }

  public static HtmlAttribute classAttr(String value) {
    return stringAttribute("class", value);
  }

  public static HtmlAttribute class_(String value) {
    return stringAttribute("class", value);
  }

  public static EnumAttribute contenteditableFalse() {
    return enumAttribute("contenteditable", "false");
  }

  public static EnumAttribute contenteditablePlaintextOnly() {
    return enumAttribute("contenteditable", "plaintext-only");
  }

  public static EnumAttribute contenteditableTrue() {
    return enumAttribute("contenteditable", "true");
  }

  public static EnumAttribute contenteditable() {
    return enumAttribute("contenteditable", "false");
  }

  public static EnumAttribute contenteditable(String value) {
    return enumAttribute("contenteditable", value);
  }

  public static EnumAttribute contenteditable(boolean value) {
    return enumAttribute("contenteditable", String.valueOf(value));
  }

  public static EnumAttribute dirAuto() {
    return enumAttribute("dir", "auto");
  }

  public static EnumAttribute dirLtr() {
    return enumAttribute("dir", "ltr");
  }

  public static EnumAttribute dirRtl() {
    return enumAttribute("dir", "rtl");
  }

  public static EnumAttribute dir() {
    return enumAttribute("dir", "ltr");
  }

  public static EnumAttribute dir(String value) {
    return enumAttribute("dir", value);
  }

  public static EnumAttribute draggableFalse() {
    return enumAttribute("draggable", "false");
  }

  public static EnumAttribute draggableTrue() {
    return enumAttribute("draggable", "true");
  }

  public static EnumAttribute draggable() {
    return enumAttribute("draggable", "true");
  }

  public static EnumAttribute draggable(String value) {
    return enumAttribute("draggable", value);
  }

  public static EnumAttribute draggable(boolean value) {
    return enumAttribute("draggable", String.valueOf(value));
  }

  public static BooleanAttribute hidden() {
    return booleanAttribute("hidden", true);
  }

  public static BooleanAttribute hidden(boolean value) {
    return booleanAttribute("hidden", value);
  }

  public static HtmlAttribute id(String value) {
    return stringAttribute("id", value);
  }

  public static HtmlAttribute lang(String value) {
    return stringAttribute("lang", value);
  }

  public static EnumAttribute spellcheckFalse() {
    return enumAttribute("spellcheck", "false");
  }

  public static EnumAttribute spellcheckTrue() {
    return enumAttribute("spellcheck", "true");
  }

  public static EnumAttribute spellcheck() {
    return enumAttribute("spellcheck", "true");
  }

  public static EnumAttribute spellcheck(String value) {
    return enumAttribute("spellcheck", value);
  }

  public static EnumAttribute spellcheck(boolean value) {
    return enumAttribute("spellcheck", String.valueOf(value));
  }

  public static HtmlAttribute styleAttr(String value) {
    return stringAttribute("style", value);
  }

  public static HtmlAttribute tabindex(String value) {
    return stringAttribute("tabindex", value);
  }

  public static HtmlAttribute titleAttr(String value) {
    return stringAttribute("title", value);
  }

  public static EnumAttribute translateNo() {
    return enumAttribute("translate", "no");
  }

  public static EnumAttribute translateYes() {
    return enumAttribute("translate", "yes");
  }

  public static EnumAttribute translate() {
    return enumAttribute("translate", "no");
  }

  public static EnumAttribute translate(String value) {
    return enumAttribute("translate", value);
  }

  /**
   * Runs {@code handler} on each click event (in the browser, through luvtea).
   */
  public static Listener onclick(Runnable handler) {
    return Listener.of("click", handler);
  }

  /**
   * Runs {@code handler} on each click event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onclick(Consumer<DomEvent> handler) {
    return Listener.of("click", handler);
  }

  /**
   * Runs {@code handler} on each load event (in the browser, through luvtea).
   */
  public static Listener onload(Runnable handler) {
    return Listener.of("load", handler);
  }

  /**
   * Runs {@code handler} on each load event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onload(Consumer<DomEvent> handler) {
    return Listener.of("load", handler);
  }

  /**
   * Runs {@code handler} on each change event (in the browser, through luvtea).
   */
  public static Listener onchange(Runnable handler) {
    return Listener.of("change", handler);
  }

  /**
   * Runs {@code handler} on each change event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onchange(Consumer<DomEvent> handler) {
    return Listener.of("change", handler);
  }

  /**
   * Runs {@code handler} on each submit event (in the browser, through luvtea).
   */
  public static Listener onsubmit(Runnable handler) {
    return Listener.of("submit", handler);
  }

  /**
   * Runs {@code handler} on each submit event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onsubmit(Consumer<DomEvent> handler) {
    return Listener.of("submit", handler);
  }

  /**
   * Runs {@code handler} on each focus event (in the browser, through luvtea).
   */
  public static Listener onfocus(Runnable handler) {
    return Listener.of("focus", handler);
  }

  /**
   * Runs {@code handler} on each focus event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onfocus(Consumer<DomEvent> handler) {
    return Listener.of("focus", handler);
  }

  /**
   * Runs {@code handler} on each blur event (in the browser, through luvtea).
   */
  public static Listener onblur(Runnable handler) {
    return Listener.of("blur", handler);
  }

  /**
   * Runs {@code handler} on each blur event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onblur(Consumer<DomEvent> handler) {
    return Listener.of("blur", handler);
  }

  /**
   * Runs {@code handler} on each input event (in the browser, through luvtea).
   */
  public static Listener oninput(Runnable handler) {
    return Listener.of("input", handler);
  }

  /**
   * Runs {@code handler} on each input event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener oninput(Consumer<DomEvent> handler) {
    return Listener.of("input", handler);
  }

  /**
   * Runs {@code handler} on each beforeinput event (in the browser, through luvtea).
   */
  public static Listener onbeforeinput(Runnable handler) {
    return Listener.of("beforeinput", handler);
  }

  /**
   * Runs {@code handler} on each beforeinput event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onbeforeinput(Consumer<DomEvent> handler) {
    return Listener.of("beforeinput", handler);
  }

  /**
   * Runs {@code handler} on each invalid event (in the browser, through luvtea).
   */
  public static Listener oninvalid(Runnable handler) {
    return Listener.of("invalid", handler);
  }

  /**
   * Runs {@code handler} on each invalid event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener oninvalid(Consumer<DomEvent> handler) {
    return Listener.of("invalid", handler);
  }

  /**
   * Runs {@code handler} on each reset event (in the browser, through luvtea).
   */
  public static Listener onreset(Runnable handler) {
    return Listener.of("reset", handler);
  }

  /**
   * Runs {@code handler} on each reset event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onreset(Consumer<DomEvent> handler) {
    return Listener.of("reset", handler);
  }

  /**
   * Runs {@code handler} on each select event (in the browser, through luvtea).
   */
  public static Listener onselect(Runnable handler) {
    return Listener.of("select", handler);
  }

  /**
   * Runs {@code handler} on each select event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onselect(Consumer<DomEvent> handler) {
    return Listener.of("select", handler);
  }

  /**
   * Runs {@code handler} on each dblclick event (in the browser, through luvtea).
   */
  public static Listener ondblclick(Runnable handler) {
    return Listener.of("dblclick", handler);
  }

  /**
   * Runs {@code handler} on each dblclick event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener ondblclick(Consumer<DomEvent> handler) {
    return Listener.of("dblclick", handler);
  }

  /**
   * Runs {@code handler} on each mousedown event (in the browser, through luvtea).
   */
  public static Listener onmousedown(Runnable handler) {
    return Listener.of("mousedown", handler);
  }

  /**
   * Runs {@code handler} on each mousedown event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onmousedown(Consumer<DomEvent> handler) {
    return Listener.of("mousedown", handler);
  }

  /**
   * Runs {@code handler} on each mouseup event (in the browser, through luvtea).
   */
  public static Listener onmouseup(Runnable handler) {
    return Listener.of("mouseup", handler);
  }

  /**
   * Runs {@code handler} on each mouseup event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onmouseup(Consumer<DomEvent> handler) {
    return Listener.of("mouseup", handler);
  }

  /**
   * Runs {@code handler} on each mousemove event (in the browser, through luvtea).
   */
  public static Listener onmousemove(Runnable handler) {
    return Listener.of("mousemove", handler);
  }

  /**
   * Runs {@code handler} on each mousemove event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onmousemove(Consumer<DomEvent> handler) {
    return Listener.of("mousemove", handler);
  }

  /**
   * Runs {@code handler} on each mouseover event (in the browser, through luvtea).
   */
  public static Listener onmouseover(Runnable handler) {
    return Listener.of("mouseover", handler);
  }

  /**
   * Runs {@code handler} on each mouseover event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onmouseover(Consumer<DomEvent> handler) {
    return Listener.of("mouseover", handler);
  }

  /**
   * Runs {@code handler} on each mouseout event (in the browser, through luvtea).
   */
  public static Listener onmouseout(Runnable handler) {
    return Listener.of("mouseout", handler);
  }

  /**
   * Runs {@code handler} on each mouseout event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onmouseout(Consumer<DomEvent> handler) {
    return Listener.of("mouseout", handler);
  }

  /**
   * Runs {@code handler} on each mouseenter event (in the browser, through luvtea).
   */
  public static Listener onmouseenter(Runnable handler) {
    return Listener.of("mouseenter", handler);
  }

  /**
   * Runs {@code handler} on each mouseenter event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onmouseenter(Consumer<DomEvent> handler) {
    return Listener.of("mouseenter", handler);
  }

  /**
   * Runs {@code handler} on each mouseleave event (in the browser, through luvtea).
   */
  public static Listener onmouseleave(Runnable handler) {
    return Listener.of("mouseleave", handler);
  }

  /**
   * Runs {@code handler} on each mouseleave event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onmouseleave(Consumer<DomEvent> handler) {
    return Listener.of("mouseleave", handler);
  }

  /**
   * Runs {@code handler} on each contextmenu event (in the browser, through luvtea).
   */
  public static Listener oncontextmenu(Runnable handler) {
    return Listener.of("contextmenu", handler);
  }

  /**
   * Runs {@code handler} on each contextmenu event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener oncontextmenu(Consumer<DomEvent> handler) {
    return Listener.of("contextmenu", handler);
  }

  /**
   * Runs {@code handler} on each wheel event (in the browser, through luvtea).
   */
  public static Listener onwheel(Runnable handler) {
    return Listener.of("wheel", handler);
  }

  /**
   * Runs {@code handler} on each wheel event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onwheel(Consumer<DomEvent> handler) {
    return Listener.of("wheel", handler);
  }

  /**
   * Runs {@code handler} on each pointerdown event (in the browser, through luvtea).
   */
  public static Listener onpointerdown(Runnable handler) {
    return Listener.of("pointerdown", handler);
  }

  /**
   * Runs {@code handler} on each pointerdown event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onpointerdown(Consumer<DomEvent> handler) {
    return Listener.of("pointerdown", handler);
  }

  /**
   * Runs {@code handler} on each pointerup event (in the browser, through luvtea).
   */
  public static Listener onpointerup(Runnable handler) {
    return Listener.of("pointerup", handler);
  }

  /**
   * Runs {@code handler} on each pointerup event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onpointerup(Consumer<DomEvent> handler) {
    return Listener.of("pointerup", handler);
  }

  /**
   * Runs {@code handler} on each pointermove event (in the browser, through luvtea).
   */
  public static Listener onpointermove(Runnable handler) {
    return Listener.of("pointermove", handler);
  }

  /**
   * Runs {@code handler} on each pointermove event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onpointermove(Consumer<DomEvent> handler) {
    return Listener.of("pointermove", handler);
  }

  /**
   * Runs {@code handler} on each pointerenter event (in the browser, through luvtea).
   */
  public static Listener onpointerenter(Runnable handler) {
    return Listener.of("pointerenter", handler);
  }

  /**
   * Runs {@code handler} on each pointerenter event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onpointerenter(Consumer<DomEvent> handler) {
    return Listener.of("pointerenter", handler);
  }

  /**
   * Runs {@code handler} on each pointerleave event (in the browser, through luvtea).
   */
  public static Listener onpointerleave(Runnable handler) {
    return Listener.of("pointerleave", handler);
  }

  /**
   * Runs {@code handler} on each pointerleave event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onpointerleave(Consumer<DomEvent> handler) {
    return Listener.of("pointerleave", handler);
  }

  /**
   * Runs {@code handler} on each pointercancel event (in the browser, through luvtea).
   */
  public static Listener onpointercancel(Runnable handler) {
    return Listener.of("pointercancel", handler);
  }

  /**
   * Runs {@code handler} on each pointercancel event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onpointercancel(Consumer<DomEvent> handler) {
    return Listener.of("pointercancel", handler);
  }

  /**
   * Runs {@code handler} on each touchstart event (in the browser, through luvtea).
   */
  public static Listener ontouchstart(Runnable handler) {
    return Listener.of("touchstart", handler);
  }

  /**
   * Runs {@code handler} on each touchstart event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener ontouchstart(Consumer<DomEvent> handler) {
    return Listener.of("touchstart", handler);
  }

  /**
   * Runs {@code handler} on each touchend event (in the browser, through luvtea).
   */
  public static Listener ontouchend(Runnable handler) {
    return Listener.of("touchend", handler);
  }

  /**
   * Runs {@code handler} on each touchend event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener ontouchend(Consumer<DomEvent> handler) {
    return Listener.of("touchend", handler);
  }

  /**
   * Runs {@code handler} on each touchmove event (in the browser, through luvtea).
   */
  public static Listener ontouchmove(Runnable handler) {
    return Listener.of("touchmove", handler);
  }

  /**
   * Runs {@code handler} on each touchmove event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener ontouchmove(Consumer<DomEvent> handler) {
    return Listener.of("touchmove", handler);
  }

  /**
   * Runs {@code handler} on each touchcancel event (in the browser, through luvtea).
   */
  public static Listener ontouchcancel(Runnable handler) {
    return Listener.of("touchcancel", handler);
  }

  /**
   * Runs {@code handler} on each touchcancel event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener ontouchcancel(Consumer<DomEvent> handler) {
    return Listener.of("touchcancel", handler);
  }

  /**
   * Runs {@code handler} on each keydown event (in the browser, through luvtea).
   */
  public static Listener onkeydown(Runnable handler) {
    return Listener.of("keydown", handler);
  }

  /**
   * Runs {@code handler} on each keydown event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onkeydown(Consumer<DomEvent> handler) {
    return Listener.of("keydown", handler);
  }

  /**
   * Runs {@code handler} on each keyup event (in the browser, through luvtea).
   */
  public static Listener onkeyup(Runnable handler) {
    return Listener.of("keyup", handler);
  }

  /**
   * Runs {@code handler} on each keyup event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onkeyup(Consumer<DomEvent> handler) {
    return Listener.of("keyup", handler);
  }

  /**
   * Runs {@code handler} on each focusin event (in the browser, through luvtea).
   */
  public static Listener onfocusin(Runnable handler) {
    return Listener.of("focusin", handler);
  }

  /**
   * Runs {@code handler} on each focusin event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onfocusin(Consumer<DomEvent> handler) {
    return Listener.of("focusin", handler);
  }

  /**
   * Runs {@code handler} on each focusout event (in the browser, through luvtea).
   */
  public static Listener onfocusout(Runnable handler) {
    return Listener.of("focusout", handler);
  }

  /**
   * Runs {@code handler} on each focusout event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onfocusout(Consumer<DomEvent> handler) {
    return Listener.of("focusout", handler);
  }

  /**
   * Runs {@code handler} on each compositionstart event (in the browser, through luvtea).
   */
  public static Listener oncompositionstart(Runnable handler) {
    return Listener.of("compositionstart", handler);
  }

  /**
   * Runs {@code handler} on each compositionstart event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener oncompositionstart(Consumer<DomEvent> handler) {
    return Listener.of("compositionstart", handler);
  }

  /**
   * Runs {@code handler} on each compositionend event (in the browser, through luvtea).
   */
  public static Listener oncompositionend(Runnable handler) {
    return Listener.of("compositionend", handler);
  }

  /**
   * Runs {@code handler} on each compositionend event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener oncompositionend(Consumer<DomEvent> handler) {
    return Listener.of("compositionend", handler);
  }

  /**
   * Runs {@code handler} on each copy event (in the browser, through luvtea).
   */
  public static Listener oncopy(Runnable handler) {
    return Listener.of("copy", handler);
  }

  /**
   * Runs {@code handler} on each copy event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener oncopy(Consumer<DomEvent> handler) {
    return Listener.of("copy", handler);
  }

  /**
   * Runs {@code handler} on each cut event (in the browser, through luvtea).
   */
  public static Listener oncut(Runnable handler) {
    return Listener.of("cut", handler);
  }

  /**
   * Runs {@code handler} on each cut event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener oncut(Consumer<DomEvent> handler) {
    return Listener.of("cut", handler);
  }

  /**
   * Runs {@code handler} on each paste event (in the browser, through luvtea).
   */
  public static Listener onpaste(Runnable handler) {
    return Listener.of("paste", handler);
  }

  /**
   * Runs {@code handler} on each paste event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onpaste(Consumer<DomEvent> handler) {
    return Listener.of("paste", handler);
  }

  /**
   * Runs {@code handler} on each drag event (in the browser, through luvtea).
   */
  public static Listener ondrag(Runnable handler) {
    return Listener.of("drag", handler);
  }

  /**
   * Runs {@code handler} on each drag event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener ondrag(Consumer<DomEvent> handler) {
    return Listener.of("drag", handler);
  }

  /**
   * Runs {@code handler} on each dragstart event (in the browser, through luvtea).
   */
  public static Listener ondragstart(Runnable handler) {
    return Listener.of("dragstart", handler);
  }

  /**
   * Runs {@code handler} on each dragstart event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener ondragstart(Consumer<DomEvent> handler) {
    return Listener.of("dragstart", handler);
  }

  /**
   * Runs {@code handler} on each dragend event (in the browser, through luvtea).
   */
  public static Listener ondragend(Runnable handler) {
    return Listener.of("dragend", handler);
  }

  /**
   * Runs {@code handler} on each dragend event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener ondragend(Consumer<DomEvent> handler) {
    return Listener.of("dragend", handler);
  }

  /**
   * Runs {@code handler} on each dragenter event (in the browser, through luvtea).
   */
  public static Listener ondragenter(Runnable handler) {
    return Listener.of("dragenter", handler);
  }

  /**
   * Runs {@code handler} on each dragenter event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener ondragenter(Consumer<DomEvent> handler) {
    return Listener.of("dragenter", handler);
  }

  /**
   * Runs {@code handler} on each dragleave event (in the browser, through luvtea).
   */
  public static Listener ondragleave(Runnable handler) {
    return Listener.of("dragleave", handler);
  }

  /**
   * Runs {@code handler} on each dragleave event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener ondragleave(Consumer<DomEvent> handler) {
    return Listener.of("dragleave", handler);
  }

  /**
   * Runs {@code handler} on each dragover event (in the browser, through luvtea).
   */
  public static Listener ondragover(Runnable handler) {
    return Listener.of("dragover", handler);
  }

  /**
   * Runs {@code handler} on each dragover event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener ondragover(Consumer<DomEvent> handler) {
    return Listener.of("dragover", handler);
  }

  /**
   * Runs {@code handler} on each drop event (in the browser, through luvtea).
   */
  public static Listener ondrop(Runnable handler) {
    return Listener.of("drop", handler);
  }

  /**
   * Runs {@code handler} on each drop event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener ondrop(Consumer<DomEvent> handler) {
    return Listener.of("drop", handler);
  }

  /**
   * Runs {@code handler} on each play event (in the browser, through luvtea).
   */
  public static Listener onplay(Runnable handler) {
    return Listener.of("play", handler);
  }

  /**
   * Runs {@code handler} on each play event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onplay(Consumer<DomEvent> handler) {
    return Listener.of("play", handler);
  }

  /**
   * Runs {@code handler} on each pause event (in the browser, through luvtea).
   */
  public static Listener onpause(Runnable handler) {
    return Listener.of("pause", handler);
  }

  /**
   * Runs {@code handler} on each pause event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onpause(Consumer<DomEvent> handler) {
    return Listener.of("pause", handler);
  }

  /**
   * Runs {@code handler} on each ended event (in the browser, through luvtea).
   */
  public static Listener onended(Runnable handler) {
    return Listener.of("ended", handler);
  }

  /**
   * Runs {@code handler} on each ended event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onended(Consumer<DomEvent> handler) {
    return Listener.of("ended", handler);
  }

  /**
   * Runs {@code handler} on each timeupdate event (in the browser, through luvtea).
   */
  public static Listener ontimeupdate(Runnable handler) {
    return Listener.of("timeupdate", handler);
  }

  /**
   * Runs {@code handler} on each timeupdate event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener ontimeupdate(Consumer<DomEvent> handler) {
    return Listener.of("timeupdate", handler);
  }

  /**
   * Runs {@code handler} on each volumechange event (in the browser, through luvtea).
   */
  public static Listener onvolumechange(Runnable handler) {
    return Listener.of("volumechange", handler);
  }

  /**
   * Runs {@code handler} on each volumechange event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onvolumechange(Consumer<DomEvent> handler) {
    return Listener.of("volumechange", handler);
  }

  /**
   * Runs {@code handler} on each loadedmetadata event (in the browser, through luvtea).
   */
  public static Listener onloadedmetadata(Runnable handler) {
    return Listener.of("loadedmetadata", handler);
  }

  /**
   * Runs {@code handler} on each loadedmetadata event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onloadedmetadata(Consumer<DomEvent> handler) {
    return Listener.of("loadedmetadata", handler);
  }

  /**
   * Runs {@code handler} on each canplay event (in the browser, through luvtea).
   */
  public static Listener oncanplay(Runnable handler) {
    return Listener.of("canplay", handler);
  }

  /**
   * Runs {@code handler} on each canplay event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener oncanplay(Consumer<DomEvent> handler) {
    return Listener.of("canplay", handler);
  }

  /**
   * Runs {@code handler} on each seeked event (in the browser, through luvtea).
   */
  public static Listener onseeked(Runnable handler) {
    return Listener.of("seeked", handler);
  }

  /**
   * Runs {@code handler} on each seeked event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onseeked(Consumer<DomEvent> handler) {
    return Listener.of("seeked", handler);
  }

  /**
   * Runs {@code handler} on each ratechange event (in the browser, through luvtea).
   */
  public static Listener onratechange(Runnable handler) {
    return Listener.of("ratechange", handler);
  }

  /**
   * Runs {@code handler} on each ratechange event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onratechange(Consumer<DomEvent> handler) {
    return Listener.of("ratechange", handler);
  }

  /**
   * Runs {@code handler} on each error event (in the browser, through luvtea).
   */
  public static Listener onerror(Runnable handler) {
    return Listener.of("error", handler);
  }

  /**
   * Runs {@code handler} on each error event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onerror(Consumer<DomEvent> handler) {
    return Listener.of("error", handler);
  }

  /**
   * Runs {@code handler} on each abort event (in the browser, through luvtea).
   */
  public static Listener onabort(Runnable handler) {
    return Listener.of("abort", handler);
  }

  /**
   * Runs {@code handler} on each abort event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onabort(Consumer<DomEvent> handler) {
    return Listener.of("abort", handler);
  }

  /**
   * Runs {@code handler} on each scroll event (in the browser, through luvtea).
   */
  public static Listener onscroll(Runnable handler) {
    return Listener.of("scroll", handler);
  }

  /**
   * Runs {@code handler} on each scroll event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onscroll(Consumer<DomEvent> handler) {
    return Listener.of("scroll", handler);
  }

  /**
   * Runs {@code handler} on each toggle event (in the browser, through luvtea).
   */
  public static Listener ontoggle(Runnable handler) {
    return Listener.of("toggle", handler);
  }

  /**
   * Runs {@code handler} on each toggle event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener ontoggle(Consumer<DomEvent> handler) {
    return Listener.of("toggle", handler);
  }

  /**
   * Runs {@code handler} on each animationend event (in the browser, through luvtea).
   */
  public static Listener onanimationend(Runnable handler) {
    return Listener.of("animationend", handler);
  }

  /**
   * Runs {@code handler} on each animationend event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener onanimationend(Consumer<DomEvent> handler) {
    return Listener.of("animationend", handler);
  }

  /**
   * Runs {@code handler} on each transitionend event (in the browser, through luvtea).
   */
  public static Listener ontransitionend(Runnable handler) {
    return Listener.of("transitionend", handler);
  }

  /**
   * Runs {@code handler} on each transitionend event, with the event: {@code e.value()}, {@code e.key()} ...
   */
  public static Listener ontransitionend(Consumer<DomEvent> handler) {
    return Listener.of("transitionend", handler);
  }

  public static HtmlAttribute ariaLabel(String value) {
    return stringAttribute("aria-label", value);
  }

  public static HtmlAttribute ariaLabelledby(String value) {
    return stringAttribute("aria-labelledby", value);
  }

  public static HtmlAttribute ariaDescribedby(String value) {
    return stringAttribute("aria-describedby", value);
  }

  public static EnumAttribute ariaHiddenFalse() {
    return enumAttribute("aria-hidden", "false");
  }

  public static EnumAttribute ariaHiddenTrue() {
    return enumAttribute("aria-hidden", "true");
  }

  public static EnumAttribute ariaHidden() {
    return enumAttribute("aria-hidden", "true");
  }

  public static EnumAttribute ariaHidden(String value) {
    return enumAttribute("aria-hidden", value);
  }

  public static EnumAttribute ariaHidden(boolean value) {
    return enumAttribute("aria-hidden", String.valueOf(value));
  }

  public static EnumAttribute ariaExpandedFalse() {
    return enumAttribute("aria-expanded", "false");
  }

  public static EnumAttribute ariaExpandedTrue() {
    return enumAttribute("aria-expanded", "true");
  }

  public static EnumAttribute ariaExpandedUndefined() {
    return enumAttribute("aria-expanded", "undefined");
  }

  public static EnumAttribute ariaExpanded() {
    return enumAttribute("aria-expanded", "false");
  }

  public static EnumAttribute ariaExpanded(String value) {
    return enumAttribute("aria-expanded", value);
  }

  public static EnumAttribute ariaExpanded(boolean value) {
    return enumAttribute("aria-expanded", String.valueOf(value));
  }

  public static HtmlAttribute accept(String value) {
    return stringAttribute("accept", value);
  }

  public static HtmlAttribute acceptCharset(String value) {
    return stringAttribute("accept-charset", value);
  }

  public static HtmlAttribute action(String value) {
    return stringAttribute("action", value);
  }

  public static EnumAttribute autocompleteCurrentPassword() {
    return enumAttribute("autocomplete", "current-password");
  }

  public static EnumAttribute autocompleteEmail() {
    return enumAttribute("autocomplete", "email");
  }

  public static EnumAttribute autocompleteName() {
    return enumAttribute("autocomplete", "name");
  }

  public static EnumAttribute autocompleteNewPassword() {
    return enumAttribute("autocomplete", "new-password");
  }

  public static EnumAttribute autocompleteOff() {
    return enumAttribute("autocomplete", "off");
  }

  public static EnumAttribute autocompleteOn() {
    return enumAttribute("autocomplete", "on");
  }

  public static EnumAttribute autocompleteUsername() {
    return enumAttribute("autocomplete", "username");
  }

  public static EnumAttribute autocomplete() {
    return enumAttribute("autocomplete", "off");
  }

  public static EnumAttribute autocomplete(String value) {
    return enumAttribute("autocomplete", value);
  }

  public static BooleanAttribute autofocus() {
    return booleanAttribute("autofocus", true);
  }

  public static BooleanAttribute autofocus(boolean value) {
    return booleanAttribute("autofocus", value);
  }

  public static BooleanAttribute checked() {
    return booleanAttribute("checked", true);
  }

  public static BooleanAttribute checked(boolean value) {
    return booleanAttribute("checked", value);
  }

  public static BooleanAttribute checked_() {
    return booleanAttribute("checked", true);
  }

  public static BooleanAttribute checked_(boolean value) {
    return booleanAttribute("checked", value);
  }

  public static BooleanAttribute disabled() {
    return booleanAttribute("disabled", true);
  }

  public static BooleanAttribute disabled(boolean value) {
    return booleanAttribute("disabled", value);
  }

  public static BooleanAttribute disabled_() {
    return booleanAttribute("disabled", true);
  }

  public static BooleanAttribute disabled_(boolean value) {
    return booleanAttribute("disabled", value);
  }

  public static EnumAttribute enctypeApplicationXWwwFormUrlencoded() {
    return enumAttribute("enctype", "application/x-www-form-urlencoded");
  }

  public static EnumAttribute enctypeMultipartFormData() {
    return enumAttribute("enctype", "multipart/form-data");
  }

  public static EnumAttribute enctypeTextPlain() {
    return enumAttribute("enctype", "text/plain");
  }

  public static EnumAttribute enctype() {
    return enumAttribute("enctype", "multipart/form-data");
  }

  public static EnumAttribute enctype(String value) {
    return enumAttribute("enctype", value);
  }

  public static HtmlAttribute forAttr(String value) {
    return stringAttribute("for", value);
  }

  public static HtmlAttribute for_(String value) {
    return stringAttribute("for", value);
  }

  public static HtmlAttribute formAttr(String value) {
    return stringAttribute("form", value);
  }

  public static HtmlAttribute formaction(String value) {
    return stringAttribute("formaction", value);
  }

  public static EnumAttribute formenctypeApplicationXWwwFormUrlencoded() {
    return enumAttribute("formenctype", "application/x-www-form-urlencoded");
  }

  public static EnumAttribute formenctypeMultipartFormData() {
    return enumAttribute("formenctype", "multipart/form-data");
  }

  public static EnumAttribute formenctypeTextPlain() {
    return enumAttribute("formenctype", "text/plain");
  }

  public static EnumAttribute formenctype() {
    return enumAttribute("formenctype", "multipart/form-data");
  }

  public static EnumAttribute formenctype(String value) {
    return enumAttribute("formenctype", value);
  }

  public static EnumAttribute formmethodGet() {
    return enumAttribute("formmethod", "get");
  }

  public static EnumAttribute formmethodPost() {
    return enumAttribute("formmethod", "post");
  }

  public static EnumAttribute formmethod() {
    return enumAttribute("formmethod", "post");
  }

  public static EnumAttribute formmethod(String value) {
    return enumAttribute("formmethod", value);
  }

  public static BooleanAttribute formnovalidate() {
    return booleanAttribute("formnovalidate", true);
  }

  public static BooleanAttribute formnovalidate(boolean value) {
    return booleanAttribute("formnovalidate", value);
  }

  public static HtmlAttribute formtarget(String value) {
    return stringAttribute("formtarget", value);
  }

  public static HtmlAttribute max(String value) {
    return stringAttribute("max", value);
  }

  public static HtmlAttribute maxlength(String value) {
    return stringAttribute("maxlength", value);
  }

  public static EnumAttribute methodGet() {
    return enumAttribute("method", "get");
  }

  public static EnumAttribute methodPost() {
    return enumAttribute("method", "post");
  }

  public static EnumAttribute method() {
    return enumAttribute("method", "get");
  }

  public static EnumAttribute method(String value) {
    return enumAttribute("method", value);
  }

  public static HtmlAttribute min(String value) {
    return stringAttribute("min", value);
  }

  public static HtmlAttribute minlength(String value) {
    return stringAttribute("minlength", value);
  }

  public static BooleanAttribute multiple() {
    return booleanAttribute("multiple", true);
  }

  public static BooleanAttribute multiple(boolean value) {
    return booleanAttribute("multiple", value);
  }

  public static HtmlAttribute name(String value) {
    return stringAttribute("name", value);
  }

  public static HtmlAttribute name_(String value) {
    return stringAttribute("name", value);
  }

  public static BooleanAttribute novalidate() {
    return booleanAttribute("novalidate", true);
  }

  public static BooleanAttribute novalidate(boolean value) {
    return booleanAttribute("novalidate", value);
  }

  public static HtmlAttribute pattern(String value) {
    return stringAttribute("pattern", value);
  }

  public static HtmlAttribute placeholder(String value) {
    return stringAttribute("placeholder", value);
  }

  public static HtmlAttribute placeholder_(String value) {
    return stringAttribute("placeholder", value);
  }

  public static BooleanAttribute readonly() {
    return booleanAttribute("readonly", true);
  }

  public static BooleanAttribute readonly(boolean value) {
    return booleanAttribute("readonly", value);
  }

  public static BooleanAttribute required() {
    return booleanAttribute("required", true);
  }

  public static BooleanAttribute required(boolean value) {
    return booleanAttribute("required", value);
  }

  public static BooleanAttribute required_() {
    return booleanAttribute("required", true);
  }

  public static BooleanAttribute required_(boolean value) {
    return booleanAttribute("required", value);
  }

  public static BooleanAttribute selected() {
    return booleanAttribute("selected", true);
  }

  public static BooleanAttribute selected(boolean value) {
    return booleanAttribute("selected", value);
  }

  public static HtmlAttribute size(String value) {
    return stringAttribute("size", value);
  }

  public static HtmlAttribute step(String value) {
    return stringAttribute("step", value);
  }

  public static EnumAttribute targetBlank() {
    return enumAttribute("target", "_blank");
  }

  public static EnumAttribute targetParent() {
    return enumAttribute("target", "_parent");
  }

  public static EnumAttribute targetSelf() {
    return enumAttribute("target", "_self");
  }

  public static EnumAttribute targetTop() {
    return enumAttribute("target", "_top");
  }

  public static EnumAttribute target() {
    return enumAttribute("target", "_self");
  }

  public static EnumAttribute target(String value) {
    return enumAttribute("target", value);
  }

  public static EnumAttribute typeButton() {
    return enumAttribute("type", "button");
  }

  public static EnumAttribute typeCheckbox() {
    return enumAttribute("type", "checkbox");
  }

  public static EnumAttribute typeColor() {
    return enumAttribute("type", "color");
  }

  public static EnumAttribute typeDate() {
    return enumAttribute("type", "date");
  }

  public static EnumAttribute typeDatetimeLocal() {
    return enumAttribute("type", "datetime-local");
  }

  public static EnumAttribute typeEmail() {
    return enumAttribute("type", "email");
  }

  public static EnumAttribute typeFile() {
    return enumAttribute("type", "file");
  }

  public static EnumAttribute typeHidden() {
    return enumAttribute("type", "hidden");
  }

  public static EnumAttribute typeImage() {
    return enumAttribute("type", "image");
  }

  public static EnumAttribute typeMonth() {
    return enumAttribute("type", "month");
  }

  public static EnumAttribute typeNumber() {
    return enumAttribute("type", "number");
  }

  public static EnumAttribute typePassword() {
    return enumAttribute("type", "password");
  }

  public static EnumAttribute typeRadio() {
    return enumAttribute("type", "radio");
  }

  public static EnumAttribute typeRange() {
    return enumAttribute("type", "range");
  }

  public static EnumAttribute typeReset() {
    return enumAttribute("type", "reset");
  }

  public static EnumAttribute typeSearch() {
    return enumAttribute("type", "search");
  }

  public static EnumAttribute typeSubmit() {
    return enumAttribute("type", "submit");
  }

  public static EnumAttribute typeTel() {
    return enumAttribute("type", "tel");
  }

  public static EnumAttribute typeText() {
    return enumAttribute("type", "text");
  }

  public static EnumAttribute typeTime() {
    return enumAttribute("type", "time");
  }

  public static EnumAttribute typeUrl() {
    return enumAttribute("type", "url");
  }

  public static EnumAttribute typeWeek() {
    return enumAttribute("type", "week");
  }

  public static ScopedEnumAttribute typeForm(String value) {
    return scopedEnumAttribute("type", value, FORM_ELEMENTS);
  }

  public static HtmlAttribute value(String value) {
    return stringAttribute("value", value);
  }

  public static HtmlAttribute alt(String value) {
    return stringAttribute("alt", value);
  }

  public static BooleanAttribute autoplay() {
    return booleanAttribute("autoplay", true);
  }

  public static BooleanAttribute autoplay(boolean value) {
    return booleanAttribute("autoplay", value);
  }

  public static BooleanAttribute controls() {
    return booleanAttribute("controls", true);
  }

  public static BooleanAttribute controls(boolean value) {
    return booleanAttribute("controls", value);
  }

  public static EnumAttribute crossoriginAnonymous() {
    return enumAttribute("crossorigin", "anonymous");
  }

  public static EnumAttribute crossoriginUseCredentials() {
    return enumAttribute("crossorigin", "use-credentials");
  }

  public static EnumAttribute crossorigin() {
    return enumAttribute("crossorigin", "");
  }

  public static EnumAttribute crossorigin(String value) {
    return enumAttribute("crossorigin", value);
  }

  public static HtmlAttribute height(String value) {
    return stringAttribute("height", value);
  }

  public static BooleanAttribute loop() {
    return booleanAttribute("loop", true);
  }

  public static BooleanAttribute loop(boolean value) {
    return booleanAttribute("loop", value);
  }

  public static BooleanAttribute muted() {
    return booleanAttribute("muted", true);
  }

  public static BooleanAttribute muted(boolean value) {
    return booleanAttribute("muted", value);
  }

  public static EnumAttribute preloadAuto() {
    return enumAttribute("preload", "auto");
  }

  public static EnumAttribute preloadMetadata() {
    return enumAttribute("preload", "metadata");
  }

  public static EnumAttribute preloadNone() {
    return enumAttribute("preload", "none");
  }

  public static EnumAttribute preload() {
    return enumAttribute("preload", "metadata");
  }

  public static EnumAttribute preload(String value) {
    return enumAttribute("preload", value);
  }

  public static HtmlAttribute poster(String value) {
    return stringAttribute("poster", value);
  }

  public static HtmlAttribute src(String value) {
    return stringAttribute("src", value);
  }

  public static HtmlAttribute srcset(String value) {
    return stringAttribute("srcset", value);
  }

  public static HtmlAttribute width(String value) {
    return stringAttribute("width", value);
  }

  public static HtmlAttribute download(String value) {
    return stringAttribute("download", value);
  }

  public static HtmlAttribute href(String value) {
    return stringAttribute("href", value);
  }

  public static HtmlAttribute hreflang(String value) {
    return stringAttribute("hreflang", value);
  }

  public static HtmlAttribute ping(String value) {
    return stringAttribute("ping", value);
  }

  public static EnumAttribute referrerpolicyNoReferrer() {
    return enumAttribute("referrerpolicy", "no-referrer");
  }

  public static EnumAttribute referrerpolicyNoReferrerWhenDowngrade() {
    return enumAttribute("referrerpolicy", "no-referrer-when-downgrade");
  }

  public static EnumAttribute referrerpolicyOrigin() {
    return enumAttribute("referrerpolicy", "origin");
  }

  public static EnumAttribute referrerpolicyOriginWhenCrossOrigin() {
    return enumAttribute("referrerpolicy", "origin-when-cross-origin");
  }

  public static EnumAttribute referrerpolicySameOrigin() {
    return enumAttribute("referrerpolicy", "same-origin");
  }

  public static EnumAttribute referrerpolicyStrictOrigin() {
    return enumAttribute("referrerpolicy", "strict-origin");
  }

  public static EnumAttribute referrerpolicyStrictOriginWhenCrossOrigin() {
    return enumAttribute("referrerpolicy", "strict-origin-when-cross-origin");
  }

  public static EnumAttribute referrerpolicyUnsafeUrl() {
    return enumAttribute("referrerpolicy", "unsafe-url");
  }

  public static EnumAttribute referrerpolicy() {
    return enumAttribute("referrerpolicy", "strict-origin-when-cross-origin");
  }

  public static EnumAttribute referrerpolicy(String value) {
    return enumAttribute("referrerpolicy", value);
  }

  public static EnumAttribute relAlternate() {
    return enumAttribute("rel", "alternate");
  }

  public static EnumAttribute relAuthor() {
    return enumAttribute("rel", "author");
  }

  public static EnumAttribute relBookmark() {
    return enumAttribute("rel", "bookmark");
  }

  public static EnumAttribute relCanonical() {
    return enumAttribute("rel", "canonical");
  }

  public static EnumAttribute relDnsPrefetch() {
    return enumAttribute("rel", "dns-prefetch");
  }

  public static EnumAttribute relExternal() {
    return enumAttribute("rel", "external");
  }

  public static EnumAttribute relHelp() {
    return enumAttribute("rel", "help");
  }

  public static EnumAttribute relIcon() {
    return enumAttribute("rel", "icon");
  }

  public static EnumAttribute relLicense() {
    return enumAttribute("rel", "license");
  }

  public static EnumAttribute relManifest() {
    return enumAttribute("rel", "manifest");
  }

  public static EnumAttribute relNext() {
    return enumAttribute("rel", "next");
  }

  public static EnumAttribute relNofollow() {
    return enumAttribute("rel", "nofollow");
  }

  public static EnumAttribute relNoopener() {
    return enumAttribute("rel", "noopener");
  }

  public static EnumAttribute relNoreferrer() {
    return enumAttribute("rel", "noreferrer");
  }

  public static EnumAttribute relOpener() {
    return enumAttribute("rel", "opener");
  }

  public static EnumAttribute relPreconnect() {
    return enumAttribute("rel", "preconnect");
  }

  public static EnumAttribute relPrefetch() {
    return enumAttribute("rel", "prefetch");
  }

  public static EnumAttribute relPreload() {
    return enumAttribute("rel", "preload");
  }

  public static EnumAttribute relPrerender() {
    return enumAttribute("rel", "prerender");
  }

  public static EnumAttribute relPrev() {
    return enumAttribute("rel", "prev");
  }

  public static EnumAttribute relSearch() {
    return enumAttribute("rel", "search");
  }

  public static EnumAttribute relStylesheet() {
    return enumAttribute("rel", "stylesheet");
  }

  public static EnumAttribute relTag() {
    return enumAttribute("rel", "tag");
  }

  public static EnumAttribute rel() {
    return enumAttribute("rel", "canonical");
  }

  public static EnumAttribute rel(String value) {
    return enumAttribute("rel", value);
  }

  public static HtmlAttribute sizes(String value) {
    return stringAttribute("sizes", value);
  }

  public static EnumAttribute typeApplicationRssXml() {
    return enumAttribute("type", "application/rss+xml");
  }

  public static EnumAttribute typeImageXIcon() {
    return enumAttribute("type", "image/x-icon");
  }

  public static EnumAttribute typeTextCss() {
    return enumAttribute("type", "text/css");
  }

  public static EnumAttribute typeTextJavascript() {
    return enumAttribute("type", "text/javascript");
  }

  public static ScopedEnumAttribute typeLink(String value) {
    return scopedEnumAttribute("type", value, LINK_ELEMENTS);
  }

  public static HtmlAttribute colspan(String value) {
    return stringAttribute("colspan", value);
  }

  public static HtmlAttribute rowspan(String value) {
    return stringAttribute("rowspan", value);
  }

  public static HtmlAttribute headers(String value) {
    return stringAttribute("headers", value);
  }

  public static EnumAttribute scopeCol() {
    return enumAttribute("scope", "col");
  }

  public static EnumAttribute scopeColgroup() {
    return enumAttribute("scope", "colgroup");
  }

  public static EnumAttribute scopeRow() {
    return enumAttribute("scope", "row");
  }

  public static EnumAttribute scopeRowgroup() {
    return enumAttribute("scope", "rowgroup");
  }

  public static EnumAttribute scope() {
    return enumAttribute("scope", "row");
  }

  public static EnumAttribute scope(String value) {
    return enumAttribute("scope", value);
  }

  public static HtmlAttribute spanAttr(String value) {
    return stringAttribute("span", value);
  }

  public static BooleanAttribute open() {
    return booleanAttribute("open", true);
  }

  public static BooleanAttribute open(boolean value) {
    return booleanAttribute("open", value);
  }

  public static HtmlAttribute charset(String value) {
    return stringAttribute("charset", value);
  }

  public static HtmlAttribute content(String value) {
    return stringAttribute("content", value);
  }

  public static HtmlAttribute httpEquiv(String value) {
    return stringAttribute("http-equiv", value);
  }

  public static HtmlAttribute media(String value) {
    return stringAttribute("media", value);
  }

  public static HtmlAttribute itemid(String value) {
    return stringAttribute("itemid", value);
  }

  public static HtmlAttribute itemprop(String value) {
    return stringAttribute("itemprop", value);
  }

  public static HtmlAttribute itemref(String value) {
    return stringAttribute("itemref", value);
  }

  public static BooleanAttribute itemscope() {
    return booleanAttribute("itemscope", true);
  }

  public static BooleanAttribute itemscope(boolean value) {
    return booleanAttribute("itemscope", value);
  }

  public static HtmlAttribute itemtype(String value) {
    return stringAttribute("itemtype", value);
  }

  public static HtmlAttribute coords(String value) {
    return stringAttribute("coords", value);
  }

  public static EnumAttribute shapeCircle() {
    return enumAttribute("shape", "circle");
  }

  public static EnumAttribute shapeDefault() {
    return enumAttribute("shape", "default");
  }

  public static EnumAttribute shapePoly() {
    return enumAttribute("shape", "poly");
  }

  public static EnumAttribute shapeRect() {
    return enumAttribute("shape", "rect");
  }

  public static EnumAttribute shape() {
    return enumAttribute("shape", "default");
  }

  public static EnumAttribute shape(String value) {
    return enumAttribute("shape", value);
  }

  public static HtmlAttribute usemap(String value) {
    return stringAttribute("usemap", value);
  }

  public static EnumAttribute wrapHard() {
    return enumAttribute("wrap", "hard");
  }

  public static EnumAttribute wrapSoft() {
    return enumAttribute("wrap", "soft");
  }

  public static EnumAttribute wrap() {
    return enumAttribute("wrap", "hard");
  }

  public static EnumAttribute wrap(String value) {
    return enumAttribute("wrap", value);
  }

  public static HtmlAttribute rows(String value) {
    return stringAttribute("rows", value);
  }

  public static HtmlAttribute cols(String value) {
    return stringAttribute("cols", value);
  }

  public static HtmlAttribute start(String value) {
    return stringAttribute("start", value);
  }

  public static BooleanAttribute reversed() {
    return booleanAttribute("reversed", true);
  }

  public static BooleanAttribute reversed(boolean value) {
    return booleanAttribute("reversed", value);
  }

  public static EnumAttribute kindCaptions() {
    return enumAttribute("kind", "captions");
  }

  public static EnumAttribute kindChapters() {
    return enumAttribute("kind", "chapters");
  }

  public static EnumAttribute kindDescriptions() {
    return enumAttribute("kind", "descriptions");
  }

  public static EnumAttribute kindMetadata() {
    return enumAttribute("kind", "metadata");
  }

  public static EnumAttribute kindSubtitles() {
    return enumAttribute("kind", "subtitles");
  }

  public static EnumAttribute kind() {
    return enumAttribute("kind", "chapters");
  }

  public static EnumAttribute kind(String value) {
    return enumAttribute("kind", value);
  }

  public static HtmlAttribute srclang(String value) {
    return stringAttribute("srclang", value);
  }

  public static HtmlAttribute labelAttr(String value) {
    return stringAttribute("label", value);
  }

  public static BooleanAttribute defaultAttr() {
    return booleanAttribute("default", true);
  }

  public static BooleanAttribute defaultAttr(boolean value) {
    return booleanAttribute("default", value);
  }

  public static HtmlAttribute autocapitalize(String value) {
    return stringAttribute("autocapitalize", value);
  }

  public static HtmlAttribute autocorrect(String value) {
    return stringAttribute("autocorrect", value);
  }

  public static BooleanAttribute customelementregistry() {
    return booleanAttribute("customelementregistry", true);
  }

  public static BooleanAttribute customelementregistry(boolean value) {
    return booleanAttribute("customelementregistry", value);
  }

  public static HtmlAttribute enterkeyhint(String value) {
    return stringAttribute("enterkeyhint", value);
  }

  public static HtmlAttribute headingoffset(String value) {
    return stringAttribute("headingoffset", value);
  }

  public static BooleanAttribute headingreset() {
    return booleanAttribute("headingreset", true);
  }

  public static BooleanAttribute headingreset(boolean value) {
    return booleanAttribute("headingreset", value);
  }

  public static BooleanAttribute inert() {
    return booleanAttribute("inert", true);
  }

  public static BooleanAttribute inert(boolean value) {
    return booleanAttribute("inert", value);
  }

  public static HtmlAttribute inputmode(String value) {
    return stringAttribute("inputmode", value);
  }

  public static HtmlAttribute is(String value) {
    return stringAttribute("is", value);
  }

  public static HtmlAttribute nonce(String value) {
    return stringAttribute("nonce", value);
  }

  public static EnumAttribute popoverAuto() {
    return enumAttribute("popover", "auto");
  }

  public static EnumAttribute popoverHint() {
    return enumAttribute("popover", "hint");
  }

  public static EnumAttribute popoverManual() {
    return enumAttribute("popover", "manual");
  }

  public static EnumAttribute popover() {
    return enumAttribute("popover", "");
  }

  public static EnumAttribute popover(String value) {
    return enumAttribute("popover", value);
  }

  public static HtmlAttribute slotAttr(String value) {
    return stringAttribute("slot", value);
  }

  public static EnumAttribute writingsuggestionsFalse() {
    return enumAttribute("writingsuggestions", "false");
  }

  public static EnumAttribute writingsuggestionsTrue() {
    return enumAttribute("writingsuggestions", "true");
  }

  public static EnumAttribute writingsuggestions() {
    return enumAttribute("writingsuggestions", "true");
  }

  public static EnumAttribute writingsuggestions(String value) {
    return enumAttribute("writingsuggestions", value);
  }

  public static EnumAttribute writingsuggestions(boolean value) {
    return enumAttribute("writingsuggestions", String.valueOf(value));
  }

  public static HtmlAttribute role(String value) {
    return stringAttribute("role", value);
  }

  public static BooleanAttribute alpha() {
    return booleanAttribute("alpha", true);
  }

  public static BooleanAttribute alpha(boolean value) {
    return booleanAttribute("alpha", value);
  }

  public static HtmlAttribute colorspace(String value) {
    return stringAttribute("colorspace", value);
  }

  public static HtmlAttribute command(String value) {
    return stringAttribute("command", value);
  }

  public static HtmlAttribute commandfor(String value) {
    return stringAttribute("commandfor", value);
  }

  public static HtmlAttribute dirname(String value) {
    return stringAttribute("dirname", value);
  }

  public static HtmlAttribute list(String value) {
    return stringAttribute("list", value);
  }

  public static HtmlAttribute popovertarget(String value) {
    return stringAttribute("popovertarget", value);
  }

  public static HtmlAttribute popovertargetaction(String value) {
    return stringAttribute("popovertargetaction", value);
  }

  public static BooleanAttribute switchAttr() {
    return booleanAttribute("switch", true);
  }

  public static BooleanAttribute switchAttr(boolean value) {
    return booleanAttribute("switch", value);
  }

  public static BooleanAttribute switch_() {
    return booleanAttribute("switch", true);
  }

  public static BooleanAttribute switch_(boolean value) {
    return booleanAttribute("switch", value);
  }

  public static HtmlAttribute allow(String value) {
    return stringAttribute("allow", value);
  }

  public static BooleanAttribute allowfullscreen() {
    return booleanAttribute("allowfullscreen", true);
  }

  public static BooleanAttribute allowfullscreen(boolean value) {
    return booleanAttribute("allowfullscreen", value);
  }

  public static HtmlAttribute controlslist(String value) {
    return stringAttribute("controlslist", value);
  }

  public static HtmlAttribute decoding(String value) {
    return stringAttribute("decoding", value);
  }

  public static HtmlAttribute fetchpriority(String value) {
    return stringAttribute("fetchpriority", value);
  }

  public static BooleanAttribute ismap() {
    return booleanAttribute("ismap", true);
  }

  public static BooleanAttribute ismap(boolean value) {
    return booleanAttribute("ismap", value);
  }

  public static HtmlAttribute loading(String value) {
    return stringAttribute("loading", value);
  }

  public static BooleanAttribute playsinline() {
    return booleanAttribute("playsinline", true);
  }

  public static BooleanAttribute playsinline(boolean value) {
    return booleanAttribute("playsinline", value);
  }

  public static HtmlAttribute sandbox(String value) {
    return stringAttribute("sandbox", value);
  }

  public static HtmlAttribute srcdoc(String value) {
    return stringAttribute("srcdoc", value);
  }

  public static HtmlAttribute as(String value) {
    return stringAttribute("as", value);
  }

  public static BooleanAttribute async() {
    return booleanAttribute("async", true);
  }

  public static BooleanAttribute async(boolean value) {
    return booleanAttribute("async", value);
  }

  public static HtmlAttribute blocking(String value) {
    return stringAttribute("blocking", value);
  }

  public static BooleanAttribute defer() {
    return booleanAttribute("defer", true);
  }

  public static BooleanAttribute defer(boolean value) {
    return booleanAttribute("defer", value);
  }

  public static HtmlAttribute imagesizes(String value) {
    return stringAttribute("imagesizes", value);
  }

  public static HtmlAttribute imagesrcset(String value) {
    return stringAttribute("imagesrcset", value);
  }

  public static HtmlAttribute integrity(String value) {
    return stringAttribute("integrity", value);
  }

  public static BooleanAttribute nomodule() {
    return booleanAttribute("nomodule", true);
  }

  public static BooleanAttribute nomodule(boolean value) {
    return booleanAttribute("nomodule", value);
  }

  public static HtmlAttribute property(String value) {
    return stringAttribute("property", value);
  }

  public static HtmlAttribute abbrAttr(String value) {
    return stringAttribute("abbr", value);
  }

  public static HtmlAttribute citeAttr(String value) {
    return stringAttribute("cite", value);
  }

  public static HtmlAttribute dataAttr(String value) {
    return stringAttribute("data", value);
  }

  public static HtmlAttribute closedby(String value) {
    return stringAttribute("closedby", value);
  }

  public static HtmlAttribute datetime(String value) {
    return stringAttribute("datetime", value);
  }

  public static HtmlAttribute high(String value) {
    return stringAttribute("high", value);
  }

  public static HtmlAttribute low(String value) {
    return stringAttribute("low", value);
  }

  public static HtmlAttribute optimum(String value) {
    return stringAttribute("optimum", value);
  }

  public static BooleanAttribute shadowrootclonable() {
    return booleanAttribute("shadowrootclonable", true);
  }

  public static BooleanAttribute shadowrootclonable(boolean value) {
    return booleanAttribute("shadowrootclonable", value);
  }

  public static BooleanAttribute shadowrootcustomelementregistry() {
    return booleanAttribute("shadowrootcustomelementregistry", true);
  }

  public static BooleanAttribute shadowrootcustomelementregistry(boolean value) {
    return booleanAttribute("shadowrootcustomelementregistry", value);
  }

  public static BooleanAttribute shadowrootdelegatesfocus() {
    return booleanAttribute("shadowrootdelegatesfocus", true);
  }

  public static BooleanAttribute shadowrootdelegatesfocus(boolean value) {
    return booleanAttribute("shadowrootdelegatesfocus", value);
  }

  public static HtmlAttribute shadowrootmode(String value) {
    return stringAttribute("shadowrootmode", value);
  }

  public static BooleanAttribute shadowrootserializable() {
    return booleanAttribute("shadowrootserializable", true);
  }

  public static BooleanAttribute shadowrootserializable(boolean value) {
    return booleanAttribute("shadowrootserializable", value);
  }

  public static HtmlAttribute shadowrootslotassignment(String value) {
    return stringAttribute("shadowrootslotassignment", value);
  }

  public static EnumAttribute ariaAtomicFalse() {
    return enumAttribute("aria-atomic", "false");
  }

  public static EnumAttribute ariaAtomicTrue() {
    return enumAttribute("aria-atomic", "true");
  }

  public static EnumAttribute ariaAtomic() {
    return enumAttribute("aria-atomic", "true");
  }

  public static EnumAttribute ariaAtomic(String value) {
    return enumAttribute("aria-atomic", value);
  }

  public static EnumAttribute ariaAtomic(boolean value) {
    return enumAttribute("aria-atomic", String.valueOf(value));
  }

  public static EnumAttribute ariaBusyFalse() {
    return enumAttribute("aria-busy", "false");
  }

  public static EnumAttribute ariaBusyTrue() {
    return enumAttribute("aria-busy", "true");
  }

  public static EnumAttribute ariaBusy() {
    return enumAttribute("aria-busy", "true");
  }

  public static EnumAttribute ariaBusy(String value) {
    return enumAttribute("aria-busy", value);
  }

  public static EnumAttribute ariaBusy(boolean value) {
    return enumAttribute("aria-busy", String.valueOf(value));
  }

  public static EnumAttribute ariaDisabledFalse() {
    return enumAttribute("aria-disabled", "false");
  }

  public static EnumAttribute ariaDisabledTrue() {
    return enumAttribute("aria-disabled", "true");
  }

  public static EnumAttribute ariaDisabled() {
    return enumAttribute("aria-disabled", "true");
  }

  public static EnumAttribute ariaDisabled(String value) {
    return enumAttribute("aria-disabled", value);
  }

  public static EnumAttribute ariaDisabled(boolean value) {
    return enumAttribute("aria-disabled", String.valueOf(value));
  }

  public static EnumAttribute ariaModalFalse() {
    return enumAttribute("aria-modal", "false");
  }

  public static EnumAttribute ariaModalTrue() {
    return enumAttribute("aria-modal", "true");
  }

  public static EnumAttribute ariaModal() {
    return enumAttribute("aria-modal", "true");
  }

  public static EnumAttribute ariaModal(String value) {
    return enumAttribute("aria-modal", value);
  }

  public static EnumAttribute ariaModal(boolean value) {
    return enumAttribute("aria-modal", String.valueOf(value));
  }

  public static EnumAttribute ariaMultilineFalse() {
    return enumAttribute("aria-multiline", "false");
  }

  public static EnumAttribute ariaMultilineTrue() {
    return enumAttribute("aria-multiline", "true");
  }

  public static EnumAttribute ariaMultiline() {
    return enumAttribute("aria-multiline", "true");
  }

  public static EnumAttribute ariaMultiline(String value) {
    return enumAttribute("aria-multiline", value);
  }

  public static EnumAttribute ariaMultiline(boolean value) {
    return enumAttribute("aria-multiline", String.valueOf(value));
  }

  public static EnumAttribute ariaMultiselectableFalse() {
    return enumAttribute("aria-multiselectable", "false");
  }

  public static EnumAttribute ariaMultiselectableTrue() {
    return enumAttribute("aria-multiselectable", "true");
  }

  public static EnumAttribute ariaMultiselectable() {
    return enumAttribute("aria-multiselectable", "true");
  }

  public static EnumAttribute ariaMultiselectable(String value) {
    return enumAttribute("aria-multiselectable", value);
  }

  public static EnumAttribute ariaMultiselectable(boolean value) {
    return enumAttribute("aria-multiselectable", String.valueOf(value));
  }

  public static EnumAttribute ariaReadonlyFalse() {
    return enumAttribute("aria-readonly", "false");
  }

  public static EnumAttribute ariaReadonlyTrue() {
    return enumAttribute("aria-readonly", "true");
  }

  public static EnumAttribute ariaReadonly() {
    return enumAttribute("aria-readonly", "true");
  }

  public static EnumAttribute ariaReadonly(String value) {
    return enumAttribute("aria-readonly", value);
  }

  public static EnumAttribute ariaReadonly(boolean value) {
    return enumAttribute("aria-readonly", String.valueOf(value));
  }

  public static EnumAttribute ariaRequiredFalse() {
    return enumAttribute("aria-required", "false");
  }

  public static EnumAttribute ariaRequiredTrue() {
    return enumAttribute("aria-required", "true");
  }

  public static EnumAttribute ariaRequired() {
    return enumAttribute("aria-required", "true");
  }

  public static EnumAttribute ariaRequired(String value) {
    return enumAttribute("aria-required", value);
  }

  public static EnumAttribute ariaRequired(boolean value) {
    return enumAttribute("aria-required", String.valueOf(value));
  }

  public static EnumAttribute ariaAutocompleteBoth() {
    return enumAttribute("aria-autocomplete", "both");
  }

  public static EnumAttribute ariaAutocompleteInline() {
    return enumAttribute("aria-autocomplete", "inline");
  }

  public static EnumAttribute ariaAutocompleteList() {
    return enumAttribute("aria-autocomplete", "list");
  }

  public static EnumAttribute ariaAutocompleteNone() {
    return enumAttribute("aria-autocomplete", "none");
  }

  public static EnumAttribute ariaAutocomplete(String value) {
    return enumAttribute("aria-autocomplete", value);
  }

  public static EnumAttribute ariaCheckedFalse() {
    return enumAttribute("aria-checked", "false");
  }

  public static EnumAttribute ariaCheckedMixed() {
    return enumAttribute("aria-checked", "mixed");
  }

  public static EnumAttribute ariaCheckedTrue() {
    return enumAttribute("aria-checked", "true");
  }

  public static EnumAttribute ariaCheckedUndefined() {
    return enumAttribute("aria-checked", "undefined");
  }

  public static EnumAttribute ariaChecked(String value) {
    return enumAttribute("aria-checked", value);
  }

  public static EnumAttribute ariaChecked(boolean value) {
    return enumAttribute("aria-checked", String.valueOf(value));
  }

  public static EnumAttribute ariaCurrentDate() {
    return enumAttribute("aria-current", "date");
  }

  public static EnumAttribute ariaCurrentFalse() {
    return enumAttribute("aria-current", "false");
  }

  public static EnumAttribute ariaCurrentLocation() {
    return enumAttribute("aria-current", "location");
  }

  public static EnumAttribute ariaCurrentPage() {
    return enumAttribute("aria-current", "page");
  }

  public static EnumAttribute ariaCurrentStep() {
    return enumAttribute("aria-current", "step");
  }

  public static EnumAttribute ariaCurrentTime() {
    return enumAttribute("aria-current", "time");
  }

  public static EnumAttribute ariaCurrentTrue() {
    return enumAttribute("aria-current", "true");
  }

  public static EnumAttribute ariaCurrent(String value) {
    return enumAttribute("aria-current", value);
  }

  public static EnumAttribute ariaCurrent(boolean value) {
    return enumAttribute("aria-current", String.valueOf(value));
  }

  public static EnumAttribute ariaHaspopupDialog() {
    return enumAttribute("aria-haspopup", "dialog");
  }

  public static EnumAttribute ariaHaspopupFalse() {
    return enumAttribute("aria-haspopup", "false");
  }

  public static EnumAttribute ariaHaspopupGrid() {
    return enumAttribute("aria-haspopup", "grid");
  }

  public static EnumAttribute ariaHaspopupListbox() {
    return enumAttribute("aria-haspopup", "listbox");
  }

  public static EnumAttribute ariaHaspopupMenu() {
    return enumAttribute("aria-haspopup", "menu");
  }

  public static EnumAttribute ariaHaspopupTree() {
    return enumAttribute("aria-haspopup", "tree");
  }

  public static EnumAttribute ariaHaspopupTrue() {
    return enumAttribute("aria-haspopup", "true");
  }

  public static EnumAttribute ariaHaspopup(String value) {
    return enumAttribute("aria-haspopup", value);
  }

  public static EnumAttribute ariaHaspopup(boolean value) {
    return enumAttribute("aria-haspopup", String.valueOf(value));
  }

  public static EnumAttribute ariaInvalidFalse() {
    return enumAttribute("aria-invalid", "false");
  }

  public static EnumAttribute ariaInvalidGrammar() {
    return enumAttribute("aria-invalid", "grammar");
  }

  public static EnumAttribute ariaInvalidSpelling() {
    return enumAttribute("aria-invalid", "spelling");
  }

  public static EnumAttribute ariaInvalidTrue() {
    return enumAttribute("aria-invalid", "true");
  }

  public static EnumAttribute ariaInvalid(String value) {
    return enumAttribute("aria-invalid", value);
  }

  public static EnumAttribute ariaInvalid(boolean value) {
    return enumAttribute("aria-invalid", String.valueOf(value));
  }

  public static EnumAttribute ariaLiveAssertive() {
    return enumAttribute("aria-live", "assertive");
  }

  public static EnumAttribute ariaLiveOff() {
    return enumAttribute("aria-live", "off");
  }

  public static EnumAttribute ariaLivePolite() {
    return enumAttribute("aria-live", "polite");
  }

  public static EnumAttribute ariaLive(String value) {
    return enumAttribute("aria-live", value);
  }

  public static EnumAttribute ariaOrientationHorizontal() {
    return enumAttribute("aria-orientation", "horizontal");
  }

  public static EnumAttribute ariaOrientationUndefined() {
    return enumAttribute("aria-orientation", "undefined");
  }

  public static EnumAttribute ariaOrientationVertical() {
    return enumAttribute("aria-orientation", "vertical");
  }

  public static EnumAttribute ariaOrientation(String value) {
    return enumAttribute("aria-orientation", value);
  }

  public static EnumAttribute ariaPressedFalse() {
    return enumAttribute("aria-pressed", "false");
  }

  public static EnumAttribute ariaPressedMixed() {
    return enumAttribute("aria-pressed", "mixed");
  }

  public static EnumAttribute ariaPressedTrue() {
    return enumAttribute("aria-pressed", "true");
  }

  public static EnumAttribute ariaPressedUndefined() {
    return enumAttribute("aria-pressed", "undefined");
  }

  public static EnumAttribute ariaPressed(String value) {
    return enumAttribute("aria-pressed", value);
  }

  public static EnumAttribute ariaPressed(boolean value) {
    return enumAttribute("aria-pressed", String.valueOf(value));
  }

  public static EnumAttribute ariaSelectedFalse() {
    return enumAttribute("aria-selected", "false");
  }

  public static EnumAttribute ariaSelectedTrue() {
    return enumAttribute("aria-selected", "true");
  }

  public static EnumAttribute ariaSelectedUndefined() {
    return enumAttribute("aria-selected", "undefined");
  }

  public static EnumAttribute ariaSelected(String value) {
    return enumAttribute("aria-selected", value);
  }

  public static EnumAttribute ariaSelected(boolean value) {
    return enumAttribute("aria-selected", String.valueOf(value));
  }

  public static EnumAttribute ariaSortAscending() {
    return enumAttribute("aria-sort", "ascending");
  }

  public static EnumAttribute ariaSortDescending() {
    return enumAttribute("aria-sort", "descending");
  }

  public static EnumAttribute ariaSortNone() {
    return enumAttribute("aria-sort", "none");
  }

  public static EnumAttribute ariaSortOther() {
    return enumAttribute("aria-sort", "other");
  }

  public static EnumAttribute ariaSort(String value) {
    return enumAttribute("aria-sort", value);
  }

  public static HtmlAttribute ariaActivedescendant(String value) {
    return stringAttribute("aria-activedescendant", value);
  }

  public static HtmlAttribute ariaColcount(String value) {
    return stringAttribute("aria-colcount", value);
  }

  public static HtmlAttribute ariaColindex(String value) {
    return stringAttribute("aria-colindex", value);
  }

  public static HtmlAttribute ariaColspan(String value) {
    return stringAttribute("aria-colspan", value);
  }

  public static HtmlAttribute ariaControls(String value) {
    return stringAttribute("aria-controls", value);
  }

  public static HtmlAttribute ariaDetails(String value) {
    return stringAttribute("aria-details", value);
  }

  public static HtmlAttribute ariaErrormessage(String value) {
    return stringAttribute("aria-errormessage", value);
  }

  public static HtmlAttribute ariaFlowto(String value) {
    return stringAttribute("aria-flowto", value);
  }

  public static HtmlAttribute ariaKeyshortcuts(String value) {
    return stringAttribute("aria-keyshortcuts", value);
  }

  public static HtmlAttribute ariaLevel(String value) {
    return stringAttribute("aria-level", value);
  }

  public static HtmlAttribute ariaOwns(String value) {
    return stringAttribute("aria-owns", value);
  }

  public static HtmlAttribute ariaPlaceholder(String value) {
    return stringAttribute("aria-placeholder", value);
  }

  public static HtmlAttribute ariaPosinset(String value) {
    return stringAttribute("aria-posinset", value);
  }

  public static HtmlAttribute ariaRelevant(String value) {
    return stringAttribute("aria-relevant", value);
  }

  public static HtmlAttribute ariaRoledescription(String value) {
    return stringAttribute("aria-roledescription", value);
  }

  public static HtmlAttribute ariaRowcount(String value) {
    return stringAttribute("aria-rowcount", value);
  }

  public static HtmlAttribute ariaRowindex(String value) {
    return stringAttribute("aria-rowindex", value);
  }

  public static HtmlAttribute ariaRowspan(String value) {
    return stringAttribute("aria-rowspan", value);
  }

  public static HtmlAttribute ariaSetsize(String value) {
    return stringAttribute("aria-setsize", value);
  }

  public static HtmlAttribute ariaValuemax(String value) {
    return stringAttribute("aria-valuemax", value);
  }

  public static HtmlAttribute ariaValuemin(String value) {
    return stringAttribute("aria-valuemin", value);
  }

  public static HtmlAttribute ariaValuenow(String value) {
    return stringAttribute("aria-valuenow", value);
  }

  public static HtmlAttribute ariaValuetext(String value) {
    return stringAttribute("aria-valuetext", value);
  }

  public static HtmlAttribute attr(String name, String value) {
    return stringAttribute(name, value);
  }

  /**
   * The type attribute with any value: {@code script(type("module"))}, {@code script(type("application/json"), json)}.
   */
  public static HtmlAttribute type(String value) {
    return stringAttribute("type", value);
  }

  /**
   * A listener for any event by name, for one without its own function: {@code on("fullscreenchange", () -> ...)}.
   */
  public static Listener on(String event, Runnable handler) {
    return Listener.of(event, handler);
  }

  /**
   * A listener for any event by name, with the event.
   */
  public static Listener on(String event, Consumer<DomEvent> handler) {
    return Listener.of(event, handler);
  }

  /**
   * Fills {@code ref} with this element after every render: {@code textarea(ref(keys))}, then {@code keys.get()}.
   */
  public static RefAttr ref(Ref<?> ref) {
    return new RefAttr(ref);
  }

  /**
   * Sets a DOM property that has no attribute on the live element: {@code domProp("indeterminate", true)}.
   */
  public static Prop domProp(String property, String value) {
    return new Prop(property, value);
  }

  /**
   * Sets a DOM property that has no attribute on the live element: {@code domProp("indeterminate", true)}.
   */
  public static Prop domProp(String property, boolean value) {
    return new Prop(property, value);
  }

  /**
   * Sets a DOM property that has no attribute on the live element: {@code domProp("indeterminate", true)}.
   */
  public static Prop domProp(String property, double value) {
    return new Prop(property, value);
  }

  public static HtmlAttribute class_(CharSequence... classNames) {
    return C.class_(classNames);
  }

  public static HtmlAttribute classAttr(CharSequence... classNames) {
    return C.classAttr(classNames);
  }

  public static HtmlAttribute styleAttr(CharSequence... cssDeclarations) {
    return C.styleAttr(cssDeclarations);
  }

  /**
   * A data-* attribute needs a value: data(name, value). The data element needs value(..): data(value("8"), "Eight").
   */
  @Deprecated(
      forRemoval = true
  )
  public static DataAttributeWithoutValue data(String nameWithoutValue) {
    throw new IllegalArgumentException("data(\"" + nameWithoutValue + "\") needs a value: data(name, value)");
  }

  /**
   * Not text: a fragment cannot be a class name or a style. Exists so this mistake fails to compile.
   */
  @Deprecated(
      forRemoval = true
  )
  public static FragmentPassedAsText class_(Frag_I<?> fragment, CharSequence... more) {
    return C.class_(fragment, more);
  }

  /**
   * Not text: a fragment cannot be a class name or a style. Exists so this mistake fails to compile.
   */
  @Deprecated(
      forRemoval = true
  )
  public static FragmentPassedAsText classAttr(Frag_I<?> fragment, CharSequence... more) {
    return C.classAttr(fragment, more);
  }

  /**
   * Not text: a fragment cannot be a class name or a style. Exists so this mistake fails to compile.
   */
  @Deprecated(
      forRemoval = true
  )
  public static FragmentPassedAsText styleAttr(Frag_I<?> fragment, CharSequence... more) {
    return C.styleAttr(fragment, more);
  }

  public static HtmlAttribute data(String name, String value) {
    return stringAttribute("data-" + name, value);
  }

  public static HtmlAttribute event(String eventName, String handler) {
    return stringAttribute("on" + eventName, handler);
  }

  public static HtmlAttribute xmlns(String value) {
    return stringAttribute("xmlns", value);
  }

  /**
   * Same as {@link #ariaLabel(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_label(String value) {
    return ariaLabel(value);
  }

  /**
   * Same as {@link #ariaLabelledby(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_labelledby(String value) {
    return ariaLabelledby(value);
  }

  /**
   * Same as {@link #ariaDescribedby(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_describedby(String value) {
    return ariaDescribedby(value);
  }

  /**
   * Same as {@link #ariaHidden(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_hidden(String value) {
    return ariaHidden(value);
  }

  /**
   * Same as {@link #ariaHidden(boolean)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_hidden(boolean value) {
    return ariaHidden(value);
  }

  /**
   * Same as {@link #ariaHidden()}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_hidden() {
    return ariaHidden();
  }

  /**
   * Same as {@link #ariaExpanded(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_expanded(String value) {
    return ariaExpanded(value);
  }

  /**
   * Same as {@link #ariaExpanded(boolean)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_expanded(boolean value) {
    return ariaExpanded(value);
  }

  /**
   * Same as {@link #ariaExpanded()}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_expanded() {
    return ariaExpanded();
  }

  /**
   * Same as {@link #acceptCharset(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute accept_charset(String value) {
    return acceptCharset(value);
  }

  /**
   * Same as {@link #httpEquiv(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute http_equiv(String value) {
    return httpEquiv(value);
  }

  /**
   * Same as {@link #ariaAtomic(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_atomic(String value) {
    return ariaAtomic(value);
  }

  /**
   * Same as {@link #ariaAtomic(boolean)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_atomic(boolean value) {
    return ariaAtomic(value);
  }

  /**
   * Same as {@link #ariaAtomic()}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_atomic() {
    return ariaAtomic();
  }

  /**
   * Same as {@link #ariaBusy(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_busy(String value) {
    return ariaBusy(value);
  }

  /**
   * Same as {@link #ariaBusy(boolean)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_busy(boolean value) {
    return ariaBusy(value);
  }

  /**
   * Same as {@link #ariaBusy()}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_busy() {
    return ariaBusy();
  }

  /**
   * Same as {@link #ariaDisabled(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_disabled(String value) {
    return ariaDisabled(value);
  }

  /**
   * Same as {@link #ariaDisabled(boolean)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_disabled(boolean value) {
    return ariaDisabled(value);
  }

  /**
   * Same as {@link #ariaDisabled()}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_disabled() {
    return ariaDisabled();
  }

  /**
   * Same as {@link #ariaModal(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_modal(String value) {
    return ariaModal(value);
  }

  /**
   * Same as {@link #ariaModal(boolean)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_modal(boolean value) {
    return ariaModal(value);
  }

  /**
   * Same as {@link #ariaModal()}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_modal() {
    return ariaModal();
  }

  /**
   * Same as {@link #ariaMultiline(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_multiline(String value) {
    return ariaMultiline(value);
  }

  /**
   * Same as {@link #ariaMultiline(boolean)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_multiline(boolean value) {
    return ariaMultiline(value);
  }

  /**
   * Same as {@link #ariaMultiline()}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_multiline() {
    return ariaMultiline();
  }

  /**
   * Same as {@link #ariaMultiselectable(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_multiselectable(String value) {
    return ariaMultiselectable(value);
  }

  /**
   * Same as {@link #ariaMultiselectable(boolean)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_multiselectable(boolean value) {
    return ariaMultiselectable(value);
  }

  /**
   * Same as {@link #ariaMultiselectable()}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_multiselectable() {
    return ariaMultiselectable();
  }

  /**
   * Same as {@link #ariaReadonly(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_readonly(String value) {
    return ariaReadonly(value);
  }

  /**
   * Same as {@link #ariaReadonly(boolean)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_readonly(boolean value) {
    return ariaReadonly(value);
  }

  /**
   * Same as {@link #ariaReadonly()}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_readonly() {
    return ariaReadonly();
  }

  /**
   * Same as {@link #ariaRequired(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_required(String value) {
    return ariaRequired(value);
  }

  /**
   * Same as {@link #ariaRequired(boolean)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_required(boolean value) {
    return ariaRequired(value);
  }

  /**
   * Same as {@link #ariaRequired()}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_required() {
    return ariaRequired();
  }

  /**
   * Same as {@link #ariaAutocomplete(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_autocomplete(String value) {
    return ariaAutocomplete(value);
  }

  /**
   * Same as {@link #ariaChecked(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_checked(String value) {
    return ariaChecked(value);
  }

  /**
   * Same as {@link #ariaChecked(boolean)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_checked(boolean value) {
    return ariaChecked(value);
  }

  /**
   * Same as {@link #ariaCurrent(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_current(String value) {
    return ariaCurrent(value);
  }

  /**
   * Same as {@link #ariaCurrent(boolean)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_current(boolean value) {
    return ariaCurrent(value);
  }

  /**
   * Same as {@link #ariaHaspopup(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_haspopup(String value) {
    return ariaHaspopup(value);
  }

  /**
   * Same as {@link #ariaHaspopup(boolean)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_haspopup(boolean value) {
    return ariaHaspopup(value);
  }

  /**
   * Same as {@link #ariaInvalid(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_invalid(String value) {
    return ariaInvalid(value);
  }

  /**
   * Same as {@link #ariaInvalid(boolean)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_invalid(boolean value) {
    return ariaInvalid(value);
  }

  /**
   * Same as {@link #ariaLive(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_live(String value) {
    return ariaLive(value);
  }

  /**
   * Same as {@link #ariaOrientation(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_orientation(String value) {
    return ariaOrientation(value);
  }

  /**
   * Same as {@link #ariaPressed(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_pressed(String value) {
    return ariaPressed(value);
  }

  /**
   * Same as {@link #ariaPressed(boolean)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_pressed(boolean value) {
    return ariaPressed(value);
  }

  /**
   * Same as {@link #ariaSelected(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_selected(String value) {
    return ariaSelected(value);
  }

  /**
   * Same as {@link #ariaSelected(boolean)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_selected(boolean value) {
    return ariaSelected(value);
  }

  /**
   * Same as {@link #ariaSort(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static EnumAttribute aria_sort(String value) {
    return ariaSort(value);
  }

  /**
   * Same as {@link #ariaActivedescendant(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_activedescendant(String value) {
    return ariaActivedescendant(value);
  }

  /**
   * Same as {@link #ariaColcount(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_colcount(String value) {
    return ariaColcount(value);
  }

  /**
   * Same as {@link #ariaColindex(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_colindex(String value) {
    return ariaColindex(value);
  }

  /**
   * Same as {@link #ariaColspan(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_colspan(String value) {
    return ariaColspan(value);
  }

  /**
   * Same as {@link #ariaControls(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_controls(String value) {
    return ariaControls(value);
  }

  /**
   * Same as {@link #ariaDetails(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_details(String value) {
    return ariaDetails(value);
  }

  /**
   * Same as {@link #ariaErrormessage(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_errormessage(String value) {
    return ariaErrormessage(value);
  }

  /**
   * Same as {@link #ariaFlowto(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_flowto(String value) {
    return ariaFlowto(value);
  }

  /**
   * Same as {@link #ariaKeyshortcuts(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_keyshortcuts(String value) {
    return ariaKeyshortcuts(value);
  }

  /**
   * Same as {@link #ariaLevel(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_level(String value) {
    return ariaLevel(value);
  }

  /**
   * Same as {@link #ariaOwns(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_owns(String value) {
    return ariaOwns(value);
  }

  /**
   * Same as {@link #ariaPlaceholder(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_placeholder(String value) {
    return ariaPlaceholder(value);
  }

  /**
   * Same as {@link #ariaPosinset(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_posinset(String value) {
    return ariaPosinset(value);
  }

  /**
   * Same as {@link #ariaRelevant(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_relevant(String value) {
    return ariaRelevant(value);
  }

  /**
   * Same as {@link #ariaRoledescription(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_roledescription(String value) {
    return ariaRoledescription(value);
  }

  /**
   * Same as {@link #ariaRowcount(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_rowcount(String value) {
    return ariaRowcount(value);
  }

  /**
   * Same as {@link #ariaRowindex(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_rowindex(String value) {
    return ariaRowindex(value);
  }

  /**
   * Same as {@link #ariaRowspan(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_rowspan(String value) {
    return ariaRowspan(value);
  }

  /**
   * Same as {@link #ariaSetsize(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_setsize(String value) {
    return ariaSetsize(value);
  }

  /**
   * Same as {@link #ariaValuemax(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_valuemax(String value) {
    return ariaValuemax(value);
  }

  /**
   * Same as {@link #ariaValuemin(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_valuemin(String value) {
    return ariaValuemin(value);
  }

  /**
   * Same as {@link #ariaValuenow(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_valuenow(String value) {
    return ariaValuenow(value);
  }

  /**
   * Same as {@link #ariaValuetext(java.lang.String)}, spelled as luvs spells hyphenated names.
   */
  public static HtmlAttribute aria_valuetext(String value) {
    return ariaValuetext(value);
  }
}
