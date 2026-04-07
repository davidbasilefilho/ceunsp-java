/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico: Secao 7.4 — Concatenacao com + e regras de tipo
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class StringConcatenation {
    public static void main(String[] args) {
        System.out.println("=== Concatenação com String ===");

        int x = 1;
        int y = 2;

        // Aqui a soma ocorre antes da String aparecer.
        System.out.println("x + y + \"3\" = " + (x + y + "3"));

        // Aqui a String aparece primeiro.
        // A partir daí, os próximos valores são concatenados como texto.
        System.out.println("\"1\" + x + y = " + ("1" + x + y));

        // Exemplo com espaço para deixar a leitura mais clara.
        System.out.println("Frase formada: " + x + " " + y);
    }
}
