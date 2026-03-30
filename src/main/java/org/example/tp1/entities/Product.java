package org.example.tp1.entities;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;



    @Entity
    public class Product {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;
        private double price;
        private String description;

        @ManyToOne
        @JsonBackReference
        private Category category;

        @ManyToOne

        private Supplier supplier;

        // Constructors
        public Product() {}

        public Product(String name, double price, String description) {
            this.name = name;
            this.price = price;
            this.description = description;
        }

        // Getters & Setters
        public Long getId() { return id; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public Category getCategory() { return category; }
        public void setCategory(Category category) { this.category = category; }

        public Supplier getSupplier() {
            return supplier;
        }

        public void setSupplier(Supplier supplier) {
            this.supplier = supplier;
        }
    }

