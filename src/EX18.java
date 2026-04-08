import java.util.Scanner;
public class EX18 {
    void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Pontuação ");
        System.out.println("Digite a pontuação atual do jogador (0-100):");

        if (scanner.hasNextInt()) {
            int pontuação = scanner.nextInt();

            if (pontuação < 50) {
                IO.println("Ruim");
            } else if (pontuação <= 100) {
                IO.println("Médio");
            } else {
                IO.println("Pro");
            }
        } else {
            IO.println("Por favor, digite um número inteiro válido.");
        }
    }
}

