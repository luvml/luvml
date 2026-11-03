package luvml.legacy;

import java.lang.String;
import luvml.HtmlAttribute;

/**
 * Obsolete HTML presentational attributes (replaced by CSS), for legacy markup such as HTML email.
 * They are kept out of {@link luvml.A} because their names clash with luvs CSS properties
 * ({@code color(..)}, {@code border(..)}) in any file that imports both.
 */
public final class A {
  private A() {
  }

  /**
   * Alignment (deprecated, use CSS).
   */
  public static HtmlAttribute align(String value) {
    return new HtmlAttribute("align", value);
  }

  /**
   * Background color (deprecated, use CSS).
   */
  public static HtmlAttribute bgcolor(String value) {
    return new HtmlAttribute("bgcolor", value);
  }

  /**
   * Border width (deprecated, use CSS).
   */
  public static HtmlAttribute border(String value) {
    return new HtmlAttribute("border", value);
  }

  /**
   * Cell padding (deprecated, use CSS).
   */
  public static HtmlAttribute cellpadding(String value) {
    return new HtmlAttribute("cellpadding", value);
  }

  /**
   * Cell spacing (deprecated, use CSS).
   */
  public static HtmlAttribute cellspacing(String value) {
    return new HtmlAttribute("cellspacing", value);
  }

  /**
   * Text color (deprecated, use CSS).
   */
  public static HtmlAttribute color(String value) {
    return new HtmlAttribute("color", value);
  }

  /**
   * Font face (deprecated, use CSS).
   */
  public static HtmlAttribute face(String value) {
    return new HtmlAttribute("face", value);
  }
}
