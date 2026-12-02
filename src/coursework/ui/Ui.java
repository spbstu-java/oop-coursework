package coursework.ui;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FlowLayout;

public final class Ui {
    public static final Color INK = new Color(28, 43, 61);
    public static final Color SELECTED = new Color(204, 229, 244);
    public static final Color SIDEBAR = new Color(237, 243, 249);
    public static final Color BACKGROUND = Color.WHITE;
    public static final Font FONT = new Font(Font.DIALOG, Font.PLAIN, 14);
    private static final Color BORDER = new Color(185, 203, 220);
    private static final Color OUTPUT = new Color(246, 249, 253);
    private static final Color SECONDARY = new Color(68, 87, 107);

    private Ui() {
    }

    static void page(JPanel panel, String title, JPanel body) {
        panel.setLayout(new BorderLayout(0, 18));
        panel.setBackground(BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(24, 26, 22, 26));
        panel.add(heading(title, 24), BorderLayout.NORTH);
        panel.add(body, BorderLayout.CENTER);
    }

    public static JLabel heading(String title, int size) {
        JLabel label = new JLabel(title);
        label.setForeground(INK);
        label.setFont(FONT.deriveFont(Font.BOLD, size));
        return label;
    }

    static JLabel hint(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(SECONDARY);
        label.setFont(FONT.deriveFont(13f));
        return label;
    }

    static JButton button(String text) {
        JButton button = new JButton(text);
        button.setFont(FONT);
        return button;
    }

    static JPanel row(Component... items) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEADING, 0, 0));
        row.setOpaque(false);
        for (Component item : items) {
            if (row.getComponentCount() > 0) {
                row.add(Box.createHorizontalStrut(10));
            }
            row.add(item);
        }
        return row;
    }

    static JPanel stack(JComponent... items) {
        JPanel stack = new JPanel();
        stack.setLayout(new BoxLayout(stack, BoxLayout.Y_AXIS));
        stack.setOpaque(false);
        for (JComponent item : items) {
            if (stack.getComponentCount() > 0) {
                stack.add(Box.createVerticalStrut(7));
            }
            item.setAlignmentX(Component.LEFT_ALIGNMENT);
            stack.add(item);
        }
        return stack;
    }

    static JPanel body(JComponent controls, JComponent contents) {
        JPanel body = new JPanel(new BorderLayout(0, 14));
        body.setOpaque(false);
        body.add(controls, BorderLayout.NORTH);
        body.add(contents, BorderLayout.CENTER);
        return body;
    }

    static JTextArea area(boolean editable) {
        JTextArea area = new JTextArea();
        area.setEditable(editable);
        area.setFont(FONT);
        area.setForeground(INK);
        area.setBackground(editable ? Color.WHITE : OUTPUT);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        return area;
    }

    static JPanel field(String title, JTextArea area) {
        JPanel panel = new JPanel(new BorderLayout(0, 5));
        panel.setOpaque(false);
        JLabel label = heading(title, 14);
        label.setLabelFor(area);
        area.getAccessibleContext().setAccessibleName(title);
        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER));
        scroll.setPreferredSize(new Dimension(140, 110));
        panel.add(label, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    static void showResult(JTextArea area, String text) {
        area.setText(text);
        area.setCaretPosition(0);
    }
}
