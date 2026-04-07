/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico: Secao 7.6 — StringBuilder: String imutavel vs StringBuilder mutavel
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class StringVsStringBuilder {
    public static void main(String[] args) {
        System.out.println("=== String vs StringBuilder ===");

        String s = "java";
        StringBuilder sb = new StringBuilder("java");

        // String não muda sem reatribuição.
        s.concat("!");

        // StringBuilder muda o próprio objeto.
        sb.append("!");

        System.out.println("String: " + s);
        System.out.println("StringBuilder: " + sb);
    }
}
