package net.salesianos;

public class CocheCombustion extends Vehiculo {

    protected boolean motorEncendido;
    protected int litrosCombustible;

    public CocheCombustion(String color, int puertas, int ruedas,
                           String modelo, String matricula, int litrosCombustible) {
        super(color, puertas, ruedas, modelo, matricula);
        this.litrosCombustible = litrosCombustible;
        this.motorEncendido = false;
    }

    @Override
    public void arrancar() {
        if (litrosCombustible <= 0) {
            System.out.println("No hay combustible. No se puede arrancar.");
            return;
        }
        motorEncendido = true;
        litrosCombustible--;
        System.out.println("Motor arrancado. Combustible restante: " + litrosCombustible);
    }

    @Override
    public void pararMotor() {
        motorEncendido = false;
        System.out.println("Motor apagado.");
    }

    @Override
    public void mover() {
        if (!motorEncendido) {
            System.out.println("No puedes mover el coche sin arrancarlo.");
            return;
        }
        if (litrosCombustible <= 0) {
            System.out.println("No queda combustible. El motor se apaga.");
            motorEncendido = false;
            return;
        }
        litrosCombustible--;
        System.out.println("El coche se mueve. Combustible restante: " + litrosCombustible);
    }
}
