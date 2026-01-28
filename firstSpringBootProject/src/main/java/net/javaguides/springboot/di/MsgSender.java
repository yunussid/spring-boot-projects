package net.javaguides.springboot.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class MsgSender {

    @Autowired
    @Qualifier("emailService")
    private MessageService msgService;

    @Autowired
    private SMSService smsService;

    //***CONSTRUCTOR BASED DEPENDENCY INJECTION***//
    ////    @Autowired
//    public MsgSender(@Qualifier("emailService") MessageService msgService){
//        this.msgService=msgService;
//        System.out.println("Constructor based dependency injection");
//    }
//    @Autowired
//    public MsgSender(@Qualifier("emailService") MessageService msgService, SMSService smsService){
//        this.msgService=msgService;
//        this.smsService=smsService;
//        System.out.println("Constructor based dependency injection");
//    }

    //****SETTER BASED DEPENDENCY INJECTION*****//
//    @Autowired
//    public void setMsgService(@Qualifier("emailService")MessageService msgService) {
//        this.msgService = msgService;
//        System.out.println("Setter based dependency injection 1");
//    }
//    @Autowired
//    public void setSmsService(SMSService smsService) {
//        this.smsService = smsService;
//        System.out.println("Setter based dependency injection 2");
//    }


    public void sendMsg(String msg){
        this.msgService.sendMessage(msg);
        this.smsService.sendMessage(msg);
    }

}
