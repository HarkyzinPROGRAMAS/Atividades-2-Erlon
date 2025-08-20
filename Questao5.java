import java.util.Scanner;
public class Questao5 {
    public static void main(String[] args){
        Scanner pegaNum = new Scanner(System.in);
        System.out.println("Escolha o dia da semana,(por números):\n1. Segunda\n2.Terça\n3.Quarta\n4.Quinta\n5.Sexta\n6.Sábado\n7.Domingo\nEscolha:");
        String escolha = pegaNum.next();
        switch (escolha){
            case "1":
                System.out.println("Escolheu Segunda!");
                break;
            case "2":
                System.out.println("Escolheu Terça!");
                break;
            case "3":
                System.out.println("Escolheu Quarta!");
                break;
            case "4":
                System.out.println("Escolheu Quinta!");
                break;
            case "5":
                System.out.println("Escolheu Sexta!");
                break;
            case "6":
                System.out.println("Escolheu Sábado!");
                break;
            case "7":
                System.out.println("Escolheu Domingo!");
                break;
        }

    }
}
