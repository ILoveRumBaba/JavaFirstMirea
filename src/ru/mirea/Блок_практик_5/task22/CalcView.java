package ru.mirea.Блок_практик_5.task22;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class CalcView extends JFrame {
    private final JTextField display;
    private final Map<String, JButton> btns;

    public CalcView() {
        super("MyCalculator");
        this.btns = new LinkedHashMap<>();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(340, 440);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(6, 6));

        display = new JTextField();
        display.setFont(new Font("Arial", Font.PLAIN, 24));
        display.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(8, 8, 4, 8),
                display.getBorder()
        ));
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(5, 4, 4, 4));
        panel.setBorder(BorderFactory.createEmptyBorder(4, 8, 8, 8));

        String[] labels = {
                "C", "<-", "Space", "±",
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "+", "="
        };

        Font font = new Font("Arial", Font.BOLD, 16);
        for (String label : labels) {
            JButton btn = new JButton(label);
            btn.setFont(font);
            btn.setFocusPainted(false);
            btns.put(label, btn);
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);
    }

    public String getText() {
        return display.getText();
    }

    public void setText(String text) {
        display.setText(text);
    }

    public void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Ошибка", JOptionPane.WARNING_MESSAGE);
    }

    public void onButton(ActionListener listener) {
        for (JButton btn : btns.values()) {
            btn.addActionListener(listener);
        }
    }

    public void onEnter(ActionListener listener) {
        display.addActionListener(listener);
    }
}
