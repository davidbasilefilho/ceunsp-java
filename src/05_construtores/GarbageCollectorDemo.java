/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secao do material teorico: Secao 11 — Aprofundamento: Garbage Collector (GC)
 *   Secao 11.1 — Elegibilidade: objeto perde todas as referencias → elegivel para GC
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class GarbageCollectorDemo {
    public static void main(String[] args) {
        System.out.println("=== Garbage Collector (GC) ===");

        // Objeto criado no Heap; "obj" na Stack aponta para ele
        StringBuilder obj = new StringBuilder("dados");
        System.out.println("obj criado: " + obj);

        // Ao atribuir null, nenhuma variavel aponta mais para o objeto → elegivel para GC
        obj = null;
        System.out.println("obj = null: objeto no Heap sem referencia (elegivel para GC)");

        // Exemplo 2: reatribuicao torna o objeto anterior elegivel
        String a = new String("primeiro");
        String b = new String("segundo");
        a = b;   // "primeiro" perdeu sua unica referencia → elegivel para GC
        System.out.println("a agora aponta para: " + a);

        // System.gc() e apenas uma SUGESTAO — a JVM pode ignorar
        // System.gc();   // nao garante execucao imediata do coletor

        // finalize() esta obsoleto (depreciado desde Java 9) — nao usar em codigo novo
        // @Override protected void finalize() { }   // DEPRECADO — evitar

        System.out.println("\nRegra: o GC libera objetos sem referencia — voce nao controla quando.");
    }
}
