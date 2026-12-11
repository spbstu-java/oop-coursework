package app;

import lab2.AnnotatedMethodRunner;
import lab2.HospitalWard;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class Task2View implements Task {

    @Override
    public String getName() {
        return "Лабораторная 2 — аннотация @RepeatCall";
    }

    @Override
    public Node createInputView() {
        Label info = new Label(
                "Будут выполнены методы HospitalWard, помеченные @RepeatCall. " +
                        "Количество повторений задаётся в аннотации."
        );
        info.setWrapText(true);

        return new VBox(8, info);
    }

    @Override
    public String execute() {
        return OutputCapture.capture(() -> AnnotatedMethodRunner.run(new HospitalWard()));
    }
}