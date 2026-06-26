import java.util.ArrayList;
import java.util.List;

public class EmployeeService {

    List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        employees.add(employee);
        System.out.println("Employee Added");
    }

    public void viewEmployees() {
        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }
}