package com.mdtranspiler;

import java.util.List;

public class MarkdownTranspiler {

    private final MarkdownParser parser;
    private final HTMLRenderer renderer;

    public MarkdownTranspiler() {
        this.parser = new MarkdownParser();
        this.renderer = new HTMLRenderer();
    }

    public String convert(String md) {
        List<MarkdownElement> ast = parser.parse(md);
        return renderer.render(ast);
    }

}
