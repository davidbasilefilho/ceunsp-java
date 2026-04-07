/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secoes do material teorico:
 *   Secao 8.3   — Autoboxing e Unboxing
 *   Secao 8.3.3 — O que E e o que NAO E autoboxing
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

import java.util.ArrayList;
import java.util.List;

public class AutoboxingBasics {
    public static void main(String[] args) {
        System.out.println("=== Autoboxing: PRIMITIVO → WRAPPER (conversao implicita do compilador) ===");

        List<Integer> numeros = new ArrayList<>();

        // AUTOBOXING: int literal → Integer (compilador insere Integer.valueOf() implicitamente)
        numeros.add(5);  // autoboxing: int 5 → Integer
        numeros.add(6);  // autoboxing: int 6 → Integer
        numeros.add(7);  // autoboxing: int 7 → Integer

        // --- O que NAO e autoboxing ---
        // Integer x = Integer.valueOf(42);   // chamada explicita — sem autoboxing
        // Integer x = Integer.valueOf("42"); // String → Integer — sem autoboxing
        // int y = Integer.valueOf(5);        // Integer → int — isso e UNBOXING, nao autoboxing

        System.out.println("Valores na lista (com unboxing no for-each):");
        for (int numero : numeros) {  // unboxing: Integer → int
            System.out.println("  " + numero);
        }
    }
}
