import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        //1
            System.out.println("Digite o nome do livro: ");
            String nomeLivro = scan.nextLine();
            Livros livro1 = new Livros(nomeLivro);
            Livros livro2 = new Livros("ChuChu", "Joãozinho Gameplay");
            System.out.println(livro2);
            System.out.println(livro1);


        //2
            System.out.println("Digite o nome do animal: ");
            String nomeAnimal = scan.nextLine();
            System.out.println("Digite a especie do animal: ");
            String especieDoAnimal = scan.nextLine();
            Cachorro cachorro = new Cachorro();
            Gato gato = new Gato();

            ArrayList<Animal> bolsaDeAnimais = new ArrayList<>();
            bolsaDeAnimais.add(cachorro);
            bolsaDeAnimais.add(gato);

            for(Animal animal : bolsaDeAnimais){
                animal.emitirSom();
            }

        //3

          Aluno aluno = new Aluno("Anderson", "000-1", "ADS");
          System.out.println(aluno);

        //4

            Produto produto = new Produto("Café", 32.95, 100);
            System.out.println(produto);

            produto.vender();
            System.out.println(produto);

            produto.vender(10);
            System.out.println(produto);

        //5

            Filme filme = new Filme();
            Filme filme2 = new Filme("A Hora Do Rush", "jack", 160);

            filme.setTitulo("A Hora Do Rush 2");
            filme.setDiretor("JACK");
            filme.setDuracao(190);
            System.out.println(filme);
            System.out.println(filme2);

        //6

            Circulo circulo = new Circulo(2);
            System.out.println(circulo.CalcularArea());

            Retangulo retangulo = new Retangulo(2.5,1.5);
            System.out.println(retangulo.CalcularArea());
        //7

            ArrayList<IPagamento> pagamentos = new ArrayList<>();
            pagamentos.add(new Pix());
            pagamentos.add(new CartaoDeCredito());

            for (IPagamento pagamento : pagamentos){
                pagamento.processar(1.5);
            }
    }
}