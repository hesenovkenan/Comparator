package ComparatorComparable.employee;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>(Arrays.asList(
                new Employee("anar alizada", 100),
                new Employee("zeynal zeynlov",89),
                new Employee("kenan hesenov", 77 )
        ));
        Collections.sort(employees);
        System.out.println(employees);
    }
}
