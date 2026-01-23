public class Student extends Person{
    private int grade;

    // Supers names and phone number
    // Takes in grade
    public Student(String firstName, String lastName, String phoneNumber, int grade) {
        super(firstName, lastName, phoneNumber);
        this.grade = grade;
    }

    public int getGrade() {
        return grade;
    }

    // Overrides to string
    @Override
    public String toString() {
        return super.toString() + " Grade: " + grade;
    }
}
