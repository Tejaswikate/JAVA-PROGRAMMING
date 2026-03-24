class Person {
    int pid;
    String pname, gender, city;

    void personDetails(int id, String name, String gender, String city) {
        this.pid = id;
        this.pname = name;
        this.gender = gender;
        this.city = city;
    }

    void display() {
        System.out.println(pid + " " + pname + " " + gender + " " + city);
    }
}

class PersonInfo {
    public static void main(String[] args) {
        Person p = new Person();
        p.personDetails(101, "Aishwarya", "Female", "Hyderabad");
        p.display();
    }
}
