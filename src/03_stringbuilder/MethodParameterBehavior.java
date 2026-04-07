/**
 * Semana da Aula: Semana 02 - Variaveis e Tipos de Dados
 * Professor.Mse: Anderson Henrique Rodrigues Ferreira
 * Disciplina: Programacao Orientada a Objetos em Java
 *
 * Secoes do material teorico:
 *   Secao 6.4 — Passagem de parametros: sempre por valor
 *   Secao 7.6 — Comportamento de String vs StringBuilder em metodos
 * Referencia: aula_02_variaveis_tipos_dados.html
 */

public class MethodParameterBehavior {
    public void modificar(String texto, StringBuilder construtor) {
        // Este retorno não é armazenado, então a String fora do método não muda.
        texto.concat("!!!");

        // Aqui o objeto StringBuilder é alterado.
        construtor.append("!!!");
    }

    public static void main(String[] args) {
        System.out.println("=== Comportamento de parâmetros em método ===");

        String texto = "roar";
        StringBuilder construtor = new StringBuilder("roar");

        MethodParameterBehavior exemplo = new MethodParameterBehavior();
        exemplo.modificar(texto, construtor);

        System.out.println("String após método: " + texto);
        System.out.println("StringBuilder após método: " + construtor);
    }
}
