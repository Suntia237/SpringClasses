import cn.edu.xync.config.SpringConfig;
import cn.edu.xync.service.TransferService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * @Description:
 * @Author: GeMeng
 * @Date: 2026/10/26 15:52
 */
public class App {
    public static void main(String[] args) {
        // get container
//        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
//    get bean ：userService
        TransferService transferService = context.getBean(TransferService.class);
        transferService.transfer("zhang", "ming", 200);

        context.registerShutdownHook();
    }
}
