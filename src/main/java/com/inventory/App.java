package com.inventory;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class App {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        // INSERT
        Transaction tx = session.beginTransaction();

        Product p1 = new Product("Laptop","Dell laptop",55000,10);
        Product p2 = new Product("Keyboard","Mechanical keyboard",2000,25);

        session.persist(p1);
        session.persist(p2);

        tx.commit();

        // READ
        session.beginTransaction();
        Product product = session.get(Product.class,1);
        System.out.println("Product name: "+product.getName());
        session.getTransaction().commit();

        // UPDATE
        session.beginTransaction();
        product.setPrice(52000);
        session.update(product);
        session.getTransaction().commit();

        // DELETE
        session.beginTransaction();
        Product deleteProduct = session.get(Product.class,2);
        session.remove(deleteProduct);
        session.getTransaction().commit();

        session.close();
    }
}