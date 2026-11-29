package coursework.ui;

import coursework.output.Output;
import coursework.task3.Dictionary;
import coursework.task3.Translator;
import coursework.task3.exception.FileReadException;
import coursework.task3.exception.InvalidFileFormatException;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/** Задание 3: перевод текста по словарю из файла. */
public final class Task3Panel implements TaskPanel {

    private static final String TITLE = "3. Переводчик по словарю";

    private final Output output;
    private final JPanel view = new JPanel(new GridBagLayout());

    private final JTextField dictionaryField = new JTextField();
    private final JTextField textFileField = new JTextField();
    private final JTextArea inputArea = new JTextArea(10, 70);
    private final JButton dictionaryButton = new JButton("Выбрать словарь…");
    private final JButton textButton = new JButton("Выбрать текст…");
    private final JButton translateButton = new JButton("Перевести");
    private final JButton clearButton = new JButton("Очистить ввод");

    public Task3Panel(Output output) {
        this.output = output;
        dictionaryField.setEditable(false);
        textFileField.setEditable(false);
        inputArea.setLineWrap(true);
        inputArea.setWrapStyleWord(true);
        inputArea.setFont(new Font("Consolas", Font.PLAIN, 13));

        dictionaryButton.addActionListener(e -> chooseDictionary());
        textButton.addActionListener(e -> loadTextFile());
        translateButton.addActionListener(e -> translate());
        clearButton.addActionListener(e -> clearInput());

        buildView();
    }

    @Override
    public String getTitle() {
        return TITLE;
    }

    @Override
    public JComponent getView() {
        return view;
    }

    private void buildView() {
        view.add(new JLabel("Файл словаря:"), grid(0, 0));
        GridBagConstraints c = grid(1, 0);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        view.add(dictionaryField, c);
        view.add(dictionaryButton, grid(2, 0));

        view.add(new JLabel("Файл текста:"), grid(0, 1));
        c = grid(1, 1);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        view.add(textFileField, c);
        view.add(textButton, grid(2, 1));

        c = grid(0, 2);
        c.gridwidth = 3;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        view.add(new JLabel("Текст для перевода (загружается из файла или вводится вручную):"), c);

        c = grid(0, 3);
        c.gridwidth = 3;
        c.fill = GridBagConstraints.BOTH;
        c.weightx = 1;
        c.weighty = 1;
        view.add(new JScrollPane(inputArea), c);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        controls.add(translateButton);
        controls.add(clearButton);
        c = grid(0, 4);
        c.gridwidth = 3;
        c.fill = GridBagConstraints.HORIZONTAL;
        view.add(controls, c);
    }

    private void chooseDictionary() {
        File file = chooseFile("Выберите файл словаря");
        if (file != null) {
            dictionaryField.setText(file.getAbsolutePath());
        }
    }

    private void loadTextFile() {
        File file = chooseFile("Выберите файл с текстом для перевода");
        if (file == null) {
            return;
        }
        try {
            String text = Files.readString(file.toPath(), StandardCharsets.UTF_8);
            inputArea.setText(text);
            textFileField.setText(file.getAbsolutePath());
            output.println("Текст загружен из файла: " + file.getAbsolutePath());
        } catch (IOException e) {
            output.println("Ошибка чтения файла текста: " + e.getMessage());
        }
    }

    private void translate() {
        String dictionaryPath = dictionaryField.getText().trim();
        if (dictionaryPath.isEmpty()) {
            output.println("Ошибка: выберите файл словаря.");
            return;
        }

        String text = inputArea.getText();
        if (text.isBlank()) {
            output.println("Ошибка: введите текст для перевода.");
            return;
        }

        try {
            Dictionary dictionary = Dictionary.load(Path.of(dictionaryPath));
            output.println();
            output.println("Словарь: " + dictionaryPath);
            output.println("Исходный текст:");
            output.println(text);
            output.println("Перевод:");
            output.println(new Translator(dictionary).translate(text));
        } catch (FileReadException | InvalidFileFormatException e) {
            output.println("Ошибка: " + e.getMessage());
        }
    }

    private void clearInput() {
        inputArea.setText("");
        textFileField.setText("");
    }

    private File chooseFile(String title) {
        JFileChooser chooser = new JFileChooser(System.getProperty("user.dir"));
        chooser.setDialogTitle(title);
        chooser.setFileFilter(new FileNameExtensionFilter("Текстовые файлы (*.txt)", "txt"));
        if (chooser.showOpenDialog(view) != JFileChooser.APPROVE_OPTION) {
            return null;
        }
        return chooser.getSelectedFile();
    }

    private static GridBagConstraints grid(int x, int y) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = x;
        c.gridy = y;
        c.insets = new Insets(4, 4, 4, 4);
        c.anchor = GridBagConstraints.WEST;
        return c;
    }
}