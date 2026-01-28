package net.javaguides.springboot;

import net.javaguides.springboot.controller.DemoController;
import net.javaguides.springboot.repository.DemoRepository;
import net.javaguides.springboot.service.DemoService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DemoClient {
    static void main() {
        ApplicationContext applicationContext=new AnnotationConfigApplicationContext(AppConfig.class);

        DemoController demoController=applicationContext.getBean(DemoController.class);
        System.out.println(demoController.hello());

        DemoService demoService=applicationContext.getBean(DemoService.class);
        System.out.println(demoService.hello());

        DemoRepository demoRepo=applicationContext.getBean(DemoRepository.class);
        System.out.println(demoRepo.hello());

    }
}
