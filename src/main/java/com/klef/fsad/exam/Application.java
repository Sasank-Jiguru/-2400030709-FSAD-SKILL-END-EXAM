package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application implements CommandLineRunner 
{
    @Autowired
    ClientDemo demo;

    public static void main(String[] args) 
    {
        SpringApplication.run(Application.class, args);
    }

    public void run(String... args) 
    {
        demo.run();
    }
}
