package coursework;

import java.awt.BorderLayout;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import org.laba.DictionaryFileReader;
import org.laba.FileReadException;
import org.laba.Translator;

public final class Lab03Panel extends LabPanel {
    private final JComboBox<String> textSource = new JComboBox<>(new String[]{"Ручной ввод", "Текстовый файл"});
    private final JTextArea text = inputArea("translationText", "LOOK forward, dog look to the window.", 5);
    private final FilePicker dictionary = new FilePicker("dictionaryPath", "Встроенный словарь");
    private final FilePicker textFile = new FilePicker("textPath", "Файл текста не выбран");
    private final JScrollPane manualInput = new JScrollPane(text);

    public Lab03Panel() {
        super("Перевести");
        textSource.setName("textSource");
        JButton resetDictionary = new JButton("Встроенный");
        resetDictionary.addActionListener(event -> dictionary.select(null));
        dictionary.add(resetDictionary, BorderLayout.WEST);
        row("Файл словаря", dictionary);
        row("Источник текста", textSource);
        row("Файл текста", textFile);
        row("Текст для перевода", manualInput);
        textSource.addActionListener(event -> updateSource());
        updateSource();
    }

    private void updateSource() {
        boolean fromFile = textSource.getSelectedIndex() == 1;
        textFile.enableSelection(fromFile);
        manualInput.setEnabled(!fromFile);
        text.setEnabled(!fromFile);
    }

    @Override
    protected Job prepare() {
        Path dictionaryPath = dictionary.path;
        Path inputPath = textFile.path;
        boolean fromFile = textSource.getSelectedIndex() == 1;
        String manualText = text.getText();
        if (fromFile && inputPath == null) {
            throw new IllegalArgumentException("Выберите файл текста.");
        }
        return () -> {
            Translator translator = new Translator();
            List<String> entries = dictionaryPath == null
                    ? readBundledDictionary() : new DictionaryFileReader().read(dictionaryPath);
            translator.loadDictionary(entries);
            return translator.translate(fromFile ? readText(inputPath) : manualText);
        };
    }

    private static List<String> readBundledDictionary() throws IOException, FileReadException {
        InputStream stream = Lab03Panel.class.getResourceAsStream("/dictionary.txt");
        if (stream == null) {
            throw new FileReadException("Встроенный словарь отсутствует.");
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            return reader.lines().toList();
        }
    }

    private static String readText(Path path) throws FileReadException {
        try {
            return Files.readString(path, StandardCharsets.UTF_8);
        } catch (IOException exception) {
            throw new FileReadException("Не удалось прочитать текстовый файл: " + path, exception);
        }
    }

    private static final class FilePicker extends JPanel {
        private final JTextField display = new JTextField();
        private final JButton choose = new JButton("Выбрать…");
        private final String defaultLabel;
        private Path path;

        private FilePicker(String name, String defaultLabel) {
            super(new BorderLayout(7, 0));
            this.defaultLabel = defaultLabel;
            display.setEditable(false);
            display.setName(name);
            choose.setName(name + "Choose");
            choose.addActionListener(event -> {
                JFileChooser chooser = new JFileChooser();
                chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
                if (path != null) {
                    chooser.setSelectedFile(path.toFile());
                }
                if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                    select(chooser.getSelectedFile().toPath());
                }
            });
            add(display, BorderLayout.CENTER);
            add(choose, BorderLayout.EAST);
            select(null);
        }

        private void select(Path value) {
            path = value;
            display.setText(path == null ? defaultLabel : path.toString());
            display.setCaretPosition(0);
        }

        private void enableSelection(boolean enabled) {
            display.setEnabled(enabled);
            choose.setEnabled(enabled);
        }
    }
}
