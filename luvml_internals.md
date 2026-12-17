# luvml internals: the Frag_I hierarchy

Only needed when writing a renderer, parser or printer over a luvml tree, not for creating HTML, XHTML or XML with it.

luvml is built on [luvx-base](https://github.com/luvml/luvx-base) (package `luvx`). Everything in a luvml tree is a **fragment** (`Frag_I`):

```java
package luvx;

public interface Frag_I<I extends Frag_I<I>> extends Self_I<I>, NameOnlyCharSeq {
    FragType_I<I> fragType(); // Union type discrimination
}
```

A fragment is a `CharSequence` in name only, so that it can stand next to plain strings in one argument list; its text methods throw.

### Frag_I Hierarchy and Exhaustive Pattern Matching

This creates a flexible hierarchy that adapts to any grammar. **Derive it, do not trust a copy** — `jacli impls luvx.Frag_I --scope luvml` prints the live tree, concrete classes included. The interface skeleton below is a summary of that output:

```
Frag_I<I>                                  // Root: any structured piece
├── Attr_I<I>                              // Key-value pairs: id="main", color="red"
│   └── Behavior_I<I>                      // Attributes with no markup: Listener_I, Ref_I, Prop_I
├── Node_I<I>                              // Content nodes
│   ├── AttributelessNode_I<I>             // Nodes that cannot have attributes
│   │   ├── StringNode_I<I>                // Nodes containing string content
│   │   │   ├── Text_I<I>                  // Plain text content (HTML-escaped)
│   │   │   ├── Comment_I<I>               // <!-- comments -->
│   │   │   └── CData_I<I>                 // <![CDATA[ ]]> sections (not escaped)
│   │   └── Doctype_I<I>                   // <!DOCTYPE> declarations
│   └── Element_I<I>                       // Structured elements with attributes
│       ├── SelfClosingElement_I<I>        // Elements that cannot contain children
│       │   ├── VoidElement_I<I>           // HTML5 void elements: <br/>, <img/>
│       │   └── ProcessingInstruction_I<I> // <?xml ?>, <?php ?>
│       ├── RawTextElement_I<I>            // Text-only, NOT escaped: <style>, <script>
│       ├── EscapableRawTextElement_I<I>   // Text-only, escaped: <title>, <textarea>
│       └── ContainerElement_I<I>          // Elements that can contain child nodes
└── Frags_I<I>                             // Collections of fragments
```

Note that `RawTextElement_I` and `EscapableRawTextElement_I` are siblings of `ContainerElement_I` under `Element_I`, not children of it — they hold text, not child nodes, so they are a peer kind of element rather than a flavour of container. That split is what the `ElementType_I` union permits, and it is what the switch below has to match.

### Exhaustive Pattern Matching Example

The following demonstrates exhaustive and safe pattern matching with type casting on a `Frag_I`. The grammar is solid, type-safe, and prevents conflicts. This is particularly useful when writing custom renderers, parsers, or printers (to String, network socket, etc.).

The exhaustive pattern matching is responsible for making it possible to mix `Attr_I` and `Element_I` in the same varargs. It's not possible to have a class that implements both `Attr_I` and `Element_I` because the function signatures would conflict (intentional API design).

**Notice**: We are not using `default` case for the switch expression, it is because the pattern matching is exhaustive so default implementation is not required. It is also a way to validate that we indeed evaluated and considered all cases.

```java
String processFragment(Frag_I<?> frag) {
    return switch (frag.fragType()) {
        case Attr_T a -> switch (a.attrType()) {
            case MarkupAttr_T m -> {
                var attr = m.markupAttr(); // Type: Attr_I - NO CASTING!
                yield "Attribute: " + attr.name() + "=" + attr.value();
            }
            case Behavior_T b -> "Behavior, no markup: " + b.behavior().name();
        };
        case Node_T n -> switch (n.nodeType()) {
            case Element_T e -> switch (e.elementType()) {
                case SelfClosingElement_T sce -> switch (sce.selfClosingElementType()) {
                    case VoidElement_T ve -> {
                        var voidElement = ve.voidElement(); // Type: VoidElement_I - NO CASTING!
                        yield "Void Element: <" + voidElement.tagName() + "/>";
                    }
                    case ProcessingInstruction_T pi -> {
                        var procInstr = pi.processingInstruction(); // Type: ProcessingInstruction_I - NO CASTING!
                        yield "Processing Instruction: <?" + procInstr.target() + " " + procInstr.data() + "?>";
                    }
                };
                case RawTextElement_T rte -> {
                    var rawElement = rte.rawTextElement(); // Type: RawTextElement_I - NO CASTING!
                    yield "Raw Text Element: <" + rawElement.tagName() + ">" + rawElement.rawTextContent() + "</" + rawElement.tagName() + ">";
                }
                case EscapableRawTextElement_T erte -> {
                    var escElement = erte.escapableRawTextElement(); // Type: EscapableRawTextElement_I - NO CASTING!
                    yield "Escapable Raw Text Element: <" + escElement.tagName() + ">" + escElement.escapableTextContent() + "</" + escElement.tagName() + ">";
                }
                case ContainerElement_T ce -> {
                    var element = ce.containerElement(); // Type: ContainerElement_I - NO CASTING!
                    yield "Container Element: <" + element.tagName() + ">...</" + element.tagName() + ">";
                }
            };
            case AttributelessNode_T an -> switch (an.attributelessNodeType()) {
                case StringNode_T sn -> switch (sn.stringNodeType()) {
                    case Text_T t -> {
                        var text = t.text(); // Type: Text_I - NO CASTING!
                        yield "Text: " + text.text();
                    }
                    case Comment_T c -> {
                        var comment = c.comment(); // Type: Comment_I - NO CASTING!
                        yield "Comment: <!-- " + comment.comment() + " -->";
                    }
                    case CData_T cd -> {
                        var cdata = cd.cdata(); // Type: CData_I - NO CASTING!
                        yield "CDATA: <![CDATA[" + cdata.cdata() + "]]>";
                    }
                };
                case Doctype_T dt -> {
                    var doctype = dt.doctype(); // Type: Doctype_I - NO CASTING!
                    yield "Doctype: <!DOCTYPE " + doctype.name() + ">";
                }
            };
        };
        case Frags_T f -> {
            var frags = f.frags(); // Type: Frags_I - NO CASTING!
            yield "Collection: " + frags.fragments().size() + " items";
        }
    };
}
```

### Simplified Examples

For common use cases, you can use partial pattern matching:

#### Example 1: Processing Only Elements

```java
String processElements(Frag_I<?> frag) {
    return switch (frag.fragType()) {
        case Node_T n -> switch (n.nodeType()) {
            case Element_T e -> {
                var element = e.element(); // Type: Element_I - NO CASTING!
                yield "Element: <" + element.tagName() + ">";
            }
            default -> "Not an element";
        };
        default -> "Not a node";
    };
}
```

#### Example 2: Extracting Text Content

```java
String extractText(Frag_I<?> frag) {
    return switch (frag.fragType()) {
        case Node_T n -> switch (n.nodeType()) {
            case AttributelessNode_T an -> switch (an.attributelessNodeType()) {
                case StringNode_T sn -> switch (sn.stringNodeType()) {
                    case Text_T t -> t.text().text();
                    case CData_T cd -> cd.cdata().cdata();
                    default -> "";
                };
                default -> "";
            };
            default -> "";
        };
        default -> "";
    };
}
```

#### Example 3: Processing Container Elements

```java
void processContainers(Frag_I<?> frag) {
    switch (frag.fragType()) {
        case Node_T n -> {
            switch (n.nodeType()) {
                case Element_T e -> {
                    switch (e.elementType()) {
                        case ContainerElement_T ce -> {
                            var container = ce.containerElement(); // Type: ContainerElement_I - NO CASTING!
                            System.out.println("Container: <" + container.tagName() + ">");
                            System.out.println("Children: " + container.children().size());
                        }
                        default -> System.out.println("Not a container");
                    }
                }
                default -> System.out.println("Not an element");
            }
        }
        default -> System.out.println("Not a node");
    }
}
```

### Key Benefits

1. **Type Safety**: No explicit casting required - the type system ensures correctness
2. **Exhaustiveness**: Compiler enforces handling of all cases when you choose exhaustive matching
3. **No Conflicts**: The API design prevents classes from implementing conflicting interfaces
4. **Flexibility**: Can drill down to any level of specificity needed
5. **Extensibility**: The unsealed interfaces allow adding new implementations while maintaining type discrimination

### Design Principles

- **Self-bounded types**: Each interface uses `<I extends Interface<I>>` for type-safe self-reference
- **Type carriers**: The `_T` classes carry the typed instance without casting
- **Sealed hierarchy at type level**: The type carrier classes form a sealed hierarchy
- **Unsealed interfaces**: The actual interfaces are unsealed for extensibility
- **Intentional conflicts**: The API is designed so that it's impossible to implement both `Attr_I` and `Node_I` in the same class

