import java.util.Scanner;


public class Raiz {
    public static void main (String [] args){
    try (var scanner = new Scanner(System.in)) {
    System.out.println("Informe o numero da raiz: ");
    var value1 = scanner.nextInt();
    System.out.printf("A raiz quadrada de %s é %s\n", value1, Math.sqrt(value1));
    System.out.println("informe o numero da potencia: ");
    var value2 = scanner.nextInt();
    System.out.printf("A potência de %s é %s\n", value2, Math.pow(value2, 2));
    }
}
}

/* Raiz Quadrada, trabalha com retorno double*/
/* Potência, trabalha com retorno double*/
/* Math serve como operador também, só mudar o segundo parametro */
