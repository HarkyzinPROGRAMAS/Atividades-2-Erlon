import java.util.Scanner;
public class Questao2 {
    public static void main(String[] args){
        Scanner pegaNota = new Scanner(System.in);
        System.out.println("Diga a sua primeira nota: ");
        float nota1 = pegaNota.nextFloat();
        System.out.println("Diga a sua segunda nota: ");
        float nota2 = pegaNota.nextFloat();
        System.out.println("Diga a sua terceira nota: ");
        float nota3 = pegaNota.nextFloat();
        System.out.println("Diga a sua quarta nota: ");
        float nota4 = pegaNota.nextFloat();
        float media = (nota1 + nota2 + nota3 + nota4)/4;
        System.out.println(media);
        if (media >= 7){
            System.out.println("Você foi APROVADO com uma média de: " + media);
        }
        else if (media >= 5 && media < 7){
            System.out.println("Você foi pra RECUPERAÇÃO com uma média de: " + media);
        }
        else if (media < 5){
            System.out.println("Você foi REPROVADO com uma média de: " + media);
        }
    }
}
