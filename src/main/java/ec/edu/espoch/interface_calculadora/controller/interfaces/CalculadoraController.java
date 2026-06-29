package ec.edu.espoch.interface_calculadora.controller.interfaces;

import ec.edu.espoch.interface_calculadora.controller.model.ControlerModel;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import java.text.DecimalFormat;

public class CalculadoraController {

    @FXML
    private TextField txtNumero1;

    @FXML
    private TextField txtNumero2;

    @FXML
    private Label lblResultado;

    private ControlerModel controlerModel;

    @FXML
    public void initialize() {
        controlerModel = new ControlerModel(this);
    }

    private double numero1() {
        return Double.parseDouble(txtNumero1.getText());
    }

    private double numero2() {
        return Double.parseDouble(txtNumero2.getText());
    }

    @FXML
    private void handleSumar() {
        try {
            controlerModel.sumar(numero1(), numero2());
        } catch (Exception e) {
            mostrarMensaje("Numeros CRDV");
        }
    }
    @FXML
    private void handleRestar() {
        try {
            controlerModel.restar(numero1(), numero2());
        } catch (Exception e) {
            mostrarMensaje("Numeros CRDV");
        }
    }

    @FXML
    private void handleMultiplicar() {
        try {
            controlerModel.multiplicar(numero1(), numero2());
        } catch (Exception e) {
            mostrarMensaje("Numeros CRDV");
        }
    }
    @FXML
    private void handleDividir() {

        try {
            controlerModel.dividir(numero1(), numero2());
        } catch (Exception e) {

            mostrarMensaje("Numeros CRDV");
        }
    }

    private final DecimalFormat formato = new DecimalFormat("#.####");

    public void mostrar(double resultado) {
    lblResultado.setText(formato.format(resultado));
    }

    public void mostrarMensaje(String mensaje) {
        lblResultado.setText(mensaje);
    }
}