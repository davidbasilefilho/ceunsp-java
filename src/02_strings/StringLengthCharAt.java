/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico: Secao 7.3 — Metodos principais de String (length, charAt)
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class StringLengthCharAt {
    public static void main(String[] args) {
        System.out.println("=== length() e charAt() ===");

        String texto = "abcdef";

        System.out.println("Texto: " + texto);
        System.out.println("length(): " + texto.length());
        System.out.println("charAt(0): " + texto.charAt(0));
        System.out.println("charAt(3): " + texto.charAt(3));
        System.out.println("charAt(5): " + texto.charAt(5));
    }
}
