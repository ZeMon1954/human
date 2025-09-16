module com.example.humanjavafxfrom {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;

    opens com.example.humanjavafxfrom to javafx.fxml;
    exports com.example.humanjavafxfrom;
}