public class Teacher extends Person {

    private String department;
    private String[] courses;

    // Constructor
    public Teacher(String firstName, String lastName, String gender,
                   String department, String[] courses) {

        super(firstName, lastName, gender);
        this.department = department;
        this.courses = courses;
    }

    // Getters
    public String getDepartment() {
        return department;
    }

    public String[] getCourses() {
        return courses;
    }

    // Setters
    public void setDepartment(String department) {
        this.department = department;
    }

    public void setCourses(String[] courses) {
        this.courses = courses;
    }

    // toString method
    @Override
    public String toString() {
        String courseList = "";
        for (String c : courses) {
            courseList += c + " ";
        }

        return super.toString() +
                ", Department: " + department +
                ", Courses: " + courseList;
    }

    // equals method
    public boolean equals(Teacher t) {
        if (t == null) return false;

        if (!super.equals(t)) return false;

        if (!this.department.equals(t.department)) return false;

        if (this.courses.length != t.courses.length) return false;

        for (int i = 0; i < courses.length; i++) {
            if (!this.courses[i].equals(t.courses[i]))
                return false;
        }

        return true;
    }
}