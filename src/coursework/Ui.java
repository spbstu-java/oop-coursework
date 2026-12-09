package coursework;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.text.View;

public final class Ui {

    private Ui() {
    }

    public static JPanel header(String title, String description) {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 18f));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        WrappingText descriptionText = new WrappingText(description);
        descriptionText.setAlignmentX(Component.LEFT_ALIGNMENT);

        header.add(titleLabel);
        header.add(Box.createVerticalStrut(2));
        header.add(descriptionText);
        return header;
    }

    public static JTextArea inputArea(int rows) {
        JTextArea area = new JTextArea(rows, 40);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Consolas", Font.PLAIN, 14));
        area.setMargin(new java.awt.Insets(8, 8, 8, 8));
        return area;
    }

    public static JScrollPane scroll(JComponent view, String title) {
        JScrollPane scroll = new JScrollPane(view);
        if (title != null) {
            scroll.setBorder(BorderFactory.createTitledBorder(title));
        }
        return scroll;
    }

    private static final class WrappingText extends JTextArea {

        private WrappingText(String text) {
            super(text);
            setLineWrap(true);
            setWrapStyleWord(true);
            setEditable(false);
            setFocusable(false);
            setOpaque(false);
            setBorder(new EmptyBorder(6, 0, 8, 0));
        }

        @Override
        public void setEditable(boolean editable) {
            super.setEditable(false);
        }

        @Override
        public Dimension getPreferredSize() {
            int width = targetWidth();
            if (width <= 0) {
                return super.getPreferredSize();
            }
            Insets insets = getInsets();
            View root = getUI().getRootView(this);
            root.setSize(Math.max(1, width - insets.left - insets.right), Integer.MAX_VALUE);
            int height = (int) Math.ceil(root.getPreferredSpan(View.Y_AXIS)) + insets.top + insets.bottom;
            return new Dimension(width, Math.max(height, 1));
        }

        private int targetWidth() {
            Container node = getParent();
            while (node != null) {
                if (node.getWidth() > 0) {
                    Insets insets = node.getInsets();
                    int width = node.getWidth() - insets.left - insets.right;
                    if (width > 40) {
                        return width;
                    }
                }
                node = node.getParent();
            }
            return 0;
        }
    }
}
