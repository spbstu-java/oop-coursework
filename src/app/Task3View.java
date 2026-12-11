package app;

import lab3.DictionaryLoader;
import lab3.DictionaryTree;
import lab3.FileReadException;
import lab3.InvalidFileFormatException;
import lab3.Translator;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Task3View implements Task {

    private final TextField dictionaryPath = new TextField();
    private final TextField textPath = new TextField();

    private final TextArea manualText = new TextArea();
    private final CheckBox manualMode = new CheckBox("Переводить текст, введённый вручную");

    public Task3View() {
        manualText.setPrefRowCount(4);
        manualText.setWrapText(true);
        manualText.setText("look after the dog");

        manualMode.setSelected(true);
    }

    @Override
    public String getName() {
        return "Лабораторная 3 — словарь и перевод";
    }

    @Override
    public Node createInputView() {
        Button dictionaryBrowse = new Button("Выбрать...");
        dictionaryBrowse.setOnAction(e ->
                chooseFile(dictionaryPath, "Выберите файл словаря", dictionaryBrowse)
        );

        HBox dictionaryRow = new HBox(8, dictionaryPath, dictionaryBrowse);
        HBox.setHgrow(dictionaryPath, Priority.ALWAYS);

        Button textBrowse = new Button("Выбрать...");
        textBrowse.setOnAction(e ->
                chooseFile(textPath, "Выберите файл текста", textBrowse)
        );

        HBox textRow = new HBox(8, textPath, textBrowse);
        HBox.setHgrow(textPath, Priority.ALWAYS);

        textPath.disableProperty().bind(manualMode.selectedProperty());
        textBrowse.disableProperty().bind(manualMode.selectedProperty());
        manualText.disableProperty().bind(manualMode.selectedProperty().not());

        VBox box = new VBox(8,
                new Label("Файл словаря:"),
                dictionaryRow,
                manualMode,
                new Label("Файл текста для перевода:"),
                textRow,
                new Label("Текст для ручного перевода:"),
                manualText
        );
        box.setPadding(new Insets(0));
        return box;
    }

    @Override
    public String execute() {
        String dictionaryFile = dictionaryPath.getText().trim();
        if (dictionaryFile.isEmpty()) {
            return "Ошибка: выберите файл словаря.";
        }

        try {
            DictionaryTree tree = DictionaryLoader.load(Path.of(dictionaryFile));

            String source;
            if (manualMode.isSelected()) {
                source = manualText.getText();
                if (source == null || source.isBlank()) {
                    return "Ошибка: введите текст для перевода.";
                }
            } else {
                String textFile = textPath.getText().trim();
                if (textFile.isEmpty()) {
                    return "Ошибка: выберите файл текста или включите ручной ввод.";
                }
                source = Files.readString(Path.of(textFile), StandardCharsets.UTF_8);
            }

            Translator translator = new Translator(tree);
            String translated = translator.translate(source);

            return "Исходный текст:\n" + source + "\n\nПеревод:\n" + translated;
        } catch (InvalidFileFormatException | FileReadException e) {
            return "Ошибка словаря: " + e.getMessage();
        } catch (IOException e) {
            return "Ошибка чтения текста: " + e.getMessage();
        } catch (Exception e) {
            return "Ошибка: " + e.getMessage();
        }
    }

    private static void chooseFile(TextField target, String title, Button owner) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle(title);
        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Текстовые файлы", "*.txt")
        );

        File file = chooser.showOpenDialog(owner.getScene().getWindow());
        if (file != null) {
            target.setText(file.getAbsolutePath());
        }
    }
}