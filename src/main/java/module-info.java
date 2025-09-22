module giannoulis.demo1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;

    opens giannoulis.demo1 to javafx.fxml;
    exports giannoulis.demo1;
    exports giannoulis.demo1.EnumsPackage;
    opens giannoulis.demo1.EnumsPackage to javafx.fxml;
}