package coursework;

import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.plaf.ColorUIResource;
import javax.swing.plaf.FontUIResource;

public class CourseworkApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            installLook();
            new MainFrame().setVisible(true);
        });
    }

    private static void installLook() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception exception) {
            // Остаётся стандартный вид Swing.
        }
        Font font = new Font("Segoe UI", Font.PLAIN, 14);
        Enumeration<Object> keys = UIManager.getDefaults().keys();
        List<Object> names = new ArrayList<Object>();
        while (keys.hasMoreElements()) {
            names.add(keys.nextElement());
        }
        for (Object key : names) {
            Object value = UIManager.get(key);
            if (value instanceof FontUIResource) {
                UIManager.put(key, new FontUIResource(font));
            }
        }
        UIManager.put("TextArea.inactiveBackground", new ColorUIResource(new Color(247, 246, 243)));
    }
}
