import java.util.Scanner;

public class Fruta {

    public static void main(String[] args){
        String fruta = "";

        Scanner sc = new Scanner(System.in);
        
        while (true){
            System.out.print("digite o nome de uma fruta: ");
            fruta = sc.nextLine();
            fruta = fruta.toLowerCase();

        if (fruta.equals("sair")) {
            System.out.println("flw bro");
            break;
        }

        switch (fruta){
            case "banana":
                System.out.println("Amarelo");
                break;

            case "maca":
                System.out.println("Vermelho");
                break;

            case "abacate":
                System.out.println("Verde");
                break;
                
            case "acai":
                System.out.println("Roxo");
                break;

            default:
                System.out.println("Fruta que EXISTA idiota");
                break;

        }

        }
        sc.close();
    }
}
