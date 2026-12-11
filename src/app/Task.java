package app;

import javafx.scene.Node;

public interface Task {

    String getName();

    Node createInputView();

    String execute();
}