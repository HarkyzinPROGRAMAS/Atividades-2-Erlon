import java.util.Scanner;
public class Questao3 {
    public static void main(String[] args){
        Scanner verNumero = new Scanner(System.in);
        System.out.print("Diga um número: ");
        int numero = verNumero.nextInt();
        if (numero == 0){
            System.out.println("Seu número é 0!");
        }
        else if (numero %2 == 0 && numero > 0){
            System.out.println("Seu número é positivo e par!");
        }
        else if (numero %2 != 0 && numero > 0){
            System.out.println("Seu número é positivo e ímpar!");
        }
        else if (numero %2 == 0 && numero < 0){
            System.out.println("Seu número é negativo e par!");
        }
        else if (numero %2 != 0 && numero < 0){
            System.out.println("Seu número é negativo e ímpar!");
        }

    }
}
