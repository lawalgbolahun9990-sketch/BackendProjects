module com.compressor {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.compressor to javafx.fxml;
    exports com.compressor;
}
