/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico: Secao 6 — Tipos de Referencia (Reference Types)
 *   Secao 6.1 — Primitivo vs Referencia (Stack e Heap)
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class PrimitiveVsReference {
    public static void main(String[] args) {
        System.out.println("=== Primitivos vs referências ===");

        // Exemplo com tipo primitivo:
        // Ao copiar um primitivo, copiamos o valor.
        int a = 10;
        int b = a;
        b = 20;

        System.out.println("Primitivos:");
        System.out.println("a = " + a); // continua 10
        System.out.println("b = " + b); // agora 20

        // Exemplo com referência:
        // Aqui duas variáveis podem apontar para o mesmo objeto.
        StringBuilder texto1 = new StringBuilder("Java");
        StringBuilder texto2 = texto1;
        texto2.append(" Básico");

        System.out.println("\nReferências:");
        System.out.println("texto1 = " + texto1);
        System.out.println("texto2 = " + texto2);
    }
}
