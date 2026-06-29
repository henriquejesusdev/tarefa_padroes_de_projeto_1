package br.com.fabrica.carros;

public class FabricaPopular implements FabricaCarro {
    @Override
    public Carro criarCarro() {
        return new CarroPopular();
    }

    @Override
    public Motor criarMotor() {
        return new MotorPopular();
    }
}
