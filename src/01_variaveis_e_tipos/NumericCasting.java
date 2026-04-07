/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico: Secao 9 — Conversao de Tipos: Casting Numerico
 *   Widening (ampliacao): automatico
 *   Narrowing (reducao): exige cast explicito — trunca, nao arredonda
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class NumericCasting {
    public static void main(String[] args) {
        System.out.println("=== Casting numerico: widening e narrowing ===");

        // WIDENING (ampliacao): automatico, sem risco
        // Hierarquia: byte → short → int → long → float → double
        int    i = 100;
        long   l = i;   // int → long: automatico
        double d = i;   // int → double: automatico

        System.out.println("Widening int → long:   " + l);
        System.out.println("Widening int → double: " + d);

        System.out.println("\n--- Narrowing (reducao): cast explicito obrigatorio ---");

        // NARROWING: trunca a parte decimal — NAO arredonda
        double leitura  = 9.87;
        int    truncado = (int) leitura;
        System.out.println("double 9.87 → (int): " + truncado);  // 9, nao 10

        // Overflow silencioso ao fazer narrowing alem da faixa
        long grande = 10_000_000_000L;
        int  errado = (int) grande;   // resultado incoerente — sem excecao em runtime
        System.out.println("long 10_000_000_000 → (int): " + errado + "  (overflow!)");

        // Para arredondar em vez de truncar: use Math.round()
        long arredondado = Math.round(9.87);
        System.out.println("Math.round(9.87): " + arredondado);  // 10
    }
}
