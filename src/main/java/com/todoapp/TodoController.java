package com.todoapp;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.ListCell;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.util.Callback;

public class TodoController {

    @FXML
    private ListView<TodoItem> todoListView;

    @FXML
    private TextField inputField;

    @FXML
    public void initialize() {
        // Set custom cell factory to update appearance and add a delete button
        todoListView.setCellFactory(new Callback<ListView<TodoItem>, ListCell<TodoItem>>() {
            @Override
            public ListCell<TodoItem> call(ListView<TodoItem> param) {
                return new ListCell<TodoItem>() {
                    private final javafx.scene.layout.HBox content;
                    private final javafx.scene.control.Label label;
                    private final javafx.scene.control.Button deleteButton;
                    private final javafx.scene.layout.Region spacer;

                    {
                        label = new javafx.scene.control.Label();
                        spacer = new javafx.scene.layout.Region();
                        javafx.scene.layout.HBox.setHgrow(spacer, javafx.scene.layout.Priority.ALWAYS);
                        deleteButton = new javafx.scene.control.Button("Delete");
                        content = new javafx.scene.layout.HBox(10, label, spacer, deleteButton);
                        content.setAlignment(javafx.geometry.Pos.CENTER_LEFT);

                        deleteButton.setOnAction(event -> {
                            TodoItem item = getItem();
                            if (item != null) {
                                getListView().getItems().remove(item);
                            }
                        });
                    }

                    @Override
                    protected void updateItem(TodoItem item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty || item == null) {
                            setText(null);
                            setGraphic(null);
                        } else {
                            // Use bullet point instead of brackets
                            label.setText("• " + item.getDescription());

                            if (item.isCompleted()) {
                                label.setStyle("-fx-text-fill: green; -fx-strikethrough: true;");
                            } else {
                                label.setStyle("-fx-text-fill: black; -fx-strikethrough: false;");
                            }

                            setText(null);
                            setGraphic(content);
                        }
                    }
                };
            }
        });

        // Add context menu for toggling completion
        ContextMenu contextMenu = new ContextMenu();

        MenuItem toggleItem = new MenuItem("Toggle Complete");
        toggleItem.setOnAction(e -> {
            TodoItem selected = todoListView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                selected.setCompleted(!selected.isCompleted());
                todoListView.refresh();
            }
        });

        contextMenu.getItems().add(toggleItem);
        todoListView.setContextMenu(contextMenu);
    }

    @FXML
    private void handleAdd() {
        String text = inputField.getText();
        if (text != null && !text.trim().isEmpty()) {
            todoListView.getItems().add(new TodoItem(text.trim()));
            inputField.clear();
        }
    }
}
