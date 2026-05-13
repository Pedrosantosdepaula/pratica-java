public class Banco {
    int saldo;
    String idConta;

    public void saque(int valorDoSaque){
        saldo = saldo - valorDoSaque;
        System.out.println("saque realizado");
    }
    public void deposito(int valorDoDeposito){
        saldo = saldo + valorDoDeposito;
        System.out.println("deposito concluido");
    }
    public void verificarSaldo(){
        System.out.println("seu saldo = "+ saldo);
    }

}