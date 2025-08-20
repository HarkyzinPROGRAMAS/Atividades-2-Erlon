import java.util.Scanner;
public class Questao10 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Digite o turno que você estuda (M = Matutino, V = Vespertino, N = Noturno): ");
        String turno = input.next();

        if (turno.equalsIgnoreCase("M")){
            System.out.println("Bom Dia!");
        }
        else if (turno.equalsIgnoreCase("V")){
            System.out.println("Boa Tarde!");
        }
        else if (turno.equalsIgnoreCase("N")){
            System.out.println("Boa Noite!");
        }
        else{
            System.out.println("Valor Inválido!");
        }
    }
}