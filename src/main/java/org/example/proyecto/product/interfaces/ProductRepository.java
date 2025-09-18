package org.example.proyecto.product.interfaces;

import org.example.proyecto.product.exceptions.InvalidProductException;
import org.example.proyecto.product.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
   List<Product> findAll();

   Optional<Product> findById(Long id);

   void save(Product product);

   void delete(Long id);

   void update(Optional<Product> product);

   boolean existsById(Long id);
}
