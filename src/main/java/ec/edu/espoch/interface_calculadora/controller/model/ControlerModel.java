package ec.edu.espoch.interface_calculadora.controller.model;

import ec.edu.espoch.interface_calculadora.controller.interfaces.CalculadoraController;
import ec.edu.espoch.interface_calculadora.model.access.InterCalculadora;
import ec.edu.espoch.interface_calculadora.model.data.Calculadoras;
import ec.edu.espoch.interface_calculadora.model.object.Calculadora;

public class ControlerModel {

    private final Calculadora calculadora;
    private final CalculadoraController calculadoraController;
    private final InterCalculadora metodosCalcu;

    public ControlerModel(CalculadoraController calculadoraController) {
        this.calculadoraController = calculadoraController;
        this.calculadora = new Calculadora();
        this.metodosCalcu = new Calculadoras();
    }

    public void sumar(double n1, double n2) {
        calculadora.setNumeroUno(n1);
        calculadora.setNumeroDos(n2);

        calculadoraController.mostrar(
                metodosCalcu.sumar(calculadora));
    }

    public void restar(double n1, double n2) {
        calculadora.setNumeroUno(n1);
        calculadora.setNumeroDos(n2);

        calculadoraController.mostrar(
                metodosCalcu.restar(calculadora));
    }

    public void multiplicar(double n1, double n2) {
        calculadora.setNumeroUno(n1);
        calculadora.setNumeroDos(n2);

        calculadoraController.mostrar(
                metodosCalcu.multiplicar(calculadora));
    }

    public void dividir(double n1, double n2) {
        try {
            calculadora.setNumeroUno(n1);
            calculadora.setNumeroDos(n2);
            calculadoraController.mostrar(
                    metodosCalcu.dividir(calculadora));
        } catch (ArithmeticException e) {
            calculadoraController.mostrarMensaje(e.getMessage());
        }
    }
}
