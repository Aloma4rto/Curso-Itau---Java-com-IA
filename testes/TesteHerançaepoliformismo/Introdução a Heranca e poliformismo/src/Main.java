import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee();
        Manager manager = new Manager();



        manager.setName("João");
        manager.setPassword("12345678");
        manager.setLogin("joão");

        System.out.println(manager.getName());
        System.out.println(manager.getPassword());
        System.out.println(manager.getLogin());


    }

    /*Acima temos um modelo de exemplo de Herança no java.
    Onde as classes Manager e Salesman pegam atributos na classe pai que é o employee, por meio do extends. */
}
