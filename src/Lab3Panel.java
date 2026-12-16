package coursework.src;
import lab03.src.Dictionary;
import lab03.src.Translator;

import javax.swing.*;
import java.awt.*;
import java.io.*;

public class Lab3Panel extends JPanel {
    private JTextArea textInputArea, outputArea;
    private JLabel dictLabel, textLabel;
    private File dictFile, textFile;

    public Lab3Panel() {
        setLayout(new BorderLayout());

        //выбор словаря и текста
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));

        JButton chooseDictBtn = new JButton("Выбрать словарь...");
        chooseDictBtn.addActionListener(e -> chooseDict());
        dictLabel = new JLabel("Словарь не выбран");

        JButton chooseTextBtn = new JButton("Загрузить текст...");
        chooseTextBtn.addActionListener(e -> chooseText());
        textLabel = new JLabel("Текст не выбран");

        topPanel.add(chooseDictBtn);
        topPanel.add(dictLabel);
        topPanel.add(Box.createHorizontalStrut(20));
        topPanel.add(chooseTextBtn);
        topPanel.add(textLabel);

        add(topPanel, BorderLayout.NORTH);

        //два текстовых поля
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        textInputArea = new JTextArea();
        textInputArea.setLineWrap(true);
        textInputArea.setWrapStyleWord(true);
        textInputArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        centerPanel.add(new JScrollPane(textInputArea));

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        centerPanel.add(new JScrollPane(outputArea));

        add(centerPanel, BorderLayout.CENTER);

        //кнопка перевода
        JButton translateBtn = new JButton("Перевести");
        translateBtn.addActionListener(e -> translate());
        add(translateBtn, BorderLayout.SOUTH);
    }

    private void chooseDict() {
        JFileChooser fc = new JFileChooser();
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            dictFile = fc.getSelectedFile();
            dictLabel.setText("Словарь: " + dictFile.getName());
        }
    }

    private void chooseText() {
        JFileChooser fc = new JFileChooser();
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            textFile = fc.getSelectedFile();
            textLabel.setText("Текст: " + textFile.getName());

            try (BufferedReader reader = new BufferedReader(new FileReader(textFile))) {
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    if (sb.length() > 0) sb.append("\n");
                    sb.append(line);
                }
                textInputArea.setText(sb.toString());
            } catch (IOException ex) {
                outputArea.append("Ошибка чтения файла текста: " + ex.getMessage() + "\n");
            }
        }
    }

    private void translate() {
        outputArea.setText("");

        if (dictFile == null) {
            outputArea.append("Ошибка: Сначала выберите файл словаря!\n");
            return;
        }

        Dictionary dictionary = new Dictionary();
        try {
            dictionary.loadFromFile(dictFile.getAbsolutePath());
        } catch (Exception e) {
            outputArea.append("Ошибка загрузки словаря: " + e.getMessage() + "\n");
            return;
        }

        Translator translator = new Translator(dictionary);
        String text = textInputArea.getText();

        if (text.trim().isEmpty()) {
            outputArea.append("Введите текст для перевода вручную или загрузите из файла.\n");
            return;
        }

        String result = translator.translate(text);
        outputArea.append("Перевод:\n" + result + "\n");
    }
}