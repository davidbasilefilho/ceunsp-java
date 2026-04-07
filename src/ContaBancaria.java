public class ContaBancaria {
    // Atributos da conta
    int numero;		// - Tipo Prim
    Cliente titular;   // Guarda apenas uma referencia para objeto Cliente externo - Tipo Ref
    char tipo; 		// - Tipo Prim
    double saldo;	// - Tipo Prim
    boolean ativa;	// - Tipo Prim

    // Construtor padrão (saldo inicia em zero)
    ContaBancaria(int numero, Cliente titular, char tipo) {
        this.numero = numero;
        this.titular = titular;
        this.tipo = tipo;
        this.saldo = 0.0;
        this.ativa = true;
    }

    // Construtor com depósito inicial
    ContaBancaria(int numero, Cliente titular, char tipo, double saldoInicial) {
        this.numero = numero;
        this.titular = titular;
        this.tipo = tipo;
        this.saldo = saldoInicial;
        this.ativa = true;
    }

    // Adiciona valor ao saldo se for positivo
    void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Deposito de R$ " + valor + " realizado. Novo saldo: R$ " + saldo);
        } else {
            System.out.println("Valor de deposito invalido: " + valor);
        }
    }

    // Realiza saque se houver saldo e a conta estiver ativa
    boolean sacar(double valor) {
        if (ativa && saldo >= valor) {
            saldo -= valor;
            System.out.println("Saque de R$ " + valor + " aprovado. Novo saldo: R$ " + saldo);
            return true;
        }
        // Tratamento de erros de saque
        if (!ativa) {
            System.out.println("Saque de R$ " + valor + " NEGADO - conta inativa");
        } else {
            System.out.println("Saque de R$ " + valor + " NEGADO - saldo insuficiente");
        }
        return false;
    }

    // Deduz taxa do saldo baseada no tipo de conta
    double aplicarTaxa() {
        double percentual;
        switch (tipo) {
            case 'C': percentual = 0.02; break;  // 2% Corrente
            case 'P': percentual = 0.005; break; // 0,5% Poupança
            case 'I': percentual = 0.0; break;   // Isento
            default:  percentual = 0.0;
        }

        double taxa = saldo * percentual;
        saldo -= taxa;
        return taxa;
    }

    // Converte o caractere do tipo em texto legível
    String getTipo() {
        switch (tipo) {
            case 'C': return "Corrente";
            case 'P': return "Poupanca";
            case 'I': return "Investimento";
            default:  return "Desconhecido";
        }
    }

    // Retorna o estado atual da conta
    String getStatus() {
        if (ativa) {
            return "ATIVA";
        } else {
            return "INATIVA";
        }
    }

    // Monta uma string formatada com os dados da conta
    String gerarExtrato() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== EXTRATO ===\n");
        sb.append("Conta:    ").append(numero).append("\n");
        sb.append("Titular:  ").append(titular.nome).append("\n");
        sb.append("Tipo:     ").append(getTipo()).append("\n");
        sb.append("Status:   ").append(getStatus()).append("\n");
        sb.append("Saldo:    R$ ").append(saldo).append("\n");
        sb.append("===============");
        return sb.toString();
    }
}