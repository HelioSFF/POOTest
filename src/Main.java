public class Main {


    public static void CalculadorDeImpostos(Tributavel t) {
        double imposto = t.getValorImposto();
        System.out.println("\n--- Calculador de Impostos ---");
        if (t instanceof ContaCorrente) {
            System.out.println("Conta Corrente (Agência: " + ((Conta) t).getAgencia() + ")");
        } else {
            System.out.println("Objeto Tributável desconhecido");
        }
        System.out.printf("Valor do Imposto a ser pago: R$%.2f\n", imposto);
        System.out.println("----------------------------\n");
    }

    public static void main(String[] args) {
        Cliente juca = new Cliente("Juca Silva", "123.456.789-00");

        ContaCorrente ccJuca = new ContaCorrente(1234, 1001, 2000.00);
        ContaPoupanca cpJuca = new ContaPoupanca(5678, 1001, 1000.00);

        juca.adicionarConta(ccJuca);
        juca.adicionarConta(cpJuca);

        System.out.println("Cliente " + juca.getNome() + " criado com sucesso.");
        System.out.println("==================================================");



        System.out.println("Operações na Conta Corrente:");
        ccJuca.sacar(100.00);

        System.out.println("\nOperações na Conta Poupança:");
        cpJuca.sacar(50.00);

        System.out.println("\nSimulação de Transferência CC -> CP:");
        ccJuca.transferir(cpJuca, 200.00);

        System.out.println("==================================================");

        CalculadorDeImpostos(ccJuca);


        System.out.println("Conta Poupança (ContaPoupanca) não é Tributável (isenção de impostos).");
    }
}