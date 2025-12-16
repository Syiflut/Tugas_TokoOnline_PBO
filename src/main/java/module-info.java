module com.example.tokoonline {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.tokoonline to javafx.fxml;
    exports com.example.tokoonline;
}