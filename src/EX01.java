import java.util.Scanner;

public class EX01 {
    void main() {
        Scanner sc =new Scanner(System.in);
        IO.println("digite seu nome");
        String nome= sc.nextLine();
        IO.println("Qual seu curso?");
        String curso= sc.nextLine();
        IO.println("Qual sua idade?");
        String idade= sc.nextLine();
        int idade1 = sc.nextInt();
        if (idade1 <=16) {
            IO.println("Não pode entra");
        } else if (idade1 >=16 & idade1 <=100) {
            IO.println("Pode entrar");
            IO.println("Seu nome é: "+ nome);
            IO.println("Seu curso é: "+ curso);
            IO.println("Sua idade e: "+ idade);
        } else {
            IO.println("Não pode entrar");

        }
    }
}










