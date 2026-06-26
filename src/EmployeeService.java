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
    public void updateEmployee(int id, String newDepartment) {

    for (Employee employee : employees) {

        if (employee.getId() == id) {
            System.out.println("Department Updated");
        }

    }

}
public void deleteEmployee(int id) {

    employees.removeIf(employee -> employee.getId() == id);

    System.out.println("Employee Deleted");

}
public void searchEmployee(int id) {

    for (Employee employee : employees) {

        if (employee.getId() == id) {

            System.out.println(employee);
            return;
        }

    }

    System.out.println("Employee Not Found");
}
}