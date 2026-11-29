package coursework.output;

import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

/**
 * Вывод в текстовую область Swing. Область доступна только для чтения,
 * поэтому весь текст заданий попадает в неё, а не в консоль.
 */
public final class TextAreaOutput implements Output {

    private final JTextArea textArea;

    public TextAreaOutput(JTextArea textArea) {
        if (textArea == null) {
            throw new IllegalArgumentException("Текстовая область не может быть null.");
        }
        this.textArea = textArea;
    }

    @Override
    public void print(String text) {
        append(text);
    }

    @Override
    public void println(String text) {
        append(text + System.lineSeparator());
    }

    @Override
    public void println() {
        append(System.lineSeparator());
    }

    private void append(String text) {
        String value = (text == null) ? "" : text;
        Runnable update = () -> {
            textArea.append(value);
            textArea.setCaretPosition(textArea.getDocument().getLength());
        };
        if (SwingUtilities.isEventDispatchThread()) {
            update.run();
        } else {
            SwingUtilities.invokeLater(update);
        }
    }
}