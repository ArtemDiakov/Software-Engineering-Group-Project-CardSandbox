module uk.ac.aber.dcs {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens uk.ac.aber.dcs.gp16.System to javafx.fxml;
    opens uk.ac.aber.dcs.gp16.UI to javafx.fxml;

    exports uk.ac.aber.dcs.gp16.System;
    exports uk.ac.aber.dcs.gp16.UI;
}