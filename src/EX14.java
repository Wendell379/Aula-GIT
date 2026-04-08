import java.util.Scanner;
public class EX14 {
    void main() {
        final double META_DIARIA = 5000.0;


        Scanner scanner = new Scanner(System.in);


        IO.println("Informe o valor total faturado no dia: R$ ");
        double faturamento = scanner.nextDouble();


        double percentual = (faturamento / META_DIARIA) * 100;


       IO.println("Meta atingida: " + percentual + "%");

        if (faturamento < META_DIARIA) {
            double faltou = META_DIARIA - faturamento;
            IO.println("Meta não atingida.");
            IO.println("Faltou: R$ " + faltou);
        } else {
            double excedeu = faturamento - META_DIARIA;
            IO.println("Meta atingida ou superada!");
            IO.println("Valor excedente: R$ " + excedeu);
        }
    }
    }