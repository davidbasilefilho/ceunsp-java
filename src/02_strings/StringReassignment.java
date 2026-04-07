/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico: Secao 7.2 — Imutabilidade de String (reatribuicao)
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class StringReassignment {
    public static void main(String[] args) {
        System.out.println("=== Reatribuição de String ===");

        String palavra = "java";

        // Agora armazenamos o retorno do método.
        // Assim, a variável passa a apontar para a nova String.
        palavra = palavra.toUpperCase();

        System.out.println("Valor após reatribuição: " + palavra);
    }
}
