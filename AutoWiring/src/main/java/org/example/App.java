package org.example;

import org.example.Entity.Car;
import org.example.Entity.Engine;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml") ;
        Engine eng =context.getBean("BMWengine", Engine.class);
        Car car=context.getBean("Car", Car.class);
        car.Selfstart();
    }
}
