package net.javaguides.springboot.di;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Client {
    static void main() {

        String msg="Hi GM, have a nice day";
//        SMSService smsService=new SMSService();
//        EmailService emailService=new EmailService();
//        MsgSender msgSender=new MsgSender(smsService);
//        msgSender.sendMsg(msg);

        ApplicationContext applicationContext=new AnnotationConfigApplicationContext(AppConfig.class);
        MsgSender msgSender=applicationContext.getBean(MsgSender.class);
        msgSender.sendMsg(msg);

    }
}
