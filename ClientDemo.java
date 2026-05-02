package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

public class ClientDemo {

    public static void main(String[] args) {
        SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();
        Session session = sessionFactory.openSession();

        try {
            session.beginTransaction();

            Invoice invoice1 = new Invoice("Acme Supplies", LocalDate.of(2026, 5, 2), "Pending", 1200.00);
            Invoice invoice2 = new Invoice("KLEF Training", LocalDate.of(2026, 5, 2), "Paid", 2500.00);
            Invoice invoice3 = new Invoice("Exam Services", LocalDate.of(2026, 5, 1), "Paid", 1800.00);

            session.save(invoice1);
            session.save(invoice2);
            session.save(invoice3);

            session.getTransaction().commit();

            System.out.println("\n--- All invoices using HQL (no WHERE clause) ---");
            Query<Invoice> allQuery = session.createQuery("from Invoice", Invoice.class);
            List<Invoice> allInvoices = allQuery.list();
            allInvoices.forEach(System.out::println);

            System.out.println("\n--- Invoices with status = Paid using HQL positional parameter ---");
            Query<Invoice> statusQuery = session.createQuery("from Invoice i where i.status = ?1", Invoice.class);
            statusQuery.setParameter(1, "Paid");
            List<Invoice> paidInvoices = statusQuery.list();
            paidInvoices.forEach(System.out::println);

        } finally {
            session.close();
            sessionFactory.close();
        }
    }
}
