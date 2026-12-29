public class Main {

    public static void main(String[] args){
        
        Employee employee = new Employee();
        employee.setName("João");
        employee.setAge(20);
        employee.setAddress("Rua A, 123");
        employee.setCode("E001");
        employee.setSalary(2000.0);
        Manager manager = new Manager();
        manager.setName("Lucas");
        manager.setLogin("manager1");
        manager.setPassword("password123");
        manager.setComission(0.1);
        Salesman salesman = new Salesman();
        salesman.setName("Cunha");
        salesman.setPercentPerSold(0.05);
        System.out.printf("Employee: %s, Age: %d, Address: %s, Code: %s, Salary: %.2f\n",
        employee.getName(), employee.getAge(), employee.getAddress(), employee.getCode(), employee.getSalary());
        System.out.printf("Manager: %s, Login: %s, Password: %s, Commission: %.2f\n",
        manager.getName(), manager.getLogin(), manager.getPassword(), manager.getComission());
        System.out.printf("Salesman: %s, Percent per Sold: %.2f\n",
        salesman.getName(), salesman.getPercentPerSold());
    }
}
