package DanBank;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(int agencia, int numero, double saldoInicial) {
        super(agencia, numero, saldoInicial);
    }

    @Override
    public boolean sacar(double valor) {
        return super.sacar(valor);
    }
}
