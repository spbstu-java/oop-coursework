package coursework;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import lab3.Dictionary;
import lab3.DictionaryReader;
import lab3.FileReadException;
import lab3.InvalidFileFormatException;
import lab3.TextFileReader;
import lab3.Translator;

public class Lab3Panel extends JPanel {

    private final JTextField dictionaryField = new JTextField();
    private final JTextField textFileField = new JTextField();
    private final JRadioButton fileMode = new JRadioButton("Из файла");
    private final JRadioButton manualMode = new JRadioButton("Вручную", true);
    private final JTextArea manualArea = Ui.inputArea(6);
    private final JButton chooseText = new JButton("Выбрать...");
    private final OutputArea output = new OutputArea();

    public Lab3Panel() {
        super(new BorderLayout(0, 8));
        setBorder(new EmptyBorder(12, 12, 12, 12));

        ButtonGroup modes = new ButtonGroup();
        modes.add(fileMode);
        modes.add(manualMode);
        fileMode.addActionListener(event -> updateMode());
        manualMode.addActionListener(event -> updateMode());

        JButton chooseDictionary = new JButton("Выбрать...");
        chooseDictionary.addActionListener(event -> choose(dictionaryField, "Файл словаря"));
        chooseText.addActionListener(event -> choose(textFileField, "Файл текста"));

        JButton translate = new JButton("Перевести");
        translate.addActionListener(event -> translate());
        JButton example = new JButton("Пример");
        example.addActionListener(event -> insertExample());
        JButton clear = new JButton("Очистить");
        clear.addActionListener(event -> output.setText(""));

        dictionaryField.setText(DataFiles.dictionary().toString());
        textFileField.setText(DataFiles.sampleText().toString());
        manualArea.setText("dog look to the window, dog look forward");

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        buttons.setOpaque(false);
        buttons.add(translate);
        buttons.add(example);
        buttons.add(clear);

        JPanel modesRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        modesRow.setOpaque(false);
        modesRow.add(fileMode);
        modesRow.add(manualMode);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(4, 4, 4, 4);
        constraints.anchor = GridBagConstraints.WEST;
        constraints.fill = GridBagConstraints.HORIZONTAL;

        addRow(form, constraints, 0, "Словарь", dictionaryField, chooseDictionary);
        constraints.gridy = 1;
        constraints.gridx = 0;
        constraints.gridwidth = 1;
        constraints.weightx = 0;
        form.add(new JLabel("Текст"), constraints);
        constraints.gridx = 1;
        constraints.gridwidth = 2;
        constraints.weightx = 1;
        form.add(modesRow, constraints);

        addRow(form, constraints, 2, "Файл текста", textFileField, chooseText);

        constraints.gridy = 3;
        constraints.gridx = 0;
        constraints.gridwidth = 1;
        constraints.weightx = 0;
        constraints.anchor = GridBagConstraints.NORTHWEST;
        constraints.insets = new Insets(10, 4, 4, 4);
        constraints.fill = GridBagConstraints.HORIZONTAL;
        form.add(new JLabel("Ввод"), constraints);
        constraints.anchor = GridBagConstraints.WEST;
        constraints.insets = new Insets(4, 4, 4, 4);
        constraints.gridx = 1;
        constraints.gridwidth = 2;
        constraints.weightx = 1;
        constraints.fill = GridBagConstraints.BOTH;
        form.add(Ui.scroll(manualArea, null), constraints);

        constraints.gridy = 4;
        constraints.gridx = 0;
        constraints.gridwidth = 3;
        constraints.weightx = 1;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        form.add(buttons, constraints);

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(Ui.header(
                "Задание 3. Переводчик",
                "Словарь читается из файла формата «слово или выражение | перевод». "
                        + "Текст берётся из файла или вводится вручную. Регистр не учитывается, "
                        + "неизвестные слова остаются как есть, из нескольких совпадений берётся самое длинное."
        ), BorderLayout.NORTH);
        top.add(form, BorderLayout.CENTER);

        add(top, BorderLayout.NORTH);
        add(Ui.scroll(output, "Результат"), BorderLayout.CENTER);
        updateMode();
    }

    private static void addRow(JPanel form, GridBagConstraints constraints, int row,
                               String label, JTextField field, JButton button) {
        constraints.gridy = row;
        constraints.gridx = 0;
        constraints.gridwidth = 1;
        constraints.weightx = 0;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        form.add(new JLabel(label), constraints);
        constraints.gridx = 1;
        constraints.weightx = 1;
        form.add(field, constraints);
        constraints.gridx = 2;
        constraints.weightx = 0;
        form.add(button, constraints);
    }

    private void updateMode() {
        boolean fromFile = fileMode.isSelected();
        textFileField.setEnabled(fromFile);
        chooseText.setEnabled(fromFile);
        manualArea.setEnabled(!fromFile);
    }

    private void insertExample() {
        manualMode.setSelected(true);
        updateMode();
        manualArea.setText("dog look to the window, dog look forward\ngood morning friend");
        manualArea.requestFocusInWindow();
    }

    private void choose(JTextField target, String title) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle(title);
        chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        chooser.setFileFilter(new FileNameExtensionFilter("Текстовые файлы (*.txt)", "txt"));
        chooser.setAcceptAllFileFilterUsed(true);
        prepareDirectory(chooser, target.getText());
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION && chooser.getSelectedFile() != null) {
            target.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private static void prepareDirectory(JFileChooser chooser, String current) {
        Path start = null;
        if (current != null && !current.trim().isEmpty()) {
            try {
                Path path = Paths.get(current.trim());
                if (Files.isDirectory(path)) {
                    start = path;
                } else if (path.getParent() != null && Files.isDirectory(path.getParent())) {
                    start = path.getParent();
                    if (Files.isRegularFile(path)) {
                        chooser.setSelectedFile(path.toFile());
                    }
                }
            } catch (InvalidPathException exception) {
                start = null;
            }
        }
        if (start == null) {
            Path data = Paths.get("data");
            if (Files.isDirectory(data)) {
                start = data.toAbsolutePath();
            }
        }
        if (start != null) {
            chooser.setCurrentDirectory(start.toFile());
        }
    }

    private void translate() {
        StringBuilder report = new StringBuilder();
        try {
            Path dictionaryPath = pathFrom(dictionaryField, "Путь к файлу словаря не задан.");
            Dictionary dictionary = new DictionaryReader().read(dictionaryPath);
            String source;
            String sourceLabel;
            if (fileMode.isSelected()) {
                Path textPath = pathFrom(textFileField, "Путь к файлу текста не задан.");
                source = new TextFileReader().read(textPath);
                sourceLabel = textPath.toAbsolutePath().toString();
            } else {
                source = manualArea.getText();
                sourceLabel = "ручной ввод";
            }
            if (source == null || source.trim().isEmpty()) {
                output.showText("Текст для перевода пуст.");
                return;
            }
            report.append("Словарь загружен (").append(dictionary.size()).append(" записей): ")
                    .append(dictionaryPath.toAbsolutePath()).append('\n');
            report.append("Источник текста: ").append(sourceLabel).append("\n\n");
            Translator translator = new Translator(dictionary);
            String[] lines = source.split("\\R");
            for (String line : lines) {
                report.append(line).append('\n');
                if (!line.isBlank()) {
                    report.append("-> ").append(translator.translate(line)).append('\n');
                }
                report.append('\n');
            }
            output.showText(report.toString());
        } catch (FileReadException | InvalidFileFormatException exception) {
            output.showText(exception.getMessage());
        } catch (RuntimeException exception) {
            String text = exception.getMessage();
            output.showText("Исключение: " + (text == null || text.isEmpty()
                    ? exception.getClass().getSimpleName()
                    : text));
        }
    }

    private static Path pathFrom(JTextField field, String emptyMessage) throws FileReadException {
        String value = field.getText().trim();
        if (value.isEmpty()) {
            throw new FileReadException(emptyMessage);
        }
        try {
            return Paths.get(value);
        } catch (InvalidPathException exception) {
            throw new FileReadException("Некорректный путь к файлу: " + value, exception);
        }
    }
}
