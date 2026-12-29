

public class Main{
    public static void main(String [] args){
    
    var male = new Person();
    male.setName("João");
    male.setAge(12);
    var female = new Person();
    female.setName("Maria");
    female.setAge(10);
    System.out.println("male name: " + male.getName());
    System.out.println("male age: " + male.getAge());
    System.out.println("female name: " + female.getName());
    System.out.println("female age: " + female.getAge());
    }
}

/*Criação de classes:

class Person {
    String name;
    int age;
}
O static deixa o método main acessível sem a necessidade de instanciar a classe Main.
O método main é o ponto de entrada do programa, onde a execução começa.


*/