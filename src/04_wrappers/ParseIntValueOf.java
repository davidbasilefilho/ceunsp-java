/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico: Secao 8.3a — parseInt() vs valueOf(): entendendo a diferenca
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class ParseIntValueOf {
    public static void main(String[] args) {
        System.out.println("=== parseInt() vs valueOf() ===");

        int numeroPrimitivo = Integer.parseInt("5");
        Integer numeroObjeto = Integer.valueOf("6");

        System.out.println("parseInt retorna int: " + numeroPrimitivo);
        System.out.println("valueOf retorna Integer: " + numeroObjeto);
    }
}
