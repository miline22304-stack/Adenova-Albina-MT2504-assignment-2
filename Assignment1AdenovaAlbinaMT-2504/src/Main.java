import model.Employee;
import model.Human;
import model.Student;
import interfaces.IStudy;
import interfaces.IWork;

public class Main {

    public static void main(String[] args) {

        Human h = new Employee(21, "Albina", true,
                "Choreographer", 1500);

        Employee e = new Employee(31, "Rustam", true,
                "Manager", 2000);

        IStudy s = new Student(19, "Aisulu", false,
                "IT", 500);

        h.sayHello();
        h.activity();

        e.work();
        e.showSalary();

        s.study();
        s.passExam();

        Student st = new Student(20, "Kate", false,
                "Math", 600);
        st.showScholarship();
    }
}











