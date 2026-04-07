/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico: Secao 10 — Construtores e Ordem de Inicializacao
 *   Secao 10.1 — Regras de construtores
 *   Secao 10.2 — Ordem de inicializacao: static → instancia → construtor
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class ConstructorOrder {

    // SECAO 10.2 — bloco static: executado UMA vez, quando a classe e carregada
    static {
        System.out.println("1) bloco static");
    }

    // SECAO 10.2 — bloco de instancia: executado a cada new, ANTES do construtor
    {
        System.out.println("2) bloco de instancia");
    }

    // SECAO 10.1 — construtor valido: mesmo nome da classe, SEM tipo de retorno
    public ConstructorOrder() {
        System.out.println("3) construtor");
    }

    // SECAO 10.1 — NAO e construtor: tem tipo de retorno (void) — e metodo comum
    // public void ConstructorOrder() { }   // INVALIDO como construtor

    public static void main(String[] args) {
        System.out.println("=== Construtores e Ordem de Inicializacao ===");
        System.out.println("\n--- Criando obj1: ---");
        ConstructorOrder obj1 = new ConstructorOrder();
        // Saida: 1) bloco static, 2) bloco de instancia, 3) construtor

        System.out.println("\n--- Criando obj2 (bloco static NAO repete): ---");
        ConstructorOrder obj2 = new ConstructorOrder();
        // Saida: 2) bloco de instancia, 3) construtor
        // Regra: bloco static executa apenas uma vez por carregamento da classe
    }
}
