package com.klf.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory =
        new Configuration().configure().buildSessionFactory();

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        Inventory inv =
        new Inventory("Laptop","Dell Laptop",new Date(),"Available");

        session.save(inv);

        tx.commit();

        System.out.println("Record Inserted");

        session.beginTransaction();

        Inventory obj = session.get(Inventory.class,3);

        if(obj!=null){
           session.delete(obj);
           System.out.println("Record Deleted");
        }

        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}