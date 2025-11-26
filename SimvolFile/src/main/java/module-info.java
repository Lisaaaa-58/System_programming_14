module com.example.simvolfile {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.simvolfile to javafx.fxml;
    exports com.example.simvolfile;
}