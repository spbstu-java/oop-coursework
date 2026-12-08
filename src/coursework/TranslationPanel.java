package coursework;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;

final class TranslationPanel extends AssignmentPanel {
    private final JTextField dictionaryField = new JTextField();
    private final JTextArea source = new JTextArea(5, 48);
    private Path dictionary;

    TranslationPanel(String title) {
        super(title);
        JPanel fields = new JPanel(new BorderLayout(8, 8));

        JPanel dictionaryRow = new JPanel(new BorderLayout(8, 0));
        JLabel dictionaryLabel = new JLabel("Словарь UTF-8");
        dictionaryLabel.setLabelFor(dictionaryField);
        dictionaryField.setEditable(false);
        JButton chooseDictionary = new JButton("Выбрать словарь…");
        chooseDictionary.addActionListener(event -> chooseDictionary());
        dictionaryRow.add(dictionaryLabel, BorderLayout.WEST);
        dictionaryRow.add(dictionaryField, BorderLayout.CENTER);
        dictionaryRow.add(chooseDictionary, BorderLayout.EAST);
        fields.add(dictionaryRow, BorderLayout.NORTH);

        JPanel textPanel = new JPanel(new BorderLayout(0, 4));
        JLabel sourceLabel = new JLabel("Исходный текст");
        sourceLabel.setLabelFor(source);
        source.setLineWrap(true);
        source.setWrapStyleWord(true);
        textPanel.add(sourceLabel, BorderLayout.NORTH);
        textPanel.add(new JScrollPane(source), BorderLayout.CENTER);
        fields.add(textPanel, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.TRAILING, 8, 0));
        JButton loadText = new JButton("Открыть текст из файла…");
        loadText.addActionListener(event -> loadText());
        JButton translate = new JButton("Перевести");
        translate.addActionListener(event -> translate());
        actions.add(loadText);
        actions.add(translate);
        fields.add(actions, BorderLayout.SOUTH);
        setForm(fields);
    }

    private void chooseDictionary() {
        Path selection = chooseFile("Выберите файл словаря");
        if (selection != null) {
            dictionary = selection;
            dictionaryField.setText(dictionary.toString());
            showResult("");
        }
    }

    private void loadText() {
        Path selection = chooseFile("Выберите файл исходного текста");
        if (selection == null) {
            return;
        }
        try {
            String text = Files.readString(selection, StandardCharsets.UTF_8);
            source.setText(text.startsWith("\uFEFF") ? text.substring(1) : text);
            source.setCaretPosition(0);
            showResult("");
        } catch (IOException | SecurityException exception) {
            showError("Не удалось прочитать файл исходного текста: " + selection);
        }
    }

    private void translate() {
        if (dictionary == null) {
            showError("Выберите файл словаря.");
            return;
        }
        try {
            Translator translator = new Translator(DictionaryLoader.load(dictionary));
            showResult(translator.translate(source.getText()));
        } catch (InvalidFileFormatException exception) {
            showError("Ошибка формата словаря: " + exception.getMessage());
        } catch (FileReadException exception) {
            showError(exception.getMessage());
        }
    }

    private Path chooseFile(String title) {
        JFileChooser chooser = new JFileChooser(Path.of("").toAbsolutePath().toFile());
        chooser.setDialogTitle(title);
        chooser.setFileFilter(new FileNameExtensionFilter("Текстовые файлы (*.txt)", "txt"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            return chooser.getSelectedFile().toPath();
        }
        return null;
    }
}
