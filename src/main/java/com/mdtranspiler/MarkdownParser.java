package com.mdtranspiler;

import java.util.ArrayList;
import java.util.List;

import com.ParseResult;

public class MarkdownParser {
    private final List<ElementParser<?>> parsers;

    public MarkdownParser() {
        this.parsers = List.of(new HeadingParser()
        // add more parsers here
        );
    }

    public List<MarkdownElement> parse(String md) {
        List<MarkdownElement> result = new ArrayList<>();
        String[] lines = md.split("\n", -1);

        int i = 0;
        while (i < lines.length) {
            boolean matched = false;

            for (ElementParser<?> parser : parsers) {
                ParseResult<?> res = parser.tryParse(lines, i);
                if (res.matched()) {
                    result.add(res.element());
                    i += res.linesConsumed();
                    matched = true;
                    break;
                }
            }
            if (!matched)
                i++;
        }
        return result;
    }

}
