package coursework;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public final class CourseworkApp {
    private CourseworkApp() {}

    public static void main(String[] args) {
        if (java.awt.GraphicsEnvironment.isHeadless()) {
            System.err.println("Для запуска приложения требуется графическая среда.");
            return;
        }
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ignored) {
                // Swing already has a default look and feel.
            }
            new MainWindow().setVisible(true);
        });
    }
}
