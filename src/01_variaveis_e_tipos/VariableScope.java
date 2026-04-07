/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico: Secao 3 — Onde a Variavel Existe (Variable Scope)
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class VariableScope {
    public static void main(String[] args) {
        // Esta variável foi declarada no método principal.
        // Por isso, ela pode ser usada em todo o restante do método.
        String mensagem = "Escopo do método";

        System.out.println("=== Escopo de variáveis ===");
        System.out.println(mensagem);

        if (true) {
            // Esta variável existe apenas dentro deste bloco if.
            String dentroDoIf = "Variável visível apenas dentro do if";
            System.out.println(dentroDoIf);
        }

        // Note que não usamos a variável dentroDoIf aqui fora,
        // pois ela pertence somente ao bloco do if.
        System.out.println("A variável 'mensagem' continua visível aqui: " + mensagem);
    }
}
