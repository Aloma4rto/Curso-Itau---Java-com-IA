import java.util.Scanner;

public class Main {
public static void main (String [] args){
    var scanner = new Scanner(System.in);
    System.out.println("Insira um número de 1 a 7 : ");
    var option = scanner.nextInt();
    switch (option){
        case 1:
            System.out.printf("Sabado");
        break;
        case 2:
            System.out.printf("Segunda-Feira");
        break;
        case 3:
            System.out.printf("terça-feira");
        break;
        case 4:
            System.out.printf("Quarta-feira");
        break;
        case 5:
            System.out.printf("Quinta-feira");
        break;
        case 6:
            System.out.printf("Sexta-feira");
        break;
        case 7:
            System.out.printf("Domingo");
        break;
        default:
            System.out.printf("Opção inválida");
        break;


    }



}
}
