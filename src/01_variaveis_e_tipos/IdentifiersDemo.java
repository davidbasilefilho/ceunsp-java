/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico: Secao 1 — Nome da Variavel: Identificadores (Identifiers)
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class IdentifiersDemo {
    public static void main(String[] args) {
        System.out.println("=== Identificadores validos em Java ===");

        // Identificadores VALIDOS
        int count = 1;
        double _value = 2.0;
        boolean isActive = true;
        String $name = "Java";   // $ e valido, mas incomum por convencao

        System.out.println("count:    " + count);
        System.out.println("_value:   " + _value);
        System.out.println("isActive: " + isActive);
        System.out.println("$name:    " + $name);

        // Identificadores INVALIDOS (comentados — nao compilam)
        // int 1count = 0;       // ERRO: comeca com digito
        // double my-value = 0;  // ERRO: hifen nao e permitido
        // String class = "x";   // ERRO: palavra reservada
        // boolean true = false; // ERRO: palavra reservada (literal boolean)

        System.out.println("\nRegra: identificadores iniciam com letra, _ ou $");
        System.out.println("Convencao: variaveis em camelCase (minhaVariavel)");
        System.out.println("Convencao: classes em PascalCase (MinhaClasse)");
        System.out.println("Convencao: constantes em UPPER_SNAKE_CASE (MAX_VALUE)");
    }
}
