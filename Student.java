public class Student extends Member {
    private int grade;

    public Student(int id, String name, int grade) {
        super(id, name, "Student", 3);
        this.grade = grade;
    }

    @Override
    public String getExtraDetail() {
        return "Grade: " + grade;
    }

    @Override
    public boolean isValid() {
        return super.isValid() && grade >= 1 && grade <= 12;
    }

    public int getGrade() {
        return grade;
    }
}
