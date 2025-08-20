import java.util.Scanner;
public class Questao6 {
    public static void main(String[] args){
        Scanner pegIdade = new Scanner(System.in);
        System.out.println("Qual é a sua idade?: ");
        int idade = pegIdade.nextInt();
        if (idade > 0 && idade <= 12){
            System.out.println("Você é uma criança!");
        }
        else if (idade > 13 && idade <= 17){
            System.out.println("Você é um adolescente");
        }
        else if (idade > 18 && idade <= 59){
            System.out.println("Você é um adulto!");
        }
        else if (idade >=60){
            System.out.println("Você é um idoso");
        }
    }
}
