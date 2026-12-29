
import java.util.Scanner;


public class Contas {

public static void main (String [] args){
    try (var scanner = new Scanner(System.in)) {
    System.out.println("Informe o primeiro Número: ");
    var value1 = scanner.nextInt();
    System.out.println("Informe o segundo Número: ");
    var value2  = scanner.nextInt();
    System.out.printf("%s / %s = %s\n", value1, value2, value1 / value2);
    }
}
}
/* System.out.printf("%s / %s = %s\n", value1, value2, value1 / value2);

ou seja 

Exemplo: 10 / 2 = 5 


Operadores Aritméticos

Subtração: -
Multiplicação: *
Divisão: /
Módulo: %  

Subtração : System.out.printf("%s - %s = %s\n", value1, value2, value1 - value2);

Multiplicação : System.out.printf("%s * %s = %s\n", value1, value2, value1 * value2);


Divisão : System.out.printf("%s / %s = %s\n", value1, value2, value1 / value2);


Módulo : System.out.printf("%s %% %s = %s\n", value1, value2, value1 % value2);
*/ 
