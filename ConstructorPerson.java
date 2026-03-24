class ConstructorPerson {
    String name;
    int age;
    String qualification;

    // Default constructor
    ConstructorPerson() {
        name = "Not Assigned";
        age = 0;
        qualification = "Not Assigned";
    }

    // Parameterized constructor (2 arguments)
    ConstructorPerson(String n, int a) {
        name = n;
        age = a;
        qualification = "Not Assigned";
    }

    // Method to display details
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Qualification: " + qualification);
        System.out.println();
    }

    // Main method
    public static void main(String[] args) {

        // Object using default constructor
        ConstructorPerson p1 = new ConstructorPerson();
        p1.display();

        // Object using parameterized constructor
        ConstructorPerson p2 = new ConstructorPerson("Tejaswi", 18);
        p2.display();
    }
}