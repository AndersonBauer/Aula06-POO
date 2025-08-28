public abstract class Animal {
    String nome;
    String especie;


    public abstract void emitirSom();

    public void dormir(){
        System.out.println(this.nome + " está dormindo.");
    }
}
