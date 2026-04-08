import java.util.Scanner;

public class EX02 {
    void main() {
        Scanner sc = new Scanner(System.in);
        IO.println("digite seu nome");
        String nome= sc.nextLine();
        IO.println("Escolha seu prato: macarrão, lingua de boi, bisteca");
        String opcao= sc.nextLine();
        
        switch (opcao){
            case "macarrão":
                IO.println(nome +"Aproveite seu Macarrão");
                IO.println("valor do prato: R$25,00");
                break;
            case "lingua de boi":
                IO.println(nome +"Aproveite sua lingua de boi");
                IO.println("valor do prato: R$200,00");
                break;
            case "bisteca":
                IO.println(nome +"Aproveite sua bisteca");
                IO.println("valor do prato: R$55,30");
                break;

            default:
                IO.println("Não temos no cardapio");
        }
        
        
        
        
        
        
    }
}
