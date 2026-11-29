package coursework.app;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

/** Точка входа приложения с графическим интерфейсом. */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ReflectiveOperationException | UnsupportedLookAndFeelException ignored) {
            // Остаётся стандартный внешний вид Swing.
        }
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}