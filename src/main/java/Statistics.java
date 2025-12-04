import java.util.Iterator;

public class Statistics {

    public static Integer countActiveEmployees(Department department) {
        int quantity = 0;
        for (Employee employee : department) {
            if (employee.isActive()) {
                quantity++;
            }
        }
        return quantity;
    }

    public static Integer countTotalEmployees(Department department) {
        int quantity = 0;
        for (Iterator it = department.iterator(); it.hasNext(); ) {
            quantity++;
            it.next();
        }
        return quantity;
    }
}
