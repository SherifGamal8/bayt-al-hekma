public class Teacher extends Member {
    private String department;

    public Teacher(int id, String name, String department) {
        super(id, name, "Teacher", 5);
        this.department = department;
    }

    @Override
    public String getExtraDetail() {
        return "Department: " + department;
    }

    @Override
    public boolean isValid() {
        return super.isValid() && department != null && !department.trim().isEmpty();
    }

    public String getDepartment() {
        return department;
    }
}
