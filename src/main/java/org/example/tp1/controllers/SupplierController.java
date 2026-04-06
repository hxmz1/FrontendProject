package org.example.tp1.controllers;

import org.example.tp1.entities.Supplier;
import org.example.tp1.repositories.SupplierRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin("*")
@RestController
@RequestMapping("/suppliers")
public class SupplierController {

    private final SupplierRepository supplierRepository;

    public SupplierController(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }


    @PostMapping
    public Supplier create(@RequestBody Supplier supplier) {
        return supplierRepository.save(supplier);
    }


    @GetMapping
    public List<Supplier> getAll() {
        return supplierRepository.findAll();
    }


    @GetMapping("/{id}")
    public Supplier getById(@PathVariable Long id) {
        return supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found"));
    }

    // UPDATE
    @PutMapping("/{id}")
    public Supplier update(@PathVariable Long id,
                           @RequestBody Supplier newSupplier) {

        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        supplier.setName(newSupplier.getName());
        supplier.setEmail(newSupplier.getEmail());
        supplier.setPhone(newSupplier.getPhone());

        return supplierRepository.save(supplier);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        supplierRepository.deleteById(id);
    }}
