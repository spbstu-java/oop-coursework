package coursework;

import java.awt.Color;
import java.awt.Font;
import java.awt.Insets;
import javax.swing.JTextArea;

public class OutputArea extends JTextArea {

    public OutputArea() {
        setEditable(false);
        setLineWrap(true);
        setWrapStyleWord(true);
        setFont(new Font("Consolas", Font.PLAIN, 14));
        setMargin(new Insets(8, 8, 8, 8));
        setBackground(new Color(247, 246, 243));
    }

    @Override
    public void setEditable(boolean editable) {
        super.setEditable(false);
    }

    public void appendLine(String line) {
        append(line == null ? "" : line);
        append("\n");
        setCaretPosition(getDocument().getLength());
    }

    public void showText(String text) {
        setText(text == null ? "" : text);
        setCaretPosition(0);
    }
}
