package br.com.fabrica.carros;

public class Main {

    public static void main(String[] args) {

        FactoryCarro factory = new FactoryCarro();

        FabricaCarro fabricaPopular = factory.criarFabrica("popular");
        Carro carroPopular = fabricaPopular.criarCarro();
        Motor motorPopular = fabricaPopular.criarMotor();

        carroPopular.montar();
        motorPopular.fabricar();

        FabricaCarro fabricaLuxo = factory.criarFabrica("luxo");
        Carro carroLuxo = fabricaLuxo.criarCarro();
        Motor motorLuxo = fabricaLuxo.criarMotor();

        carroLuxo.montar();
        motorLuxo.fabricar();
    }
}
