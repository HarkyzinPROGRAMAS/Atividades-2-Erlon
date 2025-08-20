import java.util.Scanner;
public class Questao4 {
    public static void main(String[] args){
        Scanner escolha = new Scanner(System.in);
        Scanner escolhaNum = new Scanner(System.in);
        System.out.print("Diga um número: ");
        int num1 = escolhaNum.nextInt();
        System.out.print("Diga outro número: ");
        int num2 = escolhaNum.nextInt();
        System.out.println("Escolha entre as seguintes operações: \nAdição = +\nSubtração = -\nMultiplicação = *\nDivisão = /");
        String escolhido = escolha.next();
        switch (escolhido) {
            case "+":
                int soma = num1 + num2;
                System.out.println("A soma é: " + soma);
                break;
            case "-":
                int subtracao = num1 - num2;
                System.out.println("A subtração é: " + subtracao);
                break;
            case "*":
                int multiplicacao = num1 * num2;
                System.out.println("A multiplicação é: " + multiplicacao);
                break;
            case "/":
                int divisao = num1/num2;
                System.out.println("A divisão é: " + divisao);
                break;
        }




    }
}

