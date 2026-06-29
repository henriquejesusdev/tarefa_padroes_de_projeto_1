package br.com.fabrica.carros;

public class FactoryCarro {

    public FabricaCarro criarFabrica(String tipo) {

        if (tipo.equalsIgnoreCase("popular")) {
            return new FabricaPopular();
        }

        if (tipo.equalsIgnoreCase("luxo")) {
            return new FabricaLuxo();
        }

        throw new IllegalArgumentException("Tipo invalido: " + tipo);
    }
}
