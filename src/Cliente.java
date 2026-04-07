public class Cliente {
    String nome; // Atributo para armazenar o nome
    int idade;   // Atributo para armazenar a idade

    // Construtor para inicializar o objeto
    Cliente(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // Retorna uma saudação com o nome em maiúsculas
    String getSaudacao() {
        return "Ola, " + nome.toUpperCase() + "! Idade: " + this.idade;
    }
}