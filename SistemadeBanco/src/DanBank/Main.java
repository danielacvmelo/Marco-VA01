package DanBank;

public class Main {
    public static void main(String[] args) {

        Cliente cliente1 = new Cliente("Joaquim Melo", "012.013.014-01");

        ContaCorrente cc = new ContaCorrente(123, 58965, 7000.0);
        ContaPoupanca cp = new ContaPoupanca(456, 78569, 3000.0);

        cliente1.adicionarConta(cc);
        cliente1.adicionarConta(cp);

        System.out.println("~*~ Bem vindo ao Banco DanBank ~*~");
        System.out.println("\nOlá " + cliente1.getNome());
        System.out.println("\n=> Saldo inicial da Conta Corrente: " + cc.getSaldo());
        System.out.println("=> Saldo inicial da Conta Poupança: " + cp.getSaldo());

        cc.depositar(200);
        System.out.println("=> Saldo após o depósito na Conta Corrente: " + cc.getSaldo());

        cc.sacar(100);
        System.out.println("=> Saldo após o saque na Conta Corrente (taxa inclusa): " + cc.getSaldo());

        cc.transferir(150, cp);
        System.out.println("=> Saldo após a transferência da Conta Corrente para a Conta Poupança: " + cc.getSaldo());
        System.out.println("=> Saldo da Conta Corrente: " + cc.getSaldo());
        System.out.println("=> Saldo da Conta Poupança: " + cp.getSaldo());

        System.out.println("\n=> Impostos:");
        CalculadorDeImpostos calc = new CalculadorDeImpostos();
        calc.calcular(cc);

        System.out.println("\n=> Resumo final do cliente " + cliente1.getNome());
        System.out.println("Quantidade de contas: " + cliente1.getContas().size());
    }
}

