package coursework;

import coursework.ui.MovementPanel;
import coursework.ui.ReflectionPanel;
import coursework.ui.StreamPanel;
import coursework.ui.TranslationPanel;
import coursework.ui.Ui;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.ListSelectionModel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.util.List;

@SuppressWarnings("serial")
final class CourseworkFrame extends JFrame {
    CourseworkFrame() {
        super("Курсовая работа по ООП");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(790, 560));

        CardLayout layout = new CardLayout();
        JPanel cards = new JPanel(layout);
        cards.setOpaque(false);

        List<String> titles = List.of(
                "1. Способы перемещения",
                "2. Аннотации и рефлексия",
                "3. Переводчик",
                "4. Stream API"
        );
        List<JPanel> labs = List.of(
                new MovementPanel(), new ReflectionPanel(), new TranslationPanel(), new StreamPanel()
        );
        for (int index = 0; index < labs.size(); index++) {
            cards.add(labs.get(index), titles.get(index));
        }

        JList<String> selection = new JList<>(titles.toArray(String[]::new));
        selection.getAccessibleContext().setAccessibleName("Лабораторные работы");
        selection.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        selection.setFixedCellHeight(41);
        selection.setBackground(Ui.SIDEBAR);
        selection.setSelectionBackground(Ui.SELECTED);
        selection.setSelectionForeground(Ui.INK);
        selection.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index, boolean selected, boolean focus
            ) {
                super.getListCellRendererComponent(list, value, index, selected, focus);
                setFont(Ui.FONT);
                setForeground(Ui.INK);
                setBorder(BorderFactory.createCompoundBorder(
                        getBorder(), BorderFactory.createEmptyBorder(0, 9, 0, 9)
                ));
                return this;
            }
        });
        selection.addListSelectionListener(event -> {
            String title = selection.getSelectedValue();
            if (!event.getValueIsAdjusting() && title != null) {
                layout.show(cards, title);
            }
        });
        selection.setSelectedIndex(0);

        JPanel navigation = new JPanel(new BorderLayout(0, 15));
        navigation.setBackground(Ui.SIDEBAR);
        navigation.setBorder(BorderFactory.createEmptyBorder(24, 19, 20, 19));
        navigation.setPreferredSize(new Dimension(244, 0));
        navigation.add(Ui.heading("Лабораторные работы", 17), BorderLayout.NORTH);
        navigation.add(selection, BorderLayout.CENTER);

        JComponent content = (JComponent) getContentPane();
        content.setBackground(Ui.BACKGROUND);
        content.setLayout(new BorderLayout());
        content.add(navigation, BorderLayout.WEST);
        content.add(cards, BorderLayout.CENTER);

        setSize(980, 650);
        setLocationRelativeTo(null);
    }
}
