package org.example.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppContext {

    private static ApplicationContext applicationContext =
            new AnnotationConfigApplicationContext("org.example");
    //ComponentScan

    private AppContext(){}

    public static ApplicationContext getInstance(){
        return applicationContext;
    }

}