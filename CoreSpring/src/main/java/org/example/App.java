package org.example;
import org.example.Entity.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class App 
{
    public static  void main(String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml") ;
        Student student1= (Student)context.getBean("student1");
        student1.displayinfo();
    }
}
