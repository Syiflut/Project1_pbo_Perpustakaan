module com.example.project1_pbo {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.project1_pbo to javafx.fxml;
    exports com.example.project1_pbo;
}