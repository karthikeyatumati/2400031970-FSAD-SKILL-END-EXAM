package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Hospital h = new Hospital("Apollo", "Multi-speciality Hospital", new Date(), "Active");
        session.save(h);

        tx.commit();
        System.out.println("Record Inserted with ID: " + h.getId());
        session.close();

        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Hospital retrieved = session2.get(Hospital.class, h.getId());

        if (retrieved != null) 
        {
            System.out.println("ID: " + retrieved.getId());
            System.out.println("Name: " + retrieved.getName());
            System.out.println("Description: " + retrieved.getDescription());
            System.out.println("Date: " + retrieved.getDate());
            System.out.println("Status: " + retrieved.getStatus());
        } 
        else 
        {
            System.out.println("Record not found");
        }

        session2.close();
    }
}
