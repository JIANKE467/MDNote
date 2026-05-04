package com.mdnote.service;

import com.vladsch.flexmark.html.HtmlRenderer;
import com.vladsch.flexmark.parser.Parser;
import com.vladsch.flexmark.util.ast.Node;

public class MarkdownRenderer {
    public MarkdownRenderer(String markdownText){

       html=(render(parser(markdownText)));
    }

   public static String html;

    //将Markdown解析成html
    private String parser(String markdownText){
        // 1. 创建 Parser
        Parser parser = Parser.builder().build();

        // 2. 创建 HtmlRenderer
        HtmlRenderer renderer = HtmlRenderer.builder().build();

        // 3. 解析 Markdown -> AST
        Node document = parser.parse(markdownText);

        // 4. 渲染 AST -> HTML
        String html = renderer.render(document);

        return html;
    }

    //将HTML格式化
    public String render(String html) {


        return "<html><body>" + html + "</body></html>";
    }

}
