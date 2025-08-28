public class Filme {
    private String titulo;
    private String diretor;
    private int duracao;

    public Filme(){}

    public  Filme(String titulo, String diretor, int duracao){
        this.diretor = diretor;
        this.duracao = duracao;
        this.titulo = titulo;
    }

    @Override
    public String toString() {
        return "titulo: " + titulo + '\n' +
                "diretor: " + diretor + '\n' +
                "duracao: " + duracao;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }
}
