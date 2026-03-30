package org.example.tp1.controllers;

import org.example.tp1.entities.Category;
import org.example.tp1.entities.Product;
import org.example.tp1.entities.Supplier;
import org.example.tp1.repositories.CategoryRepository;
import org.example.tp1.repositories.ProductRepository;
import org.example.tp1.repositories.SupplierRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final SupplierRepository supplierRepository;

    public ProductController(ProductRepository productRepository,
                             CategoryRepository categoryRepository,
                             SupplierRepository supplierRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.supplierRepository = supplierRepository;
    }

    // ✅ CREATE avec category seulement
    @PostMapping("/{categoryId}")
    public Product createWithCategory(@PathVariable Long categoryId,
                                      @RequestBody Product product) {

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        product.setCategory(category);
        return productRepository.save(product);
    }

    // ✅ CREATE avec category + supplier
    @PostMapping("/{categoryId}/{supplierId}")
    public Product createWithCategoryAndSupplier(@PathVariable Long categoryId,
                                                 @PathVariable Long supplierId,
                                                 @RequestBody Product product) {

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Supplier supplier = supplierRepository.findById(supplierId)
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        product.setCategory(category);
        product.setSupplier(supplier);

        return productRepository.save(product);
    }

    // ✅ READ ALL
    @GetMapping
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    // ✅ READ ONE
    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id,
                          @RequestBody Product newProduct) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setName(newProduct.getName());
        product.setPrice(newProduct.getPrice());
        product.setDescription(newProduct.getDescription());

        return productRepository.save(product);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productRepository.deleteById(id);
    }
}