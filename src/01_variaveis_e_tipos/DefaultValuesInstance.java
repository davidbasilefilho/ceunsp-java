/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico: Secao 4 — Categorias e Valores Padrao (Default Initialization)
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class DefaultValuesInstance {
    // Atributos de instância recebem valores padrão automaticamente.
    // Como não atribuímos valores aqui, o Java aplicará os defaults.
    String texto;
    boolean ativo;
    int quantidade;
    double preco;

    public static void main(String[] args) {
        // Criamos um objeto para observar os valores iniciais dos atributos.
        DefaultValuesInstance exemplo = new DefaultValuesInstance();

        System.out.println("=== Valores default de variáveis de instância ===");
        System.out.println("texto: " + exemplo.texto);       // null
        System.out.println("ativo: " + exemplo.ativo);       // false
        System.out.println("quantidade: " + exemplo.quantidade); // 0
        System.out.println("preco: " + exemplo.preco);       // 0.0
    }
}
