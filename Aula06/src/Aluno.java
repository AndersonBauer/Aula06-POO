public class Aluno {
    String nome;
    String matricula;
    String curso;

    public Aluno(String nome, String matricula, String curso){
        this.matricula = matricula;
        this.nome = nome;
        this.curso = curso;
    }

    @Override
    public String toString() {
        return "Nome do Aluno: " + nome + '\n' +
                "matricula: " + matricula + '\n' +
                "curso: " + curso;
    }
}
