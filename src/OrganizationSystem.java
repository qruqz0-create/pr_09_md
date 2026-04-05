import java.util.*;

abstract class OrganizationComponent {
    public void add(OrganizationComponent c) {}
    public void remove(OrganizationComponent c) {}

    public abstract void showDetails();
    public abstract double getSalary();
    public abstract int getEmployeeCount();
}

class Employee extends OrganizationComponent {
    private String name;
    private String position;
    private double salary;

    public Employee(String name, String position, double salary) {
        this.name = name;
        this.position = position;
        this.salary = salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public void showDetails() {
        System.out.println(name + " - " + position + " | Зарплата: " + salary);
    }

    @Override
    public double getSalary() {
        return salary;
    }

    @Override
    public int getEmployeeCount() {
        return 1;
    }

    public String getName() {
        return name;
    }
}

class Contractor extends Employee {
    public Contractor(String name, String position, double salary) {
        super(name, position, salary);
    }

    @Override
    public double getSalary() {
        return 0;
    }
}

class Department extends OrganizationComponent {
    private String name;
    private List<OrganizationComponent> list = new ArrayList<>();

    public Department(String name) {
        this.name = name;
    }

    @Override
    public void add(OrganizationComponent c) {
        list.add(c);
    }

    @Override
    public void remove(OrganizationComponent c) {
        list.remove(c);
    }

    @Override
    public void showDetails() {
        System.out.println("Отдел: " + name);
        for (OrganizationComponent c : list) {
            c.showDetails();
        }
    }

    @Override
    public double getSalary() {
        double total = 0;
        for (OrganizationComponent c : list) {
            total += c.getSalary();
        }
        return total;
    }

    @Override
    public int getEmployeeCount() {
        int count = 0;
        for (OrganizationComponent c : list) {
            count += c.getEmployeeCount();
        }
        return count;
    }

    public void findEmployee(String name) {
        for (OrganizationComponent c : list) {
            if (c instanceof Employee) {
                Employee e = (Employee) c;
                if (e.getName().equals(name)) {
                    e.showDetails();
                }
            } else if (c instanceof Department) {
                ((Department) c).findEmployee(name);
            }
        }
    }
}

public class OrganizationSystem {
    public static void main(String[] args) {

        Employee e1 = new Employee("Aruzhan", "Developer", 500000);
        Employee e2 = new Employee("Ali", "Manager", 700000);
        Contractor c1 = new Contractor("Temp", "Tester", 300000);

        Department it = new Department("IT");
        it.add(e1);
        it.add(c1);

        Department management = new Department("Management");
        management.add(e2);

        Department company = new Department("Company");
        company.add(it);
        company.add(management);

        System.out.println("=== Структура ===");
        company.showDetails();

        System.out.println("\nБюджет: " + company.getSalary());
        System.out.println("Сотрудников: " + company.getEmployeeCount());

        System.out.println("\nПоиск сотрудника:");
        company.findEmployee("Aruzhan");
    }
}
