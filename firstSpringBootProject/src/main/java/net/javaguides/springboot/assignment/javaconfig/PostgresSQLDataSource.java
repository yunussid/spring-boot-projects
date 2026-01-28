package net.javaguides.springboot.assignment.javaconfig;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Primary
public class PostgresSQLDataSource implements DataSource {

    @Override
    public String[] getEmails() {

        String[] emails={"rameshPgs@gmail.com","tonyPgs@gmail.com","johnPgs@gmail.com"};

        return emails;
    }
}
