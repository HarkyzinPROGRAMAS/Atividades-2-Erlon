import java.util.Scanner;
public class Questao7 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Digite o preço do produto: ");
        float preco = input.nextFloat();
        System.out.print("Digite o código de pagamento (1 = à vista / 2 = a prazo): ");
        int codigo = input.nextInt();

        if (codigo == 1){
            float valorFinal = preco - (preco * 0.10f);
            System.out.println("Valor final com desconto: " + valorFinal);
        }
        else if (codigo == 2){
            float valorFinal = preco + (preco * 0.05f);
            System.out.println("Valor final com acréscimo: " + valorFinal);
        }
        else{
            System.out.println("Código inválido!");
        }
    }
}