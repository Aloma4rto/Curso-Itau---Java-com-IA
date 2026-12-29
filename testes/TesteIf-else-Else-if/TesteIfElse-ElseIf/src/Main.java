import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String name;
            int age;

            System.out.println("Informe seu Nome");
            name = scanner.next();
            System.out.println("Informe sua idade");
            age = scanner.nextInt();
            System.out.printf("Você é Emancipado ?: (sim/não)");
            var isEmancipated = scanner.next().equalsIgnoreCase("sim");

            if (age >= 18) {
                System.out.printf("você é maior de idade Pode dirigir., %s.", name);
            }else if (age <= 16 && isEmancipated == true) {
                System.out.printf("Você é menor de idade, mas é emancipado, pode dirigir, %s.", name);
            }
            else {
                System.out.printf("Você não pode dirigir, %s.", name);
            }
            System.out.println("\nFim da Execução");
        }
    }
}

    /* If e Else: São operadores de decisão em java com parametros.
    Exemplo: Se eu for maior de idade, posso Dirigir. = if(age > 18) System.out.printf("Você pode
    Dirigir.");
    
    Else{
    system.out.printf("Você não pode dirigir, %s.", name);

    Else if: É uma extensão do if, que permite adicionar mais condições a serem verificadas.
    Exemplo: Se eu for maior de idade, posso Dirigir. = if(age > 18) System.out.printf("Você pode Dirigir.");
    Se eu for menor de idade, mas emancipado, posso dirigir. = else if(age > 16 && isEmancipated == 1) System.out.printf("Você é menor
    }*/