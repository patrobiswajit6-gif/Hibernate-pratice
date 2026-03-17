package com.order;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.List;
import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Order.class)
                .buildSessionFactory();
        Session session = factory.openSession();
        session.beginTransaction();
        System.out.println("Enter Customer Name:");
        String s1 = sc.nextLine();
        Query<Order> query = session.createQuery("from Order", Order.class);
        List<Order> orders = query.list();
        System.out.println("\nMatching Orders:\n");
        for(Order o : orders){
            String s2 = o.getCustomer();
            if(s1.equals(s2)){
                System.out.println("Order ID : " + o.getId());
                System.out.println("Customer : " + o.getCustomer());
                System.out.println("Product  : " + o.getProduct());
                System.out.println("Amount   : " + o.getAmount());
            }
        }
        session.getTransaction().commit();
        session.close();
        factory.close();
    }
}