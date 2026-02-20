module com.sonivega.totitosv {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires javafx.graphics;

    opens com.sonivega.totitosv to javafx.fxml;
    exports com.sonivega.totitosv;
}