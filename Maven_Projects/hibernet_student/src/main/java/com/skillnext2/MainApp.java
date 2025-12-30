package com.skillnext2;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.skillnext2.model.Student;
import com.skillnext2.util.HibernateUtil;

public class MainApp {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Insert
        Student s1 = new Student("Alice", 20);
        session.save(s1);

        // Update
        s1.setAge(21);
        session.update(s1);

        // Delete
        // session.delete(s1);

        tx.commit();
        session.close();

        System.out.println("Operations performed successfully!");
    }
}