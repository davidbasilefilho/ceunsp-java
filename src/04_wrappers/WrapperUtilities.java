/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico:
 *   Secao 8.5 — Quando usar primitivo vs wrapper
 *   Secao 8.6 — null em campos de instancia com wrapper
 *   Secao 8.7 — Utilitarios da classe wrapper
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class WrapperUtilities {
    public static void main(String[] args) {
        System.out.println("=== Utilitarios e caracteristicas das Wrapper Classes ===");

        // SECAO 8.7 — Constantes de faixa de valores
        System.out.println("\n--- Constantes MIN/MAX ---");
        System.out.println("Integer.MAX_VALUE: " + Integer.MAX_VALUE);  // 2147483647
        System.out.println("Integer.MIN_VALUE: " + Integer.MIN_VALUE);  // -2147483648
        System.out.println("Double.MAX_VALUE:  " + Double.MAX_VALUE);

        // SECAO 8.7 — compareTo(): retorna negativo, zero ou positivo
        System.out.println("\n--- compareTo() ---");
        Integer a = 10;
        Integer b = 20;
        System.out.println("a.compareTo(b): " + a.compareTo(b));   // -1 (a < b)
        System.out.println("b.compareTo(a): " + b.compareTo(a));   // 1  (b > a)
        System.out.println("a.compareTo(10): " + a.compareTo(10)); // 0  (iguais)

        // SECAO 8.7 — equals() compara conteudo, nao referencia
        System.out.println("\n--- equals() vs == ---");
        Integer p = 10;
        Integer q = 10;
        System.out.println("p.equals(q): " + p.equals(q)); // true — conteudo
        // ATENCAO: para valores fora de -128 a 127, == pode retornar false mesmo com mesmo valor
        Integer x = 200;
        Integer y = 200;
        System.out.println("x == y (200): " + (x == y));       // false (fora do cache)
        System.out.println("x.equals(y): " + x.equals(y));     // true  (conteudo)

        // SECAO 8.7 — Utilitarios de Character
        System.out.println("\n--- Character utilities ---");
        System.out.println("isDigit('5'):      " + Character.isDigit('5'));    // true
        System.out.println("isLetter('A'):     " + Character.isLetter('A'));   // true
        System.out.println("toUpperCase('a'): " + Character.toUpperCase('a')); // A

        // SECAO 8.6 — Wrapper aceita null; primitivo nao aceita (erro de compilacao)
        System.out.println("\n--- null em campos de instancia (Secao 8.6) ---");
        Integer idade = null;   // campo opcional: null = nao informado
        System.out.println("idade (nao informada): " + idade);
        // Se tentarmos fazer unboxing de null → NullPointerException em runtime
        // int semValor = idade;   // COMPILA, mas lanca NullPointerException ao executar
    }
}
