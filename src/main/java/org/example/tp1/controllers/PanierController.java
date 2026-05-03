package org.example.tp1.controllers;

import org.example.tp1.entities.*;
import org.example.tp1.repositories.*;
import org.example.tp1.services.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/panier")
@CrossOrigin("*")
public class PanierController {

    private final PanierRepository panierRepository;
    private final LigneCommandeRepository ligneCommandeRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final EmailService emailService;

    public PanierController(PanierRepository panierRepository,
                            LigneCommandeRepository ligneCommandeRepository,
                            ProductRepository productRepository,
                            UserRepository userRepository,
                            EmailService emailService) {

        this.panierRepository = panierRepository;
        this.ligneCommandeRepository = ligneCommandeRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.emailService = emailService;
    }

    // ✅ CREATE PANIER
    @PostMapping
    public Panier createPanier() {
        return panierRepository.save(new Panier());
    }

    // ✅ ADD PRODUCT
    @PostMapping("/{panierId}/add/{productId}")
    public LigneCommande addProduct(@PathVariable Long panierId,
                                    @PathVariable Long productId,
                                    @RequestParam int quantite) {

        Panier panier = panierRepository.findById(panierId)
                .orElseThrow(() -> new RuntimeException("Panier not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        LigneCommande ligne = new LigneCommande();
        ligne.setPanier(panier);
        ligne.setProduct(product);
        ligne.setQuantite(quantite);

        return ligneCommandeRepository.save(ligne);
    }

    // ✅ GET PANIER
    @GetMapping("/{id}")
    public Panier getPanier(@PathVariable Long id) {
        return panierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Panier not found"));
    }

    // ✅ UPDATE QUANTITE
    @PutMapping("/ligne/{ligneId}")
    public LigneCommande updateQuantite(@PathVariable Long ligneId,
                                        @RequestParam int quantite) {

        LigneCommande ligne = ligneCommandeRepository.findById(ligneId)
                .orElseThrow(() -> new RuntimeException("Ligne not found"));

        ligne.setQuantite(quantite);
        return ligneCommandeRepository.save(ligne);
    }

    // ✅ DELETE LIGNE COMMANDE
    @DeleteMapping("/ligne/{ligneId}")
    public void deleteLigne(@PathVariable Long ligneId) {
        ligneCommandeRepository.deleteById(ligneId);
    }

    // ✅ DELETE PANIER
    @DeleteMapping("/{panierId}")
    public void deletePanier(@PathVariable Long panierId) {
        panierRepository.deleteById(panierId);
    }


    @PostMapping("/{panierId}/checkout/{userId}")
    public String checkout(@PathVariable Long panierId,
                           @PathVariable Long userId) {

        Panier panier = panierRepository.findById(panierId)
                .orElseThrow(() -> new RuntimeException("Panier not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (panier.getLignes() == null || panier.getLignes().isEmpty()) {
            throw new RuntimeException("Panier vide");
        }

        double total = panier.getLignes().stream()
                .mapToDouble(l -> l.getQuantite() * l.getProduct().getPrice())
                .sum();

        // ✅ envoyer email au client
        emailService.sendOrderConfirmation(user.getEmail(), total);

        panier.getLignes().clear();
        panierRepository.save(panier);

        return "Commande validée + email envoyé";
    }
}