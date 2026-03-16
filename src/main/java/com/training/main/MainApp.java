package com.training.main;

import com.training.entity.Student;
import com.training.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext xmlContext = new ClassPathXmlApplicationContext("applicationContext.xml");

        Student s1 = (Student) xmlContext.getBean("xmlStudent");
        System.out.println("Constructor Injection (XML): " + s1);

        Student s2 = (Student) xmlContext.getBean("xmlStudentSetter");
        System.out.println("Setter Injection (XML): " + s2);

        ApplicationContext annotationContext = new AnnotationConfigApplicationContext(AppConfig.class);

        Student s3 = (Student) annotationContext.getBean("annotationStudent");
        System.out.println("Annotation Config: " + s3);
    }
}
