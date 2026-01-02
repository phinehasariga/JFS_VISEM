package com.skillnext2;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.skillnext2.model.Employee;
import com.skillnext2.util.HibernateUtil;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Employee emp = new Employee("Rahul", 45000);
        session.persist(emp);

        tx.commit();
        session.close();

        System.out.println("Employee saved successfully!");
    }
}