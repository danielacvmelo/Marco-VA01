package DanBank;

public class ContaCorrente extends Conta implements Tributavel {

    public ContaCorrente(int agencia, int numero, double saldoInicial) {
        super(agencia, numero, saldoInicial);
    }


    @Override
    public boolean sacar(double valor) {
        double valorComTaxa = valor + 0.10;
        return super.sacar(valorComTaxa);
    }


    @Override
    public double getValorImposto() {
        return this.saldo * 0.01;
    }
}
