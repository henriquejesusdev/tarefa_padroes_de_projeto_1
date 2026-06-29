package br.com.fabrica.carros;

public class MotorLuxo implements Motor {
    @Override
    public void fabricar() {
        System.out.println("Fabricando motor potente");
    }
}
