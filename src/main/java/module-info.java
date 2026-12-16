module cl.duoc.pictomart {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;
    requires java.desktop;
    requires mysql.connector.j;

    opens cl.duoc.pictomart to javafx.fxml;
    exports cl.duoc.pictomart;

    opens cl.duoc.pictomart.controller to javafx.fxml;
    exports cl.duoc.pictomart.controller;

    opens cl.duoc.pictomart.model to javafx.fxml;
    exports cl.duoc.pictomart.model;
}