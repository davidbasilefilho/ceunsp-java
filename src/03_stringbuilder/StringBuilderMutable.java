/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico: Secao 7.6 — StringBuilder: alternativa mutavel
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class StringBuilderMutable {
    public static void main(String[] args) {
        System.out.println("=== Mutabilidade de StringBuilder ===");

        StringBuilder sb = new StringBuilder("java");

        // append() altera o próprio objeto.
        sb.append(" SE");

        System.out.println("Resultado após append(): " + sb);
    }
}
