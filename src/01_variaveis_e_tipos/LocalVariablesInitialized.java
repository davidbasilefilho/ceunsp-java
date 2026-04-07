/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secoes do material teorico:
 *   Secao 2 — Declaracao e Inicializacao de Variaveis
 *   Secao 4 — Variaveis locais nao tem valor padrao
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class LocalVariablesInitialized {
    public static void main(String[] args) {
        // Variáveis locais não recebem valor default automático.
        // Por isso, inicializamos todas antes do uso.
        int idade = 20;
        boolean aprovado = true;
        String nome = "Ana";

        System.out.println("=== Variáveis locais inicializadas ===");
        System.out.println("idade: " + idade);
        System.out.println("aprovado: " + aprovado);
        System.out.println("nome: " + nome);
    }
}
