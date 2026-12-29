package constructor;

class Student {

    int rollNo;
    String name;
    String department;

    // Parameterized Constructor
    Student(int r, String n, String d) {

        rollNo = r;
        name = n;
        department = d;
    }

    void display() {

        System.out.println("Student Details");
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }

    public static void main(String[] args) {

        Student obj1 = new Student(101, "Mythili", "IT");
        Student obj2 = new Student(102, "Nandhana", "CSE");

        obj1.display();
        obj2.display();
    }
}