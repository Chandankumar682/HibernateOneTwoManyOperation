package com.kodnest.HibernateOneToManyMapping;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	
    	Student s2 = new Student("Rohani", "Rohani@hbd.com", 99999999);
    	
        // Create Courses
        Courses c1 = new Courses("Html", s2);
        Courses c2 = new Courses("JS", s2);
        Courses c3 = new Courses("CSS", s2);

        // Set courses list in student
        List<Courses> list = new ArrayList<>();
        list.add(c1);
        list.add(c2);
        list.add(c3);

        s2.setCourses(list);
    	
    	
    	//Step 1
        Configuration conf =  new Configuration().configure("hibernate.cfg.xml");
         
        //Step 2
        SessionFactory factory = conf.buildSessionFactory();
        
        //Step 3
        Session session = factory.openSession();
        
        //Step 4
        Transaction transaction = session.beginTransaction();
        
        //Step 5
        session.persist(s2); 
       
        
        //Step 6
        transaction.commit();
        
        //Step 7
        session.close();
        factory.close();
    }
}
