module ec.edu.espoch.interface_calculadora {

    requires javafx.controls;
    requires javafx.fxml;

    opens ec.edu.espoch.interface_calculadora to javafx.fxml;
    opens ec.edu.espoch.interface_calculadora.controller.interfaces to javafx.fxml;

    exports ec.edu.espoch.interface_calculadora;
}
