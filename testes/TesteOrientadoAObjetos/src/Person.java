public class Person {

    private String name;
    private int age;

    // Getters
    public String getName() {
        return this.name;
    }

    public int getAge() {
        return this.age;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        }
    }

    // Atributo estático
    private static String test;

    public static void setTeste(String testParam) {
        test = testParam;
    }

    public static String getTest() {
        return test;
    }
}