public class ContaCorrente extends Conta implements Tributavel {


    public ContaCorrente(int numero, int agencia, double saldoInicial) {
        super(numero, agencia, saldoInicial);
    }

    @Override
    public void sacar(double valor) {
        double taxaOperacao = 0.50;
        double valorTotalSaque = valor + taxaOperacao;

        if (valor > 0 && this.getSaldo() >= valorTotalSaque) {
            this.setSaldo(this.getSaldo() - valorTotalSaque);
            System.out.println("Saque de R$" + valor + " + R$" + taxaOperacao + " (taxa) realizado. Saldo atual: R$" + this.getSaldo());
        } else {
            System.out.println("Saque de R$" + valor + " falhou. Saldo (R$" + this.getSaldo() + ") insuficiente para valor + taxa.");
        }
    }

    @Override
    public double getValorImposto() {
        return this.getSaldo() * 0.01;
    }
}