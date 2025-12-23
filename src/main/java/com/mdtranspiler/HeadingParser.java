package com.mdtranspiler;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.ParseResult;

public class HeadingParser implements ElementParser<Heading> {

    private static final Pattern HASH_HEADING = Pattern.compile("^\\s*(#{1,6})\\s+(.+)$");
    private static final Pattern ALT_H1_MARKER = Pattern.compile("^\\s*={2,}\\s*$");
    private static final Pattern ALT_H2_MARKER = Pattern.compile("^\\s*-{2,}\\s*$");

    @Override
    public ParseResult<Heading> tryParse(String[] lines, int index) {
        String lineIndex = lines[index];

        Heading hash = parseHashHeading(lineIndex);
        if (hash != null) {
            return new ParseResult<>(hash, 1);
        }

        if (index + 1 < lines.length) {
            Heading alt = parseAlternativeHeading(lineIndex, lines[index + 1]);
            if (alt != null) {
                return new ParseResult<>(alt, 2);
            }
        }
        return ParseResult.noMatch();
    }

    private Heading parseHashHeading(String line) {
        Matcher m = HASH_HEADING.matcher(line);
        if (m.matches()) {
            int level = m.group(1).length();
            String text = m.group(2);
            return new Heading(level, text);
        }
        return null;
    }

    private Heading parseAlternativeHeading(String textline, String markerLine) {
        if (textline.trim().isEmpty()) {
            return null;
        }
        if (ALT_H1_MARKER.matcher(markerLine).matches()) {
            return new Heading(1, textline.trim());
        }
        if (ALT_H2_MARKER.matcher(markerLine).matches()) {
            return new Heading(2, textline.trim());
        }

        return null;
    }

}
