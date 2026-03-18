package com.fsad.hibernate;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private double price;

    @Column(nullable = false)
    private int quantity;

    public Product() {}

    public Product(String name, String description, double price, int quantity) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId()             { return id; }
    public String getName()        { return name; }
    public String getDescription() { return description; }
    public double getPrice()       { return price; }
    public int getQuantity()       { return quantity; }

    public void setId(int id)                  { this.id = id; }
    public void setName(String name)           { this.name = name; }
    public void setDescription(String d)       { this.description = d; }
    public void setPrice(double price)         { this.price = price; }
    public void setQuantity(int quantity)      { this.quantity = quantity; }

    @Override
    public String toString() {
        return "Product{id=" + id + ", name=" + name
                + ", price=" + price + ", qty=" + quantity + "}";
    }
}
