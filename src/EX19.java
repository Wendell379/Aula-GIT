import java.util.Scanner;
public class EX19 {
    void main() {
    Scanner scanner = new Scanner(System.in);

        IO.println("Quantas horas você dormiu hoje?");

    int horas = scanner.nextInt();
        if (horas < 5) {
            IO.println("Péssimo");

    } else if (horas >= 5 && horas <= 8) {
            IO.println("Ok");

    } else {
            IO.println("Excelente");
    }


}
}
