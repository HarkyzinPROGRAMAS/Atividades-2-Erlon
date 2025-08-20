import java.util.Scanner;
public class Questao8 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int numero = input.nextInt();
        System.out.print("Digite o início do intervalo: ");
        int inicio = input.nextInt();
        System.out.print("Digite o fim do intervalo: ");
        int fim = input.nextInt();

        if (numero >= inicio && numero <= fim){
            System.out.println("Dentro do intervalo");
        }
        else{
            System.out.println("Fora do intervalo");
        }
    }
}