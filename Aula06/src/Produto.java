public class Produto {
    String nome;
    double preco;
    int estoque;

    public Produto(String nome, double preco, int estoque){
        this.estoque = estoque;
        this.nome = nome;
        this.preco = preco;
    }

    public void vender(){
        estoque--;
    }
    public void vender(int quantidade){
        estoque = estoque - quantidade;
    }

    @Override
    public String   toString() {
        return "Estoque: " + estoque;
    }
}
