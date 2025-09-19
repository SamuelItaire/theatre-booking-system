module com.example.caexercise1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.caexercise1 to javafx.fxml;
    exports com.example.caexercise1;
}