package com.mdtranspiler.parser;

import com.mdtranspiler.MarkdownElement;

public record ParseResult<T extends MarkdownElement>(T element, int linesConsumed) {
    public static <T extends MarkdownElement> ParseResult<T> noMatch() {
        return new ParseResult<>(null, 0);
    }

    public boolean matched() {
        return element != null;
    }
}
