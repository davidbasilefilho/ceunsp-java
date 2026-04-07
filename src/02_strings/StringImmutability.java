/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico: Secao 7.2 — Imutabilidade de String
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class StringImmutability {
    public static void main(String[] args) {
        System.out.println("=== Imutabilidade de String ===");

        String palavra = "java";

        // Este método retorna uma nova String.
        // Como não armazenamos o resultado, a variável continua igual.
        palavra.toUpperCase();

        System.out.println("Valor após toUpperCase() sem reatribuição: " + palavra);
    }
}
