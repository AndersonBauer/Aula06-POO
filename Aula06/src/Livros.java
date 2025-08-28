public class Livros {
    private String nomeDoLivro;
    private  int ano;
    private  String autor;

    public Livros(String nomeDoLivro) {
        this.nomeDoLivro = nomeDoLivro;
    }
    public  Livros(String nomeDoLivro, String autor){
        this.nomeDoLivro = nomeDoLivro;
        this.autor = autor;
    }

    @Override
    public String toString() {
        return "NomeDoLivro: " + nomeDoLivro + '\n' +
                "ano: " + ano + "\n" +
                "autor: " + autor + '\n';
    }

    public String getNomeDoLivro() {
        return nomeDoLivro;
    }

    public void setNomeDoLivro(String nomeDoLivro) {
        this.nomeDoLivro = nomeDoLivro;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

}
