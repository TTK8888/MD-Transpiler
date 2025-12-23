package com.mdtranspiler;

import java.util.List;

public class HTMLRenderer {

    public String render(List<MarkdownElement> elements) {
        StringBuilder sb = new StringBuilder();
        for (MarkdownElement me : elements) {
            sb.append(renderElement(me));
            sb.append("\n");
        }
        return sb.toString();
    }

    private String renderElement(MarkdownElement element) {
        return switch (element) {
            case Heading h -> "<h%d>%s</h%d>".formatted(h.level(), h.text(), h.level());
            default -> "";
        };
    }
}