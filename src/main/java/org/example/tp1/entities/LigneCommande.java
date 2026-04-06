package org.example.tp1.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class LigneCommande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantite;

    // relation avec Product
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    // relation avec Panier
    @ManyToOne
    @JsonBackReference
    @JoinColumn(name = "panier_id")
    private Panier panier;

    public LigneCommande() {}

    public Long getId() { return id; }

    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public Panier getPanier() { return panier; }
    public void setPanier(Panier panier) { this.panier = panier; }
}