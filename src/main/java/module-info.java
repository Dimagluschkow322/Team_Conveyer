module com.example.conveyer_ {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.apache.poi.poi;
    requires org.apache.poi.ooxml;
    requires java.desktop;
    requires jdk.sctp;


    opens com.example.conveyer_ to javafx.fxml;
    exports com.example.conveyer_;
    exports com.example.conveyer_.core;
    opens com.example.conveyer_.core to javafx.fxml;
    exports com.example.conveyer_.core.ReaderModule;
    opens com.example.conveyer_.core.ReaderModule to javafx.fxml;
    exports com.example.conveyer_.core.ValidatorModule;
    opens com.example.conveyer_.core.ValidatorModule to javafx.fxml;
    exports com.example.conveyer_.core.TransformModule;
    opens com.example.conveyer_.core.TransformModule to javafx.fxml;
    exports com.example.conveyer_.core.IStatisticsModule;
    opens com.example.conveyer_.core.IStatisticsModule to javafx.fxml;
    exports com.example.conveyer_.core.ObserverModule;
    opens com.example.conveyer_.core.ObserverModule to javafx.fxml;
    exports com.example.conveyer_.core.DisplayerModule;
    opens com.example.conveyer_.core.DisplayerModule to javafx.fxml;
}