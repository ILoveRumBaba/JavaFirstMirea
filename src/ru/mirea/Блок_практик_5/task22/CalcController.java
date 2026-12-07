package ru.mirea.Блок_практик_5.task22;

import java.awt.event.ActionEvent;

public class CalcController {
    private final RpnModel model;
    private final CalcView view;

    public CalcController(RpnModel model, CalcView view) {
        this.model = model;
        this.view = view;
        this.view.onButton(this::onClick);
        this.view.onEnter(e -> solve());
    }

    private void solve() {
        try {
            double res = model.eval(view.getText());
            if (res == (long) res) {
                view.setText(String.valueOf((long) res));
            } else {
                view.setText(String.valueOf(res));
            }
        } catch (RuntimeException e) {
            view.showError(e.getMessage());
        }
    }

    private void onClick(ActionEvent e) {
        String cmd = e.getActionCommand();
        String cur = view.getText();

        switch (cmd) {
            case "=":
                solve();
                break;
            case "C":
                view.setText("");
                break;
            case "<-":
                if (!cur.isEmpty()) {
                    view.setText(cur.substring(0, cur.length() - 1));
                }
                break;
            case "Space":
                view.setText(cur + " ");
                break;
            case "±":
                flipSign(cur);
                break;
            case "+":
            case "-":
            case "*":
            case "/":
                addOp(cur, cmd);
                break;
            default:
                view.setText(cur + cmd);
                break;
        }
    }

    private void addOp(String cur, String op) {
        if (cur.isEmpty() || cur.endsWith(" ")) {
            view.setText(cur + op + " ");
        } else {
            view.setText(cur + " " + op + " ");
        }
    }

    private void flipSign(String cur) {
        if (cur.isEmpty() || cur.endsWith(" ")) {
            view.setText(cur + "-");
            return;
        }
        int idx = cur.lastIndexOf(' ');
        String head = idx == -1 ? "" : cur.substring(0, idx + 1);
        String tail = idx == -1 ? cur : cur.substring(idx + 1);
        if (tail.startsWith("-")) {
            view.setText(head + tail.substring(1));
        } else {
            view.setText(head + "-" + tail);
        }
    }
}
