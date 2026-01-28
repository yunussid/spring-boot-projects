package net.javaguides.springboot;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Client {
    static void main() {
//        Vehicle vehicle=new Car();
//        Traveler traveler=new Traveler(vehicle);
//        traveler.startJourney();

        //Creating spring IOC Container
        //Read the configuration class
        //Create and manage the Spring Beans
        ApplicationContext applicationContext=new AnnotationConfigApplicationContext(AppConfig.class);

        //Retrieve Spring Beans from Spring IOC container
        Car car=applicationContext.getBean(Car.class);
        car.move();

        Bike bike=applicationContext.getBean(Bike.class);
        bike.move();

        Traveler traveler1=applicationContext.getBean(Traveler.class);
        traveler1.startJourney();
    }
}
