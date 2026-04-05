package org.example.configs;

import org.example.Person;
import org.springframework.context.annotation.Bean;

public class AppConfiguration {
    @Bean
    public Person fullstack() {
        Person Jiren = new Person();
        Jiren.setId(1);
        Jiren.setName("Trần Quang Duy");
        Jiren.setMajor("Full Stack");
        return Jiren;
    }




}
