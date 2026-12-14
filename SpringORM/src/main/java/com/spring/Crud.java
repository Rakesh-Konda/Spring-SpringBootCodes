package com.spring;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional
public class Crud {

    @Autowired
    private SessionFactory sessionFactory;

    public void execute() {

        Session session = sessionFactory.getCurrentSession();

        // INSERT
//        Student s = new Student(102, "Rahul","Hyderabad");
//
//        session.merge(s);

//        // GET
    Student st =session.find(Student.class, 102);
//
        System.out.println(st);
//
//        // UPDATE
//        st.setCity("Bangalore");
//
//        session.merge(st);
//
//        // GET ALL
//        List<Student> list =session.createQuery( "from Student", Student.class)
//                       												.list();
//
//        list.forEach(System.out::println);
//
//        // DELETE
//      session.remove(st);
    }
}