public class SchoolApp {
    public static void main(String[] args) {
        Student s1 = new Student("Ada", "U2026001", "Computer Science", 100);
        System.out.println(s1.getDetails());
        System.out.println(s1.study());
        System.out.println(s1.payFees());
    }
}