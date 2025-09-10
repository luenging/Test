import com.its.dao.UserDaoOracleImpl;
import com.its.service.UserService;
import com.its.service.UserServiceImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class RunTest {
    public static void main(String[] args) {
        //加载applicationContext.xml配置
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        //获取配置中的UserService实例
        UserService userService = (UserService) applicationContext.getBean("userService");
        userService.getUser();
    }
}
