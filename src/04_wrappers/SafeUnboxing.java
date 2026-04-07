/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secoes do material teorico:
 *   Secao 8.3   — Autoboxing e Unboxing
 *   Secao 8.3.5 — Unboxing de null → NullPointerException
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

import java.util.ArrayList;
import java.util.List;

public class SafeUnboxing {
    public static void main(String[] args) {
        System.out.println("=== Unboxing seguro vs unboxing de null ===");

        // Caso 1: unboxing seguro — todos os valores sao inteiros validos
        List<Integer> idades = new ArrayList<>();
        idades.add(10);
        idades.add(20);
        idades.add(30);

        System.out.println("Unboxing seguro:");
        for (int idade : idades) {
            System.out.println("  Idade: " + idade);
        }

        // Caso 2: null → NullPointerException ao tentar unboxing (Secao 8.3.5)
        System.out.println("\nUnboxing de null (Integer → int com valor null):");
        Integer valorNulo = null;
        // int resultado = valorNulo; // compila, mas lanca NullPointerException em execucao

        // Para evitar: verificar antes de realizar o unboxing
        if (valorNulo != null) {
            int resultado = valorNulo;
            System.out.println("  Valor: " + resultado);
        } else {
            System.out.println("  Valor e null — unboxing ignorado com seguranca.");
        }
    }
}
