public class Student {

    private int id;
    private String name;
    private String department;
    private int score;
    private boolean qualified;

    public Student(int id, String name, String department, int score, boolean qualified) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.score = score;
        this.qualified = qualified;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getScore() {
        return score;
    }

    public boolean isQualified() {
        return qualified;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + name + " : " + score;
    }
}