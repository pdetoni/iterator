import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Department implements Iterable<Employee> {

    private List<Employee> employees = new ArrayList<>();

    public Department(Employee... employees) {
        this.employees = Arrays.asList(employees);
    }

    @Override
    public Iterator<Employee> iterator() {
        return employees.iterator();
    }
}
