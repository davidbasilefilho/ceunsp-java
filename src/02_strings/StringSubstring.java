/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico: Secao 7.3 — Metodos principais de String (substring)
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class StringSubstring {
    public static void main(String[] args) {
        System.out.println("=== substring() ===");

        String numeros = "012345678";

        // substring(inicio, fim): inclui o início e exclui o fim.
        System.out.println("substring(1, 3): " + numeros.substring(1, 3));

        // Quando início e fim são iguais, o resultado é String vazia.
        System.out.println("substring(7, 7): '" + numeros.substring(7, 7) + "'");

        // substring(inicio): vai do índice indicado até o final.
        System.out.println("substring(7): " + numeros.substring(7));
    }
}
