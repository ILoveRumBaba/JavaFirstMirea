package ru.mirea.Блок_практик_5.task24.opt3;

import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class EditorFrame extends JFrame {
    private final ICreateDocument factory;
    private IDocument document;
    private final JTextArea textArea;

    public EditorFrame(ICreateDocument factory) {
        super("Редактор документов");
        this.factory = factory;
        this.document = factory.createNew();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 360);
        setLocationRelativeTo(null);

        textArea = new JTextArea();
        textArea.setFont(new Font("Arial", Font.PLAIN, 15));
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        JMenuItem newItem = new JMenuItem("New");
        newItem.addActionListener(e -> {
            document = this.factory.createNew();
            textArea.setText(document.getContent());
        });

        JMenuItem openItem = new JMenuItem("Open");
        openItem.addActionListener(e -> {
            document = this.factory.createOpen();
            textArea.setText(document.getContent());
        });

        JMenuItem saveItem = new JMenuItem("Save");
        saveItem.addActionListener(e -> {
            if (document == null) {
                document = this.factory.createNew();
            }
            document.setContent(textArea.getText());
            document.save();
            JOptionPane.showMessageDialog(this, "Документ сохранен");
        });

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);

        setJMenuBar(menuBar);
    }
}
