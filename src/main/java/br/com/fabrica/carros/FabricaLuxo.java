package br.com.fabrica.carros;

public class FabricaLuxo implements FabricaCarro {
    @Override
    public Carro criarCarro() {
        return new CarroLuxo();
    }

    @Override
    public Motor criarMotor() {
        return new MotorLuxo();
    }
}
