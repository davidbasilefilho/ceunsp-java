/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico: Secao 7.3 — Metodos principais de String (visao geral)
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class StringMethodsOverview {
    public static void main(String[] args) {
        System.out.println("=== Visão geral de métodos de String ===");

        String texto = "  purr  ";

        System.out.println("Original: '" + texto + "'");
        System.out.println("trim(): '" + texto.trim() + "'");
        System.out.println("toUpperCase(): '" + texto.toUpperCase() + "'");
        System.out.println("substring(2, 4): '" + texto.substring(2, 4) + "'");

        // A String original continua igual,
        // pois os métodos retornam novos objetos.
        System.out.println("Original após chamadas: '" + texto + "'");
    }
}
