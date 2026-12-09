package coursework;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.ListSelectionModel;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;

public class MainFrame extends JFrame {

    private enum Lab {
        STRATEGY("1. Стратегия перемещения"),
        ANNOTATIONS("2. Аннотация @Repeat и вызов скрытых методов"),
        TRANSLATOR("3. Переводчик"),
        STREAMS("4. Stream API");

        private final String title;

        Lab(String title) {
            this.title = title;
        }

        @Override
        public String toString() {
            return title;
        }
    }

    public MainFrame() {
        super("Курсовая работа. Задания 1-4");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        JPanel deck = new JPanel(new java.awt.CardLayout());
        java.awt.CardLayout cards = (java.awt.CardLayout) deck.getLayout();
        deck.add(new Lab1Panel(), Lab.STRATEGY.name());
        deck.add(new Lab2Panel(), Lab.ANNOTATIONS.name());
        deck.add(new Lab3Panel(), Lab.TRANSLATOR.name());
        deck.add(new Lab4Panel(), Lab.STREAMS.name());

        JList<Lab> labs = new JList<Lab>(Lab.values());
        labs.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        labs.setFixedCellHeight(44);
        labs.setFont(labs.getFont().deriveFont(Font.PLAIN, 15f));
        labs.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus);
                label.setBorder(new EmptyBorder(0, 12, 0, 12));
                return label;
            }
        });
        labs.addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting() && labs.getSelectedValue() != null) {
                cards.show(deck, labs.getSelectedValue().name());
            }
        });
        labs.setSelectedIndex(0);

        JLabel caption = new JLabel("Задания");
        caption.setFont(caption.getFont().deriveFont(Font.BOLD, 16f));
        caption.setBorder(new EmptyBorder(0, 4, 8, 0));

        JPanel left = new JPanel(new BorderLayout(0, 0));
        left.setBorder(new EmptyBorder(12, 12, 12, 4));
        left.add(caption, BorderLayout.NORTH);
        JScrollPane listScroll = new JScrollPane(labs);
        listScroll.setBorder(BorderFactory.createEtchedBorder());
        left.add(listScroll, BorderLayout.CENTER);
        left.setPreferredSize(new Dimension(280, 400));
        left.setMinimumSize(new Dimension(220, 200));

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, deck);
        split.setDividerLocation(280);
        split.setResizeWeight(0);
        split.setContinuousLayout(true);
        split.setBorder(BorderFactory.createEmptyBorder());

        getContentPane().add(split, BorderLayout.CENTER);
        setMinimumSize(new Dimension(900, 640));
        setSize(1080, 740);
        setLocationRelativeTo(null);
    }
}
