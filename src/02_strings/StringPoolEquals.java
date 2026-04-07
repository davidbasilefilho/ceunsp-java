/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secoes do material teorico:
 *   Secao 7.1 — String Pool e new String()
 *   Secao 7.5 — == vs equals() e String Pool
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class StringPoolEquals {
    public static void main(String[] args) {
        System.out.println("=== String Pool, == e equals() ===");

        String a = "java";
        String b = "java";
        String c = new String("java");

        // == compara referência.
        System.out.println("a == b: " + (a == b));
        System.out.println("a == c: " + (a == c));

        // equals() compara conteúdo.
        System.out.println("a.equals(c): " + a.equals(c));
    }
}
