package org.example.Entity;

import org.springframework.stereotype.Component;

@Component("student")
public class Student {

    public void display(){
        System.out.println("object loaded ");
    }
}
