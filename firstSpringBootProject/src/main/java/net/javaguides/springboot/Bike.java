package net.javaguides.springboot;

import org.springframework.stereotype.Component;

@Component
public class Bike implements Vehicle{
    @Override
    public void move(){
        System.out.println("BIke is moving");
    }
}
