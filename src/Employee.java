public class Employee extends Person {
    private String role;
    private double salary;

    public Employee(int id, String name, String role, double salary) {
        super(id, name);
        this.role = role;
        this.salary = salary;
    }

    public String getRole() {
        return role;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return getName() + " | Лауазымы: " + role + " | Жалақы: " + salary;
    }
}