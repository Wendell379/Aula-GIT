import java.util.Scanner;
public class EX20 {
    void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor total da compra: R$");
        double valorCompra = scanner.nextDouble();

        double porcentagem = 0;
        double valorCashback = 0;

        if (valorCompra <= 100) {
            porcentagem = 0.02; // 2%
        } else if (valorCompra > 100 && valorCompra <= 500) {
            porcentagem = 0.05; // 5%
        } else {
            porcentagem = 0.10; // 10%
        }
        valorCashback = valorCompra * porcentagem;

        IO.println("--- Resumo do Cashback ---");
        IO.println("Valor da compra: R$ " + valorCompra);
        IO.println("Percentual aplicado: " + (int)(porcentagem * 100) + "%");
        IO.println("Valor a receber de volta: R$ " + valorCashback);

    }
}
