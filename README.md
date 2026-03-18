# FullStack Skill-3 – Working with HQL: Sorting, Pagination & Aggregates

**Student:** Y. AdithyaCharan | **ID:** 2400080194

## Overview
Extends the Hibernate module from Skill-2 to perform advanced data retrieval using HQL
(Hibernate Query Language) — sorting, pagination, filtering, aggregate functions, GROUP BY,
WHERE, and LIKE pattern matching.

## Tech Stack
- Java 17
- Hibernate ORM 6.4.1
- H2 In-Memory Database
- Maven

## Project Structure
```
src/main/java/com/fsad/hibernate/
├── Product.java          # JPA Entity – id, name, description, price, quantity
├── HibernateUtil.java    # SessionFactory singleton
├── ProductDAO.java       # save product helper
└── HQLMainApp.java       # All HQL Tasks (3–9)

src/main/resources/
└── hibernate.cfg.xml     # H2 DB + Hibernate config
```

## How to Run
```bash
mvn clean compile exec:java
```

## HQL Operations Summary

| Task | Operation          | Clause                    | Purpose                    |
|------|--------------------|---------------------------|----------------------------|
| 3a   | Sort price ASC     | ORDER BY ASC              | Cheapest first             |
| 3b   | Sort price DESC    | ORDER BY DESC             | Most expensive first       |
| 4    | Sort quantity DESC | ORDER BY DESC             | Highest stock first        |
| 5a   | Pagination page 1  | setFirstResult/setMaxResults | First 3 records         |
| 5b   | Pagination page 2  | setFirstResult(3)         | Next 3 records             |
| 6a   | Count all          | COUNT(p)                  | Total product count        |
| 6d   | Min & Max price    | MIN / MAX                 | Price extremes             |
| 7    | Group by desc      | GROUP BY                  | Category-wise count        |
| 8    | Price range filter | WHERE BETWEEN             | Filter Rs.1000–20000       |
| 9    | Pattern matching   | LIKE                      | Name starts/ends/contains  |

## Expected Output
```
--- Price ASC ---
Product{id=2, name=Mouse, price=699.0, qty=50}
Product{id=7, name=USB Hub, price=899.0, qty=40}
...
Total Products: 7
Min Price: 699.0 Max Price: 55000.0
Starts with L: [Product{id=1, name=Laptop ...}]
Ends with e: [Mouse, Webcam]
Contains 'ey': [Keyboard]
Exactly 5 chars: [Mouse]
```
