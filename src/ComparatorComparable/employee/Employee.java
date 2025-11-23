package ComparatorComparable.employee;

public class Employee implements Comparable<Employee> {
    String fullname;
    int rank;

    public Employee(String fullname, int rank) {
        this.fullname = fullname;
        this.rank = rank;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "fullname='" + fullname + '\'' +
                ", rank=" + rank +
                '}';
    }

    @Override
    public int compareTo(Employee o) {
        return Integer.compare(this.rank, o.rank);

    }
}

