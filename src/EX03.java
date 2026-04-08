import java.util.Scanner;

public class EX03 {
    void main() {
        Scanner sc = new Scanner(System.in);
        IO.println("digite seu nickname:");
        String nickname = sc.nextLine();
        IO.println("digite seu jogo favorito: The last of us, Red Dead Redemption, Minecraft");
        String jogofavorito = sc.nextLine();

        switch (jogofavorito) {
            case "The last of us":
                IO.println(nickname + "Seu jogo favorito é The last of us");
                IO.println("valor do prato: R$25,00");
                break;
            case "Red Dead Redemption":
                IO.println(nickname + "Seu jogo favorito é Red Dead Redemption");
                IO.println("valor do prato: R$200,00");
                break;
            case "Minecraft":
                IO.println(nickname + "Seu jogo favorito é Minecraft");
                IO.println("valor do prato: R$55,30");
                break;

            default:
                IO.println("Não temos no catalogo");


        }
    }}
