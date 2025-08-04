package com.elifkilic.config;

import com.elifkilic.model.Employee;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;
import java.util.ArrayList;

@Configuration
public class AppConfig {

    @Bean
    public List<Employee> employeeList(){
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee("1", "Enes", "Bayram"));
        employeeList.add(new Employee("2", "Yakup", "Reçber"));
        employeeList.add(new Employee("3", "Bilal", "Çamur"));
        employeeList.add(new Employee("4", "Harun", "Kaymazalp"));
        employeeList.add(new Employee("5", "Yasin", "Yazıcı"));
        employeeList.add(new Employee("6", "Enes", "Kaymaz"));
        return employeeList;
    }


}
