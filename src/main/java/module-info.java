module me.vehbi.countrybattles {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires org.json;
    requires java.desktop;

    opens me.vehbi.countrybattles to javafx.fxml;
    exports me.vehbi.countrybattles;
}