package coursework.ui;

import javax.swing.JComponent;

/** Панель ввода и запуска одного задания. */
public interface TaskPanel {

    /** Название задания в списке выбора. */
    String getTitle();

    /** Панель с полями ввода и кнопками выполнения. */
    JComponent getView();
}