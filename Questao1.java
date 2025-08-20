import java.util.Scanner;
public class Questao1 {
    public static void main(String[]args){
        Scanner verificador = new Scanner(System.in);
        System.out.println("Qual é a sua idade?: ");
        int idade = verificador.nextInt();
        if (idade >= 18){
            System.out.print("Você é de maior!");
        }
        else{
            System.out.print("Você é de menor!");
        }
    }
}
