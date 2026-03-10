package com.klu.fsadexam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(DDelivery.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT RECORD
        DDelivery d = new DDelivery();
        d.setName("Amazon Parcel");
        d.setDate("2026-03-10");
        d.setStatus("Delivered");
        d.setLocation("Hyderabad");
        d.setAmount(1200);

        session.save(d);

        System.out.println("Delivery Record Inserted Successfully");

        tx.commit();

        // DELETE RECORD USING HQL WITH POSITIONAL PARAMETER

        session = sf.openSession();
        tx = session.beginTransaction();

        int deliveryId = 1;

        Query q = session.createQuery("delete from Delivery where id=?1");
        q.setParameter(1, deliveryId);

        int result = q.executeUpdate();

        if(result > 0)
        {
            System.out.println("Record Deleted Successfully");
        }
        else
        {
            System.out.println("Record Not Found");
        }

        tx.commit();

        session.close();
        sf.close();
    }
}