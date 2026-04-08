import java.util.Scanner;
public class EX06 {
    void main(){
        Scanner sc = new Scanner(System.in);
        IO.println("Quanto de internet que você tem: ");
        int internet = sc.nextInt();
        IO.println("Quanto você gastou: ");
        int gastou = sc.nextInt();
        double valor = (internet / gastou)*100;
        IO.println("O seu gasto é: "+valor+"%");


        if(valor <50.0){
            IO.println("Voce gastou pouco");
        }else if(valor >=50.0 & valor <100){
            IO.println("Voce gastou muito");
        }else
            IO.println("acabou a internet");
    }

}
