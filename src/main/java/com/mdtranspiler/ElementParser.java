package com.mdtranspiler.parser;

import com.mdtranspiler.MarkdownElement;

public interface ElementParser<T extends MarkdownElement> {
    ParseResult<T> tryParse(String[] lines, int currentIndex);
}
