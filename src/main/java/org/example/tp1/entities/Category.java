package org.example.tp1.entities;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.List;



    @Entity
    public class Category {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;

        @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
        @JsonManagedReference
        private List<Product> products;

        // Constructors
        public Category() {}

        public Category(String name) {
            this.name = name;
        }

        // Getters & Setters
        public Long getId() { return id; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public List<Product> getProducts() { return products; }
        public void setProducts(List<Product> products) { this.products = products; }
    }

