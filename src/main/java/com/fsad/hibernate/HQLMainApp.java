package com.fsad.hibernate;

import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;

public class HQLMainApp {

    public static void main(String[] args) {

        // ── Task 2: Insert 7 product records ──────────────────────────────
        ProductDAO dao = new ProductDAO();
        dao.saveProduct(new Product("Laptop",     "Electronics", 55000.0, 10));
        dao.saveProduct(new Product("Mouse",      "Electronics",   699.0, 50));
        dao.saveProduct(new Product("Keyboard",   "Electronics",  2999.0, 30));
        dao.saveProduct(new Product("Monitor",    "Electronics", 18000.0,  8));
        dao.saveProduct(new Product("Headphones", "Electronics",  3500.0, 25));
        dao.saveProduct(new Product("Webcam",     "Electronics",  2200.0, 15));
        dao.saveProduct(new Product("USB Hub",    "Accessories",   899.0, 40));

        Session session = HibernateUtil.getSessionFactory().openSession();

        // ── Task 3a: Sort by price ASC ────────────────────────────────────
        String hqlAsc = "FROM Product p ORDER BY p.price ASC";
        Query<Product> qAsc = session.createQuery(hqlAsc, Product.class);
        List<Product> ascList = qAsc.getResultList();
        System.out.println("--- Price ASC ---");
        ascList.forEach(System.out::println);

        // ── Task 3b: Sort by price DESC ───────────────────────────────────
        String hqlDesc = "FROM Product p ORDER BY p.price DESC";
        Query<Product> qDesc = session.createQuery(hqlDesc, Product.class);
        List<Product> descList = qDesc.getResultList();
        System.out.println("--- Price DESC ---");
        descList.forEach(System.out::println);

        // ── Task 4: Sort by quantity DESC ─────────────────────────────────
        String hqlQty = "FROM Product p ORDER BY p.quantity DESC";
        Query<Product> qQty = session.createQuery(hqlQty, Product.class);
        List<Product> qtyList = qQty.getResultList();
        System.out.println("--- Quantity DESC ---");
        qtyList.forEach(System.out::println);

        // ── Task 5a: Pagination – Page 1 (first 3) ────────────────────────
        String hqlPage = "FROM Product p ORDER BY p.id ASC";
        Query<Product> page1 = session.createQuery(hqlPage, Product.class);
        page1.setFirstResult(0);
        page1.setMaxResults(3);
        List<Product> firstPage = page1.getResultList();
        System.out.println("--- Page 1 (Products 1-3) ---");
        firstPage.forEach(System.out::println);

        // ── Task 5b: Pagination – Page 2 (next 3) ────────────────────────
        Query<Product> page2 = session.createQuery(hqlPage, Product.class);
        page2.setFirstResult(3);
        page2.setMaxResults(3);
        List<Product> secondPage = page2.getResultList();
        System.out.println("--- Page 2 (Products 4-6) ---");
        secondPage.forEach(System.out::println);

        // ── Task 6a: COUNT all products ───────────────────────────────────
        Long total = session.createQuery(
                "SELECT COUNT(p) FROM Product p", Long.class).getSingleResult();
        System.out.println("Total Products: " + total);

        // ── Task 6b: COUNT in-stock products ──────────────────────────────
        Long inStock = session.createQuery(
                "SELECT COUNT(p) FROM Product p WHERE p.quantity > 0",
                Long.class).getSingleResult();
        System.out.println("In-Stock Products: " + inStock);

        // ── Task 6c: COUNT grouped by description ─────────────────────────
        String hqlGrpCount =
                "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description";
        List<Object[]> grpCount =
                session.createQuery(hqlGrpCount, Object[].class).getResultList();
        grpCount.forEach(row -> System.out.println(row[0] + " -> " + row[1]));

        // ── Task 6d: MIN and MAX price ────────────────────────────────────
        Double minP = session.createQuery(
                "SELECT MIN(p.price) FROM Product p", Double.class).getSingleResult();
        Double maxP = session.createQuery(
                "SELECT MAX(p.price) FROM Product p", Double.class).getSingleResult();
        System.out.println("Min Price: " + minP + " Max Price: " + maxP);

        // ── Task 7: GROUP BY description ──────────────────────────────────
        String hqlGroup =
                "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description";
        List<Object[]> grouped =
                session.createQuery(hqlGroup, Object[].class).getResultList();
        System.out.println("--- Products Grouped by Description ---");
        for (Object[] row : grouped) {
            System.out.println("Description: " + row[0] + " | Count: " + row[1]);
        }

        // ── Task 8: WHERE price BETWEEN 1000 and 20000 ───────────────────
        String hqlRange =
                "FROM Product p WHERE p.price BETWEEN :minPrice AND :maxPrice";
        Query<Product> rangeQuery = session.createQuery(hqlRange, Product.class);
        rangeQuery.setParameter("minPrice", 1000.0);
        rangeQuery.setParameter("maxPrice", 20000.0);
        List<Product> rangeList = rangeQuery.getResultList();
        System.out.println("--- Products between Rs.1000 and Rs.20000 ---");
        rangeList.forEach(System.out::println);

        // ── Task 9a: LIKE – starts with 'L' ──────────────────────────────
        List<Product> startL = session.createQuery(
                "FROM Product p WHERE p.name LIKE 'L%'",
                Product.class).getResultList();
        System.out.println("Starts with L: " + startL);

        // ── Task 9b: LIKE – ends with 'e' ────────────────────────────────
        List<Product> endE = session.createQuery(
                "FROM Product p WHERE p.name LIKE '%e'",
                Product.class).getResultList();
        System.out.println("Ends with e: " + endE);

        // ── Task 9c: LIKE – contains 'ey' ────────────────────────────────
        List<Product> containsEy = session.createQuery(
                "FROM Product p WHERE p.name LIKE '%ey%'",
                Product.class).getResultList();
        System.out.println("Contains 'ey': " + containsEy);

        // ── Task 9d: LIKE – exactly 5 characters ─────────────────────────
        List<Product> len5 = session.createQuery(
                "FROM Product p WHERE p.name LIKE '_____'",
                Product.class).getResultList();
        System.out.println("Exactly 5 chars: " + len5);

        session.close();
        HibernateUtil.shutdown();
    }
}
