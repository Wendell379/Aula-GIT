import java.util.Scanner;

public class EX05 {
    void main() {
        Scanner sc = new Scanner(System.in);
        IO.println("Quanto eu guardei?");
        int dinheiro = sc.nextInt();
        int valor;
        if (dinheiro >= 0 & dinheiro <100) {
            valor = (100 - dinheiro);
            IO.println("falta ainda" + valor + "faltam");
        } else if (dinheiro >= 100 & dinheiro  <250) {
            valor = (250 - dinheiro);
            IO.println("Ta mais perto");
        } else if (dinheiro >=250 & dinheiro <400) {
            valor = (400- dinheiro);
            IO.println("Ta quase conseguindo"+ valor + "faltam");
        } else if (dinheiro >=400 & dinheiro <500) {
            IO.println("Parabens por conseguir guardar o dinheiro");
        } else if (dinheiro >=500 & dinheiro  <10000) {
            valor = (10000 - dinheiro);
            IO.println("muito bem, consegui passar da meta");
        }else
            IO.println("dinheiro invalido");



    }
}

