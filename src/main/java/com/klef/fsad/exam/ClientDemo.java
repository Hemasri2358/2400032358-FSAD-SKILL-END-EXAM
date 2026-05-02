package com.klef.fsad.exam;

import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Vehicle v = new Vehicle("Car", "Four Wheeler", new Date(), "Available");
        session.save(v);

        tx.commit();
        session.close();

        System.out.println("Inserted ID: " + v.getId());

        Session session2 = sf.openSession();
        Transaction tx2 = session2.beginTransaction();

        Vehicle obj = session2.get(Vehicle.class, v.getId());

        if (obj != null) {
            obj.setName("Updated Car");
            obj.setStatus("Not Available");
            session2.update(obj);
        }

        tx2.commit();
        session2.close();

        sf.close();
    }
}