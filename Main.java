;

public class Main {
    public static void main(String[] args) {

        Banco p1 = new Banco();
        p1.saldo = 1000;
        p1.deposito(200);
        p1.saque(500);
        p1.verificarSaldo();
    }
}

