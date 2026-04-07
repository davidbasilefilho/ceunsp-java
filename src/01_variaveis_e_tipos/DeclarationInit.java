/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico: Secao 2 — Criacao da Variavel: Declaracao e Inicializacao
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class DeclarationInit {
    // Atributo de instancia: declarado aqui, recebe default automaticamente (Secao 4)
    int totalAlunos;

    public static void main(String[] args) {
        System.out.println("=== Declaracao e Inicializacao de Variaveis ===");

        // Declaracao separada da inicializacao
        int faltas;       // declaracao (sem valor)
        faltas = 0;       // inicializacao

        // Declaracao + inicializacao na mesma linha
        int notaFinal = 7;

        // Atribuicao posterior (modifica o valor)
        notaFinal = notaFinal + 1;

        System.out.println("faltas:                              " + faltas);
        System.out.println("notaFinal apos atribuicao posterior: " + notaFinal);

        // Variavel local SEM inicializacao nao pode ser usada (erro de compilacao)
        // int semValor;
        // System.out.println(semValor); // ERRO: variable semValor might not have been initialized
    }
}
