import java.util.Scanner;
public class EX15 {
    void main() {
        final double META_DIARIA = 2000.0;


        Scanner scanner = new Scanner(System.in);


        IO.println("Fale o quanto comeu: CALO ");
        double calorias = scanner.nextDouble();


        double comeu = (calorias / META_DIARIA) * 100;


        IO.println("Meta atingida: " + comeu + "%");

        if (calorias < META_DIARIA) {
            double faltou = META_DIARIA - calorias;
            IO.println("Meta não atingida.");
            IO.println("Faltou: CALO " + faltou);
        } else {
            double excedeu = calorias - META_DIARIA;
            IO.println("Meta superada!");
            IO.println("Valor excedente: CALO " + excedeu);
        }
    }
}
