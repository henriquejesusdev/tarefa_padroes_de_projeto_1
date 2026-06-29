package br.com.fabrica.carros;

public class MotorPopular implements Motor {
    @Override
    public void fabricar() {
        System.out.println("Fabricando motor economico");
    }
}
