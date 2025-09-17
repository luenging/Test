import com.its.HelloSpring;
import com.its.entity.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestHelloSpring {
    public static void main(String[] args) {
        ApplicationContext applicationContext = new
                ClassPathXmlApplicationContext("applicationContext.xml");
        Student student = (Student) applicationContext.getBean("school");
        System.out.println(student.getSchool());
    }
}
