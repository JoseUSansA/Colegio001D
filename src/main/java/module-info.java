module cl.duoc.colegio {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires java.sql;

    opens cl.duoc.colegio to javafx.fxml;
    exports cl.duoc.colegio;
    exports cl.duoc.colegio.controller;
    opens cl.duoc.colegio.controller to javafx.fxml;

    opens cl.duoc.colegio.model to javafx.fxml;
    exports cl.duoc.colegio.model;
}