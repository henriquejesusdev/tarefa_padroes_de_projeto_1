# Fabrica de Carros

Projeto feito em Java para demonstrar o padrao de projeto **Abstract Factory**.

Neste exemplo, existem dois tipos de fabrica:

- Fabrica de carro popular
- Fabrica de carro de luxo

Cada fabrica cria objetos da mesma familia. A fabrica popular cria um carro popular e um motor economico. A fabrica de luxo cria um carro de luxo e um motor potente.

## Padrao usado

O padrao **Abstract Factory** foi usado porque ele permite criar familias de objetos relacionados sem depender diretamente das classes concretas.

No projeto:

- `FabricaCarro` e a fabrica abstrata.
- `FabricaPopular` e `FabricaLuxo` sao as fabricas concretas.
- `Carro` e `Motor` sao os produtos abstratos.
- `CarroPopular`, `CarroLuxo`, `MotorPopular` e `MotorLuxo` sao os produtos concretos.

## Como executar

No terminal, dentro da pasta do projeto, compile com:

```bash
javac -d out src/main/java/br/com/fabrica/carros/*.java
```

Depois execute com:

```bash
java -cp out br.com.fabrica.carros.Main
```

O resultado esperado e:

```text
Montando carro popular
Fabricando motor economico
Montando carro de luxo
Fabricando motor potente
```
