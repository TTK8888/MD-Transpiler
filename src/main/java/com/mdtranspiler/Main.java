package com.mdtranspiler;

public class Main {
    public static void main(String[] args) {
        MarkdownTranspiler t = new MarkdownTranspiler();
        String md = """
                # Heading 1
                ## Heading 2
                Alt Heading
                ===
                """;
        System.out.println(t.convert(md));
    }
}
