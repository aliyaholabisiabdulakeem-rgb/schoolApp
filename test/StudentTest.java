import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class StudentTest {

    @Test
    public void testThatStudentCanShowDetails() {
        Student s1 = new Student("Ada", "U2026001", "Computer Science", 100);
        assertEquals("Ada - U2026001 - Computer Science - Level 100", s1.getDetails());
    }

    @Test
    public void testThatStudentCanStudy() {
        Student s1 = new Student("Ada", "U2026001", "Computer Science", 100);
        assertEquals("Ada is studying Computer Science", s1.study());
    }

    @Test
    public void testThatStudentCanPayFees() {
        Student s1 = new Student("Ada", "U2026001", "Computer Science", 100);
        assertEquals("Ada has paid fees", s1.payFees());
    }

    @Test
    public void testThatSecondStudentCanBeCreated_ShowDetails() {
        Student s2 = new Student("Tunde", "U2026002", "Engineering", 200);
        assertEquals("Tunde - U2026002 - Engineering - Level 200", s2.getDetails());
    }

    @Test
    public void testThatSecondStudentCanStudy() {
        Student s2 = new Student("Tunde", "U2026002", "Engineering", 200);
        assertEquals("Tunde is studying Engineering", s2.study());
    }

    @Test
    public void testThatSecondStudentCanPayFees() {
        Student s2 = new Student("Tunde", "U2026002", "Engineering", 200);
        assertEquals("Tunde has paid fees", s2.payFees());
    }

    @Test
    public void testThatAppCanStillWorsWithEmptyNames() {
        Student s1 = new Student("", "U2026001", "Computer Science", 100);
        assertEquals(" - U2026001 - Computer Science - Level 100", s1.getDetails());
    }

    @Test
    public void testThatAppStillWorsWithEmptyDepartment() {
        Student s1 = new Student("Ada", "U2026001", "", 100);
        assertEquals("Ada is studying ", s1.study());
    }

    @Test
    public void testThatWhwnStudentLevelIsAtlevelZero_AppStillWorks() {
        Student s1 = new Student("Ada", "U2026001", "Computer Science", 0);
        assertEquals("Ada - U2026001 - Computer Science - Level 0", s1.getDetails());
    }

    @Test
    public void testThatAppCanReceiveAsLongAsPossibleAsANameCanBe() {
        Student s1 = new Student("Adaeze Chiamaka Okafor", "U2026001", "Computer Science", 100);
        assertEquals("Adaeze Chiamaka Okafor is studying Computer Science", s1.study());
    }
}
