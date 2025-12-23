package com.mdtranspiler;

import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.BufferedReader;

public class MarkdownTranspiler {

    public String convert(String md) {

        StringReader sr = new StringReader(md);
        StringWriter sw = new StringWriter();

        try (BufferedReader br = new BufferedReader(sr)) {
            String line;
            line = br.readLine();
            while (line != null) {
                String htmlLine = parseLine(line);
                if (!htmlLine.isEmpty()) {
                    sw.write(htmlLine);
                    sw.write(System.lineSeparator());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return sw.toString();
    }

    private String parseLine(String line) {
        return "";
    }

}
