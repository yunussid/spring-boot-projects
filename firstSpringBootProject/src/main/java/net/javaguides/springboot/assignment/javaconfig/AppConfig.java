package net.javaguides.springboot.assignment.javaconfig;

import net.javaguides.springboot.assignment.javaconfig.DataSource;
import net.javaguides.springboot.assignment.javaconfig.EmailService;
import net.javaguides.springboot.assignment.javaconfig.MySQLDataSource;
import net.javaguides.springboot.assignment.javaconfig.PostgresSQLDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public DataSource mysqlDataSource(){
        return new MySQLDataSource();
    }

    @Bean
    public DataSource postgresSqlSataSource(){
        return new PostgresSQLDataSource();
    }

    @Bean
    public EmailService emailService(){
        return new EmailService(postgresSqlSataSource());
    }
}
