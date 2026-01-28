package net.javaguides.springboot.beans;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.security.PublicKey;

class Student{
    private Address address;
    public Student(Address address){
        this.address=address;
    }
    public void print(){
        System.out.println("Student class method called...");
        address.print();
    }
    public void init(){
        System.out.println("Initialization logic");
    }
    public void destroy(){
        System.out.println("Destruction logic");
    }
}

class Address{
    public void print(){
        System.out.println("Address class method called...");
    }
}

@Configuration
class AppConfig{

    @Bean(name ="addressBean")
    public Address address(){
        return new Address();
    }

    @Bean(name = "studentBean", initMethod = "init",destroyMethod = "destroy")
    public Student student(){
        return new Student(address());
    }
}

public class BeansAnnotationDemo {

    static void main() {
        try(var applicationContext=new AnnotationConfigApplicationContext(AppConfig.class)){
            String[] beanDefinitionNames=applicationContext.getBeanDefinitionNames();
            for (String bean: beanDefinitionNames){
                System.out.println(bean);
            }
            Student student =applicationContext.getBean(Student.class);
            student.print();
            Address address=applicationContext.getBean(Address.class);
            address.print();
        }
//        ApplicationContext applicationContext=new AnnotationConfigApplicationContext(AppConfig.class);
    }
}
