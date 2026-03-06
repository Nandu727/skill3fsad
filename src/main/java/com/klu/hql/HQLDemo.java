package com.klu.hql;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.klu.entity.products;
import com.klu.util.ProductUtil;

public class HQLDemo {

    public static void main(String[] args) {

        Session s = ProductUtil.getSessionFactory().openSession();

        // ---------------------------
        // Sorting
        // ---------------------------
        Query<products> q1 =
                s.createQuery("from products order by price desc", products.class);

        List<products> list1 = q1.list();

        System.out.println("Sorting (Price Desc):");

        for(products p : list1) {
            System.out.println(p);
        }


        // ---------------------------
        // Pagination
        // ---------------------------
        Query<products> q2 =
                s.createQuery("from products", products.class);

        q2.setFirstResult(0);
        q2.setMaxResults(2);

        List<products> list2 = q2.list();

        System.out.println("Pagination (First 2 Records):");

        for(products p : list2) {
            System.out.println(p);
        }


        // ---------------------------
        // Aggregate Functions
        // ---------------------------
        Query<Long> q3 =
                s.createQuery("select count(*) from products", Long.class);

        Long count = q3.uniqueResult();

        System.out.println("Total Products = " + count);

        s.close();
    }
}