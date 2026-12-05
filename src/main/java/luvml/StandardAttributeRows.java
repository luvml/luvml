package luvml;

import static luvml.AttributeCategory.*;
import static luvml.AttributeScope.*;
import static luvml.AttributeType.*;

import java.util.List;
import java.util.Set;

/**
 * The attributes of the HTML standard's attribute index (html.spec.whatwg.org, indices, 2026-12-05) and of WAI-ARIA 1.2
 * that the first, hand-picked table lacked, plus three in wide use outside both: role, property (RDFa, Open Graph meta)
 * and controlslist. Not here: color on link (it would clash with the luvs color(..) property; attr("color", ..) works)
 * and the deprecated aria-dropeffect, aria-grabbed.
 */
final class StandardAttributeRows {
    private StandardAttributeRows() {}

    static void addTo(List<HtmlAttributeData> list) {
        // Global
        list.add(row("autocapitalize", STRING, UNIVERSAL, GLOBAL, "Capitalization of text the user types: on, off, none, sentences, words, characters"));
        list.add(row("autocorrect", STRING, UNIVERSAL, GLOBAL, "Whether spelling is corrected while typing: on, off"));
        list.add(row("customelementregistry", BOOLEAN, UNIVERSAL, GLOBAL, "The element gets a null custom element registry"));
        list.add(row("enterkeyhint", STRING, UNIVERSAL, GLOBAL, "Label of the enter key on virtual keyboards: enter, done, go, next, previous, search, send"));
        list.add(row("headingoffset", NUMBER, UNIVERSAL, GLOBAL, "Offset of heading levels inside the element"));
        list.add(row("headingreset", BOOLEAN, UNIVERSAL, GLOBAL, "Heading levels start again inside the element"));
        list.add(row("inert", BOOLEAN, UNIVERSAL, GLOBAL, "The element and its subtree cannot be focused or clicked"));
        list.add(row("inputmode", STRING, UNIVERSAL, GLOBAL, "Kind of virtual keyboard: none, text, tel, email, url, numeric, decimal, search"));
        list.add(row("is", STRING, UNIVERSAL, GLOBAL, "Name of a customized built-in element"));
        list.add(row("nonce", STRING, UNIVERSAL, GLOBAL, "Cryptographic nonce for a content security policy"));
        list.add(choice("popover", UNIVERSAL, GLOBAL, "Makes the element a popover; popover() writes it bare (popover=\"\"), which is the auto state", "auto", "manual", "hint"));
        list.add(row("slot", STRING, UNIVERSAL, GLOBAL, "Name of the shadow tree slot the element goes into"));
        list.add(choice("writingsuggestions", UNIVERSAL, GLOBAL, "Whether the browser may offer writing suggestions", "true", "false"));
        list.add(row("role", TOKEN_LIST, UNIVERSAL, ACCESSIBILITY, "ARIA role of the element"));

        // Forms
        list.add(row("alpha", BOOLEAN, FORM_ELEMENTS, FORM, "A color input also takes an alpha component"));
        list.add(row("colorspace", STRING, FORM_ELEMENTS, FORM, "Color space of a color input: limited-srgb, display-p3"));
        list.add(row("command", STRING, FORM_ELEMENTS, FORM, "Action a button performs on its commandfor element"));
        list.add(row("commandfor", STRING, FORM_ELEMENTS, FORM, "ID of the element a button controls"));
        list.add(row("dirname", STRING, FORM_ELEMENTS, FORM, "Name of the form field that sends the text direction"));
        list.add(row("list", STRING, FORM_ELEMENTS, FORM, "ID of the datalist with suggestions"));
        list.add(row("popovertarget", STRING, FORM_ELEMENTS, FORM, "ID of the popover a button shows or hides"));
        list.add(row("popovertargetaction", STRING, FORM_ELEMENTS, FORM, "What the button does to its popover: toggle, show, hide"));
        list.add(row("switch", BOOLEAN, FORM_ELEMENTS, FORM, "A checkbox shown as a switch"));

        // Media, images, frames
        list.add(row("allow", STRING, SPECIFIC_ELEMENTS, MEDIA, "Permissions policy of an iframe"));
        list.add(row("allowfullscreen", BOOLEAN, SPECIFIC_ELEMENTS, MEDIA, "The iframe may go full screen"));
        list.add(row("controlslist", TOKEN_LIST, MEDIA_ELEMENTS, MEDIA, "Media controls to hide (Chromium): nodownload, nofullscreen, noremoteplayback"));
        list.add(row("decoding", STRING, MEDIA_ELEMENTS, MEDIA, "Image decoding hint: sync, async, auto"));
        list.add(row("fetchpriority", STRING, MEDIA_ELEMENTS, MEDIA, "Fetch priority: auto, high, low"));
        list.add(row("ismap", BOOLEAN, MEDIA_ELEMENTS, MEDIA, "The image is a server-side image map"));
        list.add(row("loading", STRING, MEDIA_ELEMENTS, MEDIA, "When to load: lazy, eager"));
        list.add(row("playsinline", BOOLEAN, MEDIA_ELEMENTS, MEDIA, "Play a video inline, not full screen"));
        list.add(row("sandbox", TOKEN_LIST, SPECIFIC_ELEMENTS, MEDIA, "Restrictions of an iframe, and the allow-* tokens that lift them"));
        list.add(row("srcdoc", STRING, SPECIFIC_ELEMENTS, MEDIA, "HTML document shown in an iframe"));

        // Links and scripts
        list.add(row("as", STRING, LINK_ELEMENTS, LINK, "Destination of a preload: font, image, script, style, fetch ..."));
        list.add(row("async", BOOLEAN, METADATA_ELEMENTS, METADATA, "Run the script as soon as it is loaded"));
        list.add(row("blocking", TOKEN_LIST, METADATA_ELEMENTS, METADATA, "Operations the element blocks: render"));
        list.add(row("defer", BOOLEAN, METADATA_ELEMENTS, METADATA, "Run the script after the document is parsed"));
        list.add(row("imagesizes", STRING, LINK_ELEMENTS, LINK, "Image sizes of a preloaded responsive image"));
        list.add(row("imagesrcset", STRING, LINK_ELEMENTS, LINK, "Image candidates of a preloaded responsive image"));
        list.add(row("integrity", STRING, METADATA_ELEMENTS, METADATA, "Subresource integrity hash"));
        list.add(row("nomodule", BOOLEAN, METADATA_ELEMENTS, METADATA, "Skip the script in browsers that run modules"));
        list.add(row("property", STRING, METADATA_ELEMENTS, METADATA, "RDFa property, as in Open Graph meta: property(\"og:title\")"));

        // Single elements
        list.add(row("abbr", STRING, TABLE_ELEMENTS, TABLE, "Short form of a header cell's label"));
        list.add(row("cite", STRING, SPECIFIC_ELEMENTS, null, "URL of the source of a quotation or change"));
        list.add(row("data", URL, SPECIFIC_ELEMENTS, null, "URL of the resource of an object (dataAttr; data(name, value) is data-*)"));
        list.add(row("closedby", STRING, SPECIFIC_ELEMENTS, null, "What closes a dialog: any, closerequest, none"));
        list.add(row("datetime", DATETIME, SPECIFIC_ELEMENTS, null, "Machine-readable date or time"));
        list.add(row("high", NUMBER, SPECIFIC_ELEMENTS, null, "Low end of the high range of a meter"));
        list.add(row("low", NUMBER, SPECIFIC_ELEMENTS, null, "High end of the low range of a meter"));
        list.add(row("optimum", NUMBER, SPECIFIC_ELEMENTS, null, "Optimum value of a meter"));
        list.add(row("shadowrootclonable", BOOLEAN, SPECIFIC_ELEMENTS, null, "The declarative shadow root is clonable"));
        list.add(row("shadowrootcustomelementregistry", BOOLEAN, SPECIFIC_ELEMENTS, null, "The declarative shadow root gets a null registry"));
        list.add(row("shadowrootdelegatesfocus", BOOLEAN, SPECIFIC_ELEMENTS, null, "The declarative shadow root delegates focus"));
        list.add(row("shadowrootmode", STRING, SPECIFIC_ELEMENTS, null, "Makes a template a declarative shadow root: open, closed"));
        list.add(row("shadowrootserializable", BOOLEAN, SPECIFIC_ELEMENTS, null, "The declarative shadow root is serializable"));
        list.add(row("shadowrootslotassignment", STRING, SPECIFIC_ELEMENTS, null, "Slot assignment of the declarative shadow root: named, manual"));

        // WAI-ARIA 1.2 (aria-label, -labelledby, -describedby, -hidden, -expanded are in the first table)
        for (var a : new String[]{"atomic", "busy", "disabled", "modal", "multiline", "multiselectable", "readonly", "required"})
            list.add(choice("aria-" + a, UNIVERSAL, ACCESSIBILITY, "WAI-ARIA aria-" + a + " (true or false)", "true", "false"));
        list.add(choice("aria-autocomplete", UNIVERSAL, ACCESSIBILITY, "WAI-ARIA aria-autocomplete", "inline", "list", "both", "none"));
        list.add(choice("aria-checked", UNIVERSAL, ACCESSIBILITY, "WAI-ARIA aria-checked", "true", "false", "mixed", "undefined"));
        list.add(choice("aria-current", UNIVERSAL, ACCESSIBILITY, "WAI-ARIA aria-current", "page", "step", "location", "date", "time", "true", "false"));
        list.add(choice("aria-haspopup", UNIVERSAL, ACCESSIBILITY, "WAI-ARIA aria-haspopup", "false", "true", "menu", "listbox", "tree", "grid", "dialog"));
        list.add(choice("aria-invalid", UNIVERSAL, ACCESSIBILITY, "WAI-ARIA aria-invalid", "grammar", "false", "spelling", "true"));
        list.add(choice("aria-live", UNIVERSAL, ACCESSIBILITY, "WAI-ARIA aria-live", "assertive", "off", "polite"));
        list.add(choice("aria-orientation", UNIVERSAL, ACCESSIBILITY, "WAI-ARIA aria-orientation", "horizontal", "undefined", "vertical"));
        list.add(choice("aria-pressed", UNIVERSAL, ACCESSIBILITY, "WAI-ARIA aria-pressed", "true", "false", "mixed", "undefined"));
        list.add(choice("aria-selected", UNIVERSAL, ACCESSIBILITY, "WAI-ARIA aria-selected", "true", "false", "undefined"));
        list.add(choice("aria-sort", UNIVERSAL, ACCESSIBILITY, "WAI-ARIA aria-sort", "ascending", "descending", "none", "other"));
        for (var a : new String[]{"activedescendant", "colcount", "colindex", "colspan", "controls", "details", "errormessage", "flowto", "keyshortcuts",
                "level", "owns", "placeholder", "posinset", "relevant", "roledescription", "rowcount", "rowindex", "rowspan", "setsize",
                "valuemax", "valuemin", "valuenow", "valuetext"})
            list.add(row("aria-" + a, STRING, UNIVERSAL, ACCESSIBILITY, "WAI-ARIA aria-" + a));
    }

    private static HtmlAttributeData row(String name, AttributeType type, AttributeScope scope, AttributeCategory category, String description) {
        return new HtmlAttributeData(name, category == null ? Set.of() : Set.of(category), type, scope, description, Set.of());
    }

    private static HtmlAttributeData choice(String name, AttributeScope scope, AttributeCategory category, String description, String... values) {
        return new HtmlAttributeData(name, Set.of(category), ENUM, scope, description, Set.of(values));
    }
}
