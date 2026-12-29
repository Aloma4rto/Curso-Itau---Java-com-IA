import java.util.Scanner;


public class Main {
public static void main(String [] args) {
    var scanner = new Scanner(System.in);
    System.out.println("qual é sua idade ?:  ");
    var age = scanner.nextInt();
    System.out.println("Você é emancipado? :");
    var itsEmancipated = scanner.nextBoolean();
    System.out.println();
    var canDrive = age >= 18 ||itsEmancipated && age >= 16;
    System.out.println("Você pode dirigir: " + canDrive);
    scanner.close();
    


    }
}



// =
// >=
// <=
// ==
// && se achar um falor falso, vai retornar falso