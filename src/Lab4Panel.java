package coursework.src;
import lab04.src.StreamUtils;
import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Lab4Panel extends JPanel {
    private JTextField[] inputFields;
    private JTextArea outputArea;

    public Lab4Panel() {
        setLayout(new BorderLayout(0, 15));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JPanel topPanel = new JPanel(new BorderLayout(0, 10));
        topPanel.setOpaque(false);
        JPanel inputGrid = new JPanel(new GridLayout(6, 2, 10, 5));
        inputGrid.setOpaque(false);
        String[] labels = {
            "1. Целые числа через запятую (Среднее целых чисел):",
            "2. Слова через запятую (Верхний регистр с префиксом):",
            "3. Числа через запятую (Квадраты уникальных элементов):",
            "4. Слова через запятую (Последний элемент):",
            "5. Числа через запятую (Сумма чётных):",
            "6. Слова через запятую (Преобразование строк в Map):"
        };

        inputFields = new JTextField[6];
        for (int i = 0; i < 6; i++) {
            inputFields[i] = new JTextField();
            inputGrid.add(new JLabel(labels[i]));
            inputGrid.add(inputFields[i]);
        }
        topPanel.add(inputGrid, BorderLayout.CENTER);

        // 2. Кнопка обычного размера (не растянутая)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        buttonPanel.setOpaque(false);
        
        JButton runBtn = new JButton("Вычислить");
        buttonPanel.add(runBtn);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        // --- ЦЕНТР: Результат (растягивается на весь остаток окна) ---
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setMargin(new Insets(15, 15, 15, 15));
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 215)), 
                " Результат вычислений ", 
                0, 0, 
                new Font("Segoe UI", Font.BOLD, 13), 
                new Color(0, 122, 255)
        ));
        
        add(scrollPane, BorderLayout.CENTER);

        // Логика кнопки
        runBtn.addActionListener(e -> run());
    }

    private void run() {
        outputArea.setText("");
        try {
            List<Integer> list1 = parseIntList(inputFields[0].getText());
            outputArea.append("1. Среднее целых чисел: " + StreamUtils.average(list1) + "\n\n");

            List<String> list2 = parseStringList(inputFields[1].getText());
            outputArea.append("2. Строки в верхнем регистре с префиксом \"new\": " + StreamUtils.upperCaseWithPrefix(list2) + "\n\n");

            List<Integer> list3 = parseIntList(inputFields[2].getText());
            outputArea.append("3. Квадраты уникальных элементов: " + StreamUtils.squaresOfUnique(list3) + "\n\n");

            List<String> list4 = parseStringList(inputFields[3].getText());
            outputArea.append("4. Последний элемент или исключение: " + StreamUtils.getLast(list4) + "\n\n");

            int[] array5 = parseIntArray(inputFields[4].getText());
            outputArea.append("5. Сумма чётных чисел массива: " + StreamUtils.sumOfEvens(array5) + "\n\n");

            List<String> list6 = parseStringList(inputFields[5].getText());
            outputArea.append("6. Преобразованые строки в Map: " + StreamUtils.stringsToMap(list6) + "\n");

        } catch (Exception e) {
            outputArea.append("Ошибка ввода данных: " + e.getMessage() + "\n");
        }
    }

    // Вспомогательные методы парсинга
    private List<Integer> parseIntList(String s) {
        return Arrays.stream(s.split(","))
                .map(String::trim).filter(x -> !x.isEmpty())
                .map(Integer::parseInt).collect(Collectors.toList());
    }

    private List<String> parseStringList(String s) {
        return Arrays.stream(s.split(","))
                .map(String::trim).filter(x -> !x.isEmpty())
                .collect(Collectors.toList());
    }

    private int[] parseIntArray(String s) {
        return Arrays.stream(s.split(","))
                .map(String::trim).filter(x -> !x.isEmpty())
                .mapToInt(Integer::parseInt).toArray();
    }
}