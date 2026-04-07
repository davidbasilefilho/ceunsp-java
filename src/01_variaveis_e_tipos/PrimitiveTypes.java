/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico: Secao 5 — Tipos Primitivos (Primitive Types)
 *   Secao 5.1 — Literais numericos: decimal, hexadecimal, binario e underscore
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class PrimitiveTypes {
    public static void main(String[] args) {
        System.out.println("=== Os 8 tipos primitivos de Java ===");

        // Inteiros
        byte  b = 127;
        short s = 32_767;
        int   i = 2_147_483_647;   // underscore como separador visual (Java 7+)
        long  l = 9_000_000_000L;  // sufixo L obrigatorio para long fora do range de int

        // Ponto flutuante
        float  f = 3.14f;  // sufixo f obrigatorio para float
        double d = 3.14;   // double e o padrao para decimais

        // Logico e caractere
        boolean ativo = true;
        char    letra = 'A';

        System.out.println("byte:    " + b);
        System.out.println("short:   " + s);
        System.out.println("int:     " + i);
        System.out.println("long:    " + l);
        System.out.println("float:   " + f);
        System.out.println("double:  " + d);
        System.out.println("boolean: " + ativo);
        System.out.println("char:    " + letra);

        System.out.println("\n--- Literais: hexadecimal e binario ---");
        int hex = 0x1A;     // 26 em decimal
        int bin = 0b11010;  // 26 em decimal
        System.out.println("0x1A    = " + hex);
        System.out.println("0b11010 = " + bin);

        // Underscore INVALIDO (comentado — nao compila)
        // int x = _100;    // ERRO: inicio do numero
        // int y = 100_;    // ERRO: fim do numero
        // int z = 0_x1A;   // ERRO: entre prefixo e digitos
    }
}
