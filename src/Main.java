public class Main {
    public static void main(String[] args) {
        Cliente joelma = new Cliente("Joelma Calpyso", 48);
        Cliente renato  = new Cliente("Renato Gaucho",  60);

        ContaBancaria contaCorrente = new ContaBancaria(1234, joelma, 'C', 10500.0);
        ContaBancaria contaPoupanca = new ContaBancaria(5150, renato,  'P');

        System.out.println(joelma.getSaudacao());
        System.out.println(renato.getSaudacao());

        System.out.println("\n--- Array de Aportes (Semana 04) ---");

        double[] aportes = { 500.0, 300.0, 200.0 };

        System.out.println("Numero de aportes : " + aportes.length); // 3
        System.out.println("Aporte[0]         : R$ " + aportes[0]); // 500.0
        System.out.println("Aporte[1]         : R$ " + aportes[1]); // 300.0
        System.out.println("Aporte[2]         : R$ " + aportes[2]); // 200.0

        System.out.println("\n--- Depositos da conta corrente (Joelma) ---");
        contaCorrente.depositar(aportes[0]); // 10500 + 500 = 11000
        contaCorrente.depositar(aportes[1]); // 11000 + 300 = 11300
        contaCorrente.depositar(aportes[2]); // 11300 + 200 + 11500

        System.out.println("\n--- Array de Tipos de Conta (Semana 04) ---");

        String[] tipos = { "Corrente", "Poupanca", "Investimento" };

        System.out.println("Tipos disponíveis : " + tipos.length); // 3
        System.out.println("tipos[0]          : " + tipos[0]);     // Corrente
        System.out.println("tipos[1]          : " + tipos[1]);     // Poupanca
        System.out.println("tipos[2]          : " + tipos[2]);     // Investimento

        System.out.println("\n--- Operacoes na Conta Poupanca (Renato) ---");

        contaPoupanca.depositar(5000.0);;
        contaPoupanca.sacar(500.0);

        double taxaC = contaCorrente.aplicarTaxa();
        double taxaP = contaPoupanca.aplicarTaxa();

        System.out.println("Taxa cobrada (Corrente): R$" + taxaC);
        System.out.println("Taxa cobrada (Poupanca): R$" + taxaP);

        System.out.println("\n" + contaCorrente.gerarExtrato());
        System.out.println("\n" + contaPoupanca.gerarExtrato());
    }
}