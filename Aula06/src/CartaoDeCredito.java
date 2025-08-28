public class CartaoDeCredito implements IPagamento {

    @Override
    public void processar(double valor) {
        System.out.println("Pagamento de " + valor + " realizado com Cartão de Crédito!");
    }
}
