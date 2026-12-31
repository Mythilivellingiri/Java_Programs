package inheritance;

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Person constructor can be called");
    }
}

class Employee extends Person {
    int employeeId;
    double salary;

    Employee(String name, int age, int employeeId, double salary) {
        super(name, age);
        this.employeeId = employeeId;
        this.salary = salary;
        System.out.println("Employee constructor can be called");
    }
}

class Manager extends Employee {
    String department;

    Manager(String name, int age, int employeeId, double salary, String department) {
        super(name, age, employeeId, salary); 
        this.department = department;
        System.out.println("Manager constructor can be called");
    }

    void display() {
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Employee ID : " + employeeId);
        System.out.println("Salary : " + salary);
        System.out.println("Department : " + department);
    }
}

public class Real_Time {
    public static void main(String[] args) {
        // Creating an object 
        Manager m = new Manager("Arun", 32, 101, 75000.0, "IT");
        m.display();
    }
}
