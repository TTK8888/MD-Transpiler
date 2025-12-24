package com.mdtranspiler;

import com.ParseResult;

public interface ElementParser<T extends MarkdownElement> {
    ParseResult<T> tryParse(String[] lines, int currentIndex);
}
