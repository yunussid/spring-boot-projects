package net.javaguides.springboot.repository;

import org.springframework.stereotype.Repository;

@Repository
public class DemoRepository {
    public String hello(){
        return "hello repo";
    }
}
