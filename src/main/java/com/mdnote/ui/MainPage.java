package com.mdnote.ui;

import com.mdnote.service.MarkdownRenderer;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;

public class MainPage extends JFrame {

    private JTextArea editor;
    private JEditorPane viewer;
    private MarkdownRenderer markdownRenderer;

    /*创建并设置窗口（顶级容器）*/
    public MainPage() {
        setTitle("markdown编辑器");

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        //获取屏幕像素数

        int width = (int)(screenSize.width * 0.5);
        int height = (int)(screenSize.height * 0.5);

        setSize(width, height);

        setLocation(0,0);

        getContentPane().setBackground(Color.lightGray);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        /*在此添加顶级组件*/
        add(splitPane());

        /*渲染*/
        setVisible(true);
    }

    /*顶级组件（将窗口一分为二）*/
    private JSplitPane splitPane() {
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel(), rightPanel());
        //左右容器已作为参数传进去了
        splitPane.setResizeWeight(0.5);

        return splitPane;
    }

    /*左边容器*/
    private JPanel leftPanel() {
        JPanel leftPanel = new JPanel();

        leftPanel.setLayout(new BorderLayout());
        leftPanel.setBorder(BorderFactory.createEtchedBorder());

        //左边容器内容↓
        leftPanel.add(viewer(), BorderLayout.CENTER);

        return leftPanel;
    }

    /*右边容器*/
    private JPanel rightPanel() {
        JPanel rightPanel = new JPanel();

        rightPanel.setLayout(new BorderLayout());
        rightPanel.setBorder(BorderFactory.createEtchedBorder());

        //右边容器内容↓
        editor = new JTextArea();
        JScrollPane rightScrollPane = new JScrollPane(editor);
        rightPanel.add(rightScrollPane, BorderLayout.CENTER); //右侧编辑器

        // 添加事件监听器
        editor.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                updateViewer();//刷新显示
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateViewer();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                updateViewer();
            }

            private void updateViewer() {
                String markdownText = editor.getText();
                markdownRenderer = new MarkdownRenderer(markdownText);
                String html = markdownRenderer.html;
                viewer.setText(html);
            }
        });

        return rightPanel;
    }



    /*查看器（左侧）*/
    private JEditorPane viewer() {
        viewer = new JEditorPane();
        viewer.setEditable(false);
        viewer.setContentType("text/html");
        JScrollPane viewerScrollPane = new JScrollPane(viewer);

        return viewer;
    }

//    public static void main(String[] args) {
//        SwingUtilities.invokeLater(() -> {
//            new MainPage();
//        });
//    }
}
