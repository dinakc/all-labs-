package ui;

import javax.swing.*;

public class LogPanel extends JPanel {

    private final JTextArea log;

    public LogPanel() {
        log = new JTextArea(5, 80);
        log.setEditable(false);
        add(new JScrollPane(log));
    }

    public void append(String text) {
        log.append(text + "\n");
    }
}
