/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico: Secao 6.3 — O valor especial null
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class NullReference {
    public static void main(String[] args) {
        System.out.println("=== null em variaveis de referencia ===");

        // null e o valor padrao de qualquer referencia nao inicializada
        String nome = null;
        System.out.println("nome: " + nome);  // imprime: null

        // Verificacao segura antes de chamar metodo
        if (nome != null) {
            System.out.println("Comprimento: " + nome.length());
        } else {
            System.out.println("nome e null — nao e seguro chamar metodos.");
        }

        // Chamada direta em referencia null → NullPointerException em execucao
        // System.out.println(nome.length()); // ERRO em runtime

        // Primitivos NAO aceitam null (erro de compilacao)
        // int x = null; // ERRO de compilacao

        System.out.println("\nAtribuindo valor e chamando metodo com seguranca:");
        nome = "Java";
        System.out.println("Comprimento apos atribuicao: " + nome.length());
    }
}
