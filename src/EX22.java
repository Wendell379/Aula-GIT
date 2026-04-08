import java.util.Scanner;
public class EX22 {
    void main(){
        Scanner scanner = new Scanner(System.in);

        IO.println("Digite o valor da suaComisão:");


        double valorComissão = scanner.nextDouble();
        double desconto = 0.0;
        double valorFinal = 0.0;

            if (valorComissão <=1000) {
                desconto = 0.03;
        } else if (valorComissão > 1000 && valorComissão <= 5000) {
            desconto = valorComissão * 0.07; // 10%
        } else {
            desconto = valorComissão * 0.12; // 20%
        }
        valorFinal = valorComissão - desconto;
        IO.println("Valor original: R$ " + valorComissão);
        IO.println("Desconto aplicado: R$ " + desconto);
        IO.println("Valor final: R$ " + valorFinal);
    }
}
