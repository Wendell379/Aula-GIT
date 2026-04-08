import java.util.Scanner;
public class EX21 {
    void main() {
        Scanner scanner = new Scanner(System.in);

        IO.println("Digite o valor da compra:");


        double valorCompra = scanner.nextDouble();
        double desconto = 0.0;
        double valorFinal = 0.0;


        if (valorCompra <= 50) {
            desconto = 0.0;
        } else if (valorCompra > 50 && valorCompra <= 200) {
            desconto = valorCompra * 0.10; // 10%
        } else {
            desconto = valorCompra * 0.20; // 20%
        }
        valorFinal = valorCompra - desconto;
        IO.println("Valor original: R$ " + valorCompra);
        IO.println("Desconto aplicado: R$ " + desconto);
        IO.println("Valor final: R$ " + valorFinal);
    }
}
