package lecture8.slide12;

interface StudentCreator {
    Student create(String name);
}

class Student {
    private String name;

    Student(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }
}

public class ConstructorRef {
    public static void main(String[] args) {
        StudentCreator sc = Student::new;
        Student s = sc.create("Ivan");
        System.out.println(s.getName());
    }
}
