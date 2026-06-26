public class Main {

    public static void main(String[] args) {

        EmployeeService service = new EmployeeService();

        service.addEmployee(new Employee(101, "Bhanu", "IT"));
        service.addEmployee(new Employee(102, "Rahul", "HR"));

        service.searchEmployee(101);
    }
}