package com.tnsif.dependencyinjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MathsExam {

    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        // Setter injection
        Student arun = context.getBean("arun", Student.class);
        Student deepa = context.getBean("deepa", Student.class);

        arun.showInfo();
        deepa.showInfo();

        // Constructor injection
        Student1 vignesh = context.getBean("vignesh", Student1.class);
        Student1 meena = context.getBean("meena", Student1.class);

        vignesh.showInfo();
        meena.showInfo();

        ((ClassPathXmlApplicationContext) context).close();
    }
}
