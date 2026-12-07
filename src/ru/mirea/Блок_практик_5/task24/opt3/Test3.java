package ru.mirea.Блок_практик_5.task24.opt3;

import javax.swing.SwingUtilities;

public class Test3 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ICreateDocument factory = new CreateTextDocument();
            EditorFrame frame = new EditorFrame(factory);
            frame.setVisible(true);
        });
    }
}
