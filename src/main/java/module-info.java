module com.example.conveyer_ {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.apache.poi.poi;
    requires org.apache.poi.ooxml;


    opens com.example.conveyer_ to javafx.fxml;
    exports com.example.conveyer_;
    exports com.example.conveyer_.core;
    opens com.example.conveyer_.core to javafx.fxml;
}