import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StatisticsTest {

    @Test
    void shouldCountActiveEmployees() {
        Department department = new Department(
                new Employee("Alice", true),
                new Employee("Bob", false),
                new Employee("John", true),
                new Employee("Emma", true)
        );

        assertEquals(3, Statistics.countActiveEmployees(department));
    }

    @Test
    void shouldCountTotalEmployees() {
        Department department = new Department(
                new Employee("Alice", true),
                new Employee("Bob", false),
                new Employee("John", true),
                new Employee("Emma", true)
        );

        assertEquals(4, Statistics.countTotalEmployees(department));
    }
}
