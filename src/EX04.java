import java.util.Scanner;

public class EX04 {

    void main() {
        Scanner sc = new Scanner(System.in);
        IO.println("Quantos passos você deu?");

        int passo = sc.nextInt();
        int valor;
        if (passo >= 0 & passo <1000) {
            valor = (1000 - passo);
            IO.println("Ta indo bem" + valor + "faltam");
        } else if (passo >= 1000 & passo  <5000) {
            valor = (5000 - passo);
            IO.println("Muito bem");
        } else if (passo >=5000 & passo <10000) {
            valor = (10000- passo);
            IO.println("Ta quase"+ valor + "faltam");
        } else if (passo ==10000) {
            IO.println("Parabens por bater a meta");
        } else if (passo >=10000 & passo  <999999) {
            valor = (999999 - passo);
            IO.println("você ta se dedicando");
        }else
            IO.println("passos invalidos");



        }
    }


