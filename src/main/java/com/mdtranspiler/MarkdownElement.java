package com.mdtranspiler;

import com.mdtranspiler.enums.ListType;
import java.util.List;

public sealed interface MarkdownElement permits Heading, Paragraph, Codeblock, MarkdownList, ListItem, HorizontalRule,
                Blockquote, InlineElement {

}

// Block Level elements

record Heading(int level, String text) implements MarkdownElement {
}

record Paragraph(List<InlineElement> content) implements MarkdownElement {
}

record Codeblock(String code, String language) implements MarkdownElement {
}

record MarkdownList(ListType type, List<ListItem> items) implements MarkdownElement {
}

record ListItem(List<MarkdownElement> content) implements MarkdownElement {
}

record HorizontalRule() implements MarkdownElement {
}

record Blockquote(List<MarkdownElement> content) implements MarkdownElement {
}

// Inline Elements

sealed interface InlineElement extends MarkdownElement permits Text, Bold, Italic, Code, Link, Image, LineBreak {
}

record Text(String content) implements InlineElement {
}

record Bold(List<InlineElement> content) implements InlineElement {
}

record Italic(List<InlineElement> content) implements InlineElement {
}

record Code(String content) implements InlineElement {
}

record Link(String text, String url) implements InlineElement {
}

record Image(String alt, String url) implements InlineElement {
}

record LineBreak() implements InlineElement {
}
