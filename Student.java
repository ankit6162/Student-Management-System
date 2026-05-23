public class Student {

    private int roll;
    private String name;
    private String branch;
    private int semester;

    public Student(int roll, String name, String branch, int semester) {
        this.roll = roll;
        this.name = name;
        this.branch = branch;
        this.semester = semester;
    }

    // -------- GETTERS --------
    public int getRoll() {
        return roll;
    }

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    public int getSemester() {
        return semester;
    }

    // -------- SETTERS (Day-4) --------
    public void setName(String name) {
        this.name = name;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    // -------- FILE FORMAT --------
    public String toFileString() {
        return roll + "," + name + "," + branch + "," + semester;
    }

    // -------- DISPLAY FORMAT --------
    @Override
    public String toString() {
        return "Roll: " + roll +
               ", Name: " + name +
               ", Branch: " + branch +
               ", Semester: " + semester;
    }
}
