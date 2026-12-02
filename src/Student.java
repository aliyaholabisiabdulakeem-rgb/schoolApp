public class Student {
    private String name;
    private String matricNumber;
    private String department;
    private int level;

    public Student(String name, String matricNumber, String department, int level) {
        this.name = name;
        this.matricNumber = matricNumber;
        this.department = department;
        this.level = level;
    }

    public String study() {
        return name + " is studying " + department;
    }

    public String payFees() {
        return name + " has paid fees";
    }

    public String getDetails() {
        return name + " - " + matricNumber + " - " + department + " - Level " + level;
    }
}