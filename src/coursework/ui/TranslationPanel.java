package coursework.ui;

import coursework.lab3.DictionaryLoader;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;

@SuppressWarnings("serial")
public final class TranslationPanel extends JPanel {
    private final JTextArea input = Ui.area(true);
    private final JTextArea output = Ui.area(false);
    private final JTextField dictionaryName = new JTextField();
    private final JButton selectDictionary = Ui.button("Выбрать словарь…");
    private final JButton openText = Ui.button("Открыть текст…");
    private final JButton translate = Ui.button("Перевести");
    private Path dictionary = Path.of("dictionary.txt");
    private JFileChooser chooser;

    public TranslationPanel() {
        dictionaryName.setText(dictionary.toString());
        dictionaryName.setFont(Ui.FONT);
        dictionaryName.setEditable(false);

        JLabel label = Ui.heading("Словарь", 14);
        label.setLabelFor(dictionaryName);
        JPanel dictionaryRow = new JPanel(new BorderLayout(10, 0));
        dictionaryRow.setOpaque(false);
        dictionaryRow.add(label, BorderLayout.WEST);
        dictionaryRow.add(dictionaryName, BorderLayout.CENTER);
        dictionaryRow.add(selectDictionary, BorderLayout.EAST);

        selectDictionary.addActionListener(event -> chooseDictionary());
        openText.addActionListener(event -> openSourceText());
        translate.addActionListener(event -> translateText());
        input.setText("Good morning! I look forward to the weekend.");

        JPanel controls = Ui.stack(dictionaryRow, Ui.row(
                openText, translate, Ui.hint("Можно набрать текст вручную.")
        ));
        JPanel fields = new JPanel(new GridLayout(2, 1, 0, 12));
        fields.setOpaque(false);
        fields.add(Ui.field("Исходный текст", input));
        fields.add(Ui.field("Перевод", output));
        Ui.page(this, "Переводчик", Ui.body(controls, fields));
    }

    private void chooseDictionary() {
        Path selected = chooseFile("Выбор словаря");
        if (selected != null) {
            dictionary = selected;
            dictionaryName.setText(dictionary.toString());
            dictionaryName.setCaretPosition(0);
            output.setText("");
        }
    }

    private void openSourceText() {
        Path selected = chooseFile("Выбор текста для перевода");
        if (selected != null) {
            runFileTask(() -> readSource(selected), text -> {
                input.setText(text);
                input.setCaretPosition(0);
                output.setText("");
            });
        }
    }

    private Path chooseFile(String title) {
        if (chooser == null) {
            chooser = new JFileChooser();
            chooser.setFileFilter(new FileNameExtensionFilter("Текстовые файлы (*.txt)", "txt"));
        }
        chooser.setDialogTitle(title);
        if (chooser.showOpenDialog(SwingUtilities.getWindowAncestor(this)) != JFileChooser.APPROVE_OPTION) {
            return null;
        }
        return chooser.getSelectedFile().toPath();
    }

    private String readSource(Path file) throws IOException {
        String text = Files.readString(file, StandardCharsets.UTF_8);
        return text.startsWith("\uFEFF") ? text.substring(1) : text;
    }

    private void translateText() {
        Path selectedDictionary = dictionary;
        String source = input.getText();
        runFileTask(() -> DictionaryLoader.load(selectedDictionary).translate(source),
                text -> Ui.showResult(output, text));
    }

    private void runFileTask(Callable<String> task, Consumer<String> onSuccess) {
        setBusy(true);
        new SwingWorker<String, Void>() {
            @Override
            protected String doInBackground() throws Exception {
                return task.call();
            }

            @Override
            protected void done() {
                try {
                    onSuccess.accept(get());
                } catch (ExecutionException e) {
                    Ui.showResult(output, "Ошибка чтения данных. " + e.getCause().getMessage());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    Ui.showResult(output, "Операция прервана.");
                } finally {
                    setBusy(false);
                }
            }
        }.execute();
    }

    private void setBusy(boolean busy) {
        selectDictionary.setEnabled(!busy);
        openText.setEnabled(!busy);
        translate.setEnabled(!busy);
        input.setEditable(!busy);
    }
}
