public class Main {

    public static void main(String[] args) {

        String[] courses = {"Math", "Physics"};

        Teacher t1 = new Teacher(
                "Ayan",
                "Aliyeva",
                "Female",
                "Computer Science",
                courses
        );

        System.out.println(t1);

        Person p1 = new Person("Ayan", "Aliyeva", "Female");
        System.out.println(p1);
    }
}