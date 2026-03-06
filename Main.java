import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        //System.out.println("Hello word!");


        /*
        int idade = 27;
        float altura = 1.75f;
        double pi = 3.14
        String nome = "Carlos";
        char categoria = 'B';
        boolean cadastroAtivo = true;

        //OPERADORES ARITMETICOS
        a + b (Adição) 
        a - b (Subtração)
        a * b (Multiplicação)
        a / b (Divisão)
        a % b (Divisão retorando resto)

        //Operadores Relacionais e Logicos 
        a > b (Maior)
        a >= b (Maior ou igual)
        a < b (Menor)
        a <= b (Menor ou igual)
        a == b (Igual)
        a != b (Diferente)

        a > b && a > 0 (E=AND)
        a > b || a > b 0 (Ou =Or)
        !a (Negação ou inversão)
        a ^ b (XOR)

        

        float pesoMaximo = 120;
        float pesoLimite = 500;

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o seu peso: ");
        float peso = sc.nextFloat();
        System.out.println("Peso: " +peso);

        if (peso >= pesoMaximo && peso < pesoLimite) {
            System.out.print("Oia teu tamando irmao sai dai karai!");
            
        }
        else if(peso < pesoMaximo && peso > 0) {
            System.out.print("Vai em frente chefe!");
            
        }
        else{
            System.out.print("Mentiroso do karai");
            

            }

            for(int i = 100; i >= 0; i-=2){
                System.out.println(i);
            }
            System.out.println("fim");
            

            Scanner sc = new Scanner(System.in);
            int somatorio = 0;
            int repeticoes = 10;

            for(int i = 1; i <= repeticoes; i++) {
                System.out.print("Digite um numero: " + i + ": " );
                int num = sc.nextInt();

                somatorio += num;
            }

            double media = (double) somatorio / repeticoes;
            System.out.println("Somatorio: "+ somatorio);
            System.out.println("Media: "+ media);
            sc.close();
            */

            Scanner sc = new Scanner(System.in);
            int contador = 0;
            float somatorio = 0;

            while(true){
                System.out.print("Digite um numero: ");
                float num = sc.nextFloat();
                if (num == 0) {
                    break;
                    
                }
                somatorio += num;
                contador++;

            }
            System.out.println("Soma total: "+somatorio);
            System.out.println("Media: "+(somatorio/contador));
            sc.close();

            contador = 0;
            somatorio = 999;

            do{
                System.err.println("Digite um nuemro: ");
                float num = sc.nextFloat();
                somatorio += num;
                contador++;
            }while(somatorio < 1000);
    }
}