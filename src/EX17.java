import java.util.Scanner;
public class EX17 {
    void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Classificador de Bateria ");
        System.out.println("Digite o percentual atual da bateria (0-100):");

        if (scanner.hasNextInt()) {
            int nivelBateria = scanner.nextInt();

            if (nivelBateria < 15) {
                IO.println("Crítico");
            } else if (nivelBateria <= 60) {
                IO.println("Normal");
            } else {
                IO.println("Alto");
            }
        } else {
            IO.println("Por favor, digite um número inteiro válido.");
        }
    }
}