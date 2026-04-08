import java.util.Scanner;

public class EX16 {
    void main() {
        final double META_DIARIA = 240.0;


        Scanner scanner = new Scanner(System.in);


        IO.println("Fale o quanto você mexeu no celular: ");
        double celular = scanner.nextDouble();


        double mexeu = (celular / META_DIARIA) * 100;


        IO.println("quanto mexeu: " + mexeu + "%");

        if (celular < META_DIARIA) {
            IO.println("Meta não atingida.");
        } else {
            double excedeu = celular - META_DIARIA;
            IO.println("TA MUITO VICIADO");
            IO.println("Valor excedente: " + excedeu);
        }
    }
}
