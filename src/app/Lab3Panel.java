package app;

import lab3.Dictionary;
import lab3.FileReadException;
import lab3.InvalidFileFormatException;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.BorderLayout;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

final class Lab3Panel extends TaskPanel {
    private final JTextField dictionaryPath = field("examples/dictionary.txt", "dictionaryPath");
    private final JTextArea input = new JTextArea("Good morning! Take care of the computer.", 5, 40);
    private final JLabel textSource = new JLabel("Ручной ввод (или загрузка из файла)");

    Lab3Panel() {
        super("Словарь: UTF-8, формат «слово или выражение | перевод».");
        JPanel dict = new JPanel(new BorderLayout(6, 0));
        dict.add(dictionaryPath, BorderLayout.CENTER);
        dict.add(button("Выбрать словарь...", "chooseDictionary", this::chooseDictionary), BorderLayout.EAST);
        row("Файл словаря:", dict);
        JPanel source = new JPanel(new BorderLayout(6, 0));
        source.add(textSource, BorderLayout.CENTER);
        source.add(button("Загрузить текст...", "chooseText", this::chooseText), BorderLayout.EAST);
        row("Источник текста:", source);
        input.setName("inputText");
        input.setLineWrap(true);
        input.setWrapStyleWord(true);
        row("Текст для перевода:", new JScrollPane(input));
        row("", button("Перевести", "run", () -> execute(this::translate)));
    }

    private Path chooseFile() {
        JFileChooser chooser = new JFileChooser(Path.of(".").toFile());
        chooser.setFileFilter(new FileNameExtensionFilter("Текстовые файлы (*.txt)", "txt"));
        return chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION ? chooser.getSelectedFile().toPath() : null;
    }

    private void chooseDictionary() {
        Path path = chooseFile();
        if (path != null) dictionaryPath.setText(path.toAbsolutePath().toString());
    }

    private void chooseText() {
        Path path = chooseFile();
        if (path != null) execute(() -> loadText(path));
    }

    void loadText(Path path) throws java.io.IOException {
        input.setText(Files.readString(path, StandardCharsets.UTF_8));
        textSource.setText("Файл: " + path.getFileName() + " (можно редактировать)");
        System.out.println("Текст загружен из файла: " + path);
    }

    private void translate() throws Exception {
        Dictionary dictionary = new Dictionary();
        try {
            dictionary.loadFromFile(dictionaryPath.getText().trim());
            System.out.println("Словарь успешно загружен.\n\nПеревод:");
            System.out.println(dictionary.translate(input.getText()));
        } catch (InvalidFileFormatException e) {
            System.out.println("Ошибка формата словаря: " + e.getMessage());
        } catch (FileReadException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }
    }
}
