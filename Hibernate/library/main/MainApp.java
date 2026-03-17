package com.library.main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.library.entity.User;
import com.library.util.HibernateUtil;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        User u1 = new User("Rahul", "rahul@gmail.com");
        User u2 = new User("Amit", "amit@gmail.com");
        User u3 = new User("Priya", "priya@gmail.com");
        User u4 = new User("Suman", "suman@gmail.com");
        User u5 = new User("Ravi", "ravi@gmail.com");
        User u6 = new User("Neha", "neha@gmail.com");
        User u7 = new User("Arjun", "arjun@gmail.com");
        User u8 = new User("Pooja", "pooja@gmail.com");
        User u9 = new User("Karan", "karan@gmail.com");
        User u10 = new User("Anjali", "anjali@gmail.com");

        session.save(u1);
        session.save(u2);
        session.save(u3);
        session.save(u4);
        session.save(u5);
        session.save(u6);
        session.save(u7);
        session.save(u8);
        session.save(u9);
        session.save(u10);

        tx.commit();
        session.close();

        System.out.println("10 Student Records Inserted Successfully");

    }
}