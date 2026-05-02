package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;

public class ClientDemo {

    public static void main(String[] args) {
        Long supplierId = insertSupplier();
        updateSupplier(supplierId, "KLEF Supplies Pvt Ltd", "ACTIVE");
        HibernateUtil.shutdown();
    }

    private static Long insertSupplier() {
        Supplier supplier = new Supplier(
                "KLEF Supplies",
                "Office and industrial supply vendor",
                LocalDate.now(),
                "PENDING",
                "+91-9876543210",
                "contact@klefsupplies.com",
                "6-1-50, Kakinada, Andhra Pradesh"
        );

        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(supplier);
            transaction.commit();
            System.out.println("Inserted Supplier: " + supplier);
            return supplier.getId();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }

    private static void updateSupplier(Long id, String updatedName, String updatedStatus) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Supplier supplier = session.get(Supplier.class, id);
            if (supplier == null) {
                System.out.println("Supplier with ID " + id + " not found.");
            } else {
                supplier.setName(updatedName);
                supplier.setStatus(updatedStatus);
                session.merge(supplier);
                transaction.commit();
                System.out.println("Updated Supplier: " + supplier);
            }
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }
}
