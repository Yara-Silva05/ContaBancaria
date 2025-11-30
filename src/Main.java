import entidades.ContaBancaria;
import excecoes.SaldoInsuficienteException;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        ContaBancaria conta1 = new ContaBancaria();
        conta1.depositar(1000.0);

        try {
            conta1.sacar(525.0);

        } catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Saldo final: " + String.format("%.2f", conta1.getSaldo()));
    }
}
