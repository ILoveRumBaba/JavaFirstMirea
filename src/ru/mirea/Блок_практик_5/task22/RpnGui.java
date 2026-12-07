package ru.mirea.Блок_практик_5.task22;

import javax.swing.SwingUtilities;

public class RpnGui {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RpnModel model = new RpnModel();
            CalcView view = new CalcView();
            new CalcController(model, view);
            view.setVisible(true);
        });
    }
}
