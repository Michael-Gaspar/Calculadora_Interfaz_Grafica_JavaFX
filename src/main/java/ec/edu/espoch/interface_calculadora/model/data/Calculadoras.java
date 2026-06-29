package ec.edu.espoch.interface_calculadora.model.data;

import ec.edu.espoch.interface_calculadora.model.access.InterCalculadora;
import ec.edu.espoch.interface_calculadora.model.object.Calculadora;

public class Calculadoras implements InterCalculadora {

    @Override
    public double sumar(Calculadora calculadora) {
        return calculadora.getNumeroUno() + calculadora.getNumeroDos();
    }

    @Override
    public double restar(Calculadora calculadora) {
        return calculadora.getNumeroUno() - calculadora.getNumeroDos();
    }

    @Override
    public double multiplicar(Calculadora calculadora) {
        return calculadora.getNumeroUno() * calculadora.getNumeroDos();
    }

    @Override
    public double dividir(Calculadora calculadora) {
        if (calculadora.getNumeroDos() == 0) {
            throw new ArithmeticException("No se puede dividir para cero");
        }
        return calculadora.getNumeroUno() / calculadora.getNumeroDos();
    }
}
