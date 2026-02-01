module com.todoapp {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.todoapp to javafx.fxml;
    exports com.todoapp;
}
