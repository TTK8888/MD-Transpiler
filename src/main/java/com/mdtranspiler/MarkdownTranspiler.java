package com.mdtranspiler;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MarkdownTranspiler {

    public String convert(String md) {
        List<MarkdownElement> ast = parse(md);
        return toHtml(ast);
    }

    private List<MarkdownElement> parse(String md) {
        List<MarkdownElement> result = new ArrayList<>();
        String[] lines = md.split("\n", -1);

        int i = 0;
        while (i < lines.length) {
            String line = lines[i];

            Heading hashHeading = parseHashHeading(line);
            if (hashHeading != null) {
                result.add(hashHeading);
                i++;
                continue;
            }

            // Try alternate heading - check next line for == or --
            if (i + 1 < lines.length) {
                Heading altHeading = parseAlternativeHeading(line, lines[i + 1]);
                if (altHeading != null) {
                    result.add(altHeading);
                    i += 2;
                    continue;
                }
            }
            // skip unrecognized lines for now
            i++;
        }
        return result;
    }

    private String toHtml(List<MarkdownElement> elements) {
        StringBuilder sb = new StringBuilder();

        for (MarkdownElement mdelement : elements) {
            sb.append(elementToHtml(mdelement));
            sb.append("\n");
        }
        return sb.toString();
    }

    private String elementToHtml(MarkdownElement element) {
        return switch (element) {
            case Heading h -> String.format("<h%d>%s</h%d>", h.level(), h.text(), h.level());
            default -> "";
        };
    }

    private static final Pattern HASH_HEADING = Pattern.compile("^\\s*(#{1,6})\\s+(.+)$");
    private static final Pattern ALT_H1_MARKER = Pattern.compile("^\\s*={2,}\\s*$");
    private static final Pattern ALT_H2_MARKER = Pattern.compile("^\\s*-{2,}\\s*$");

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
