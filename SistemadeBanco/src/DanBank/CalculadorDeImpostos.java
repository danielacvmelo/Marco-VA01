package DanBank;

public class CalculadorDeImpostos {
    public void calcular(Tributavel t) {
        double valor = t.getValorImposto();
        System.out.println("Imposto calculado: R$ " + valor);
    }
}

