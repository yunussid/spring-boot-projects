package net.javaguides.springboot.di;

import org.springframework.stereotype.Component;

@Component
public class SMSService implements MessageService{
    @Override
    public void sendMessage(String msg){
        System.out.println(msg);
    }

}
