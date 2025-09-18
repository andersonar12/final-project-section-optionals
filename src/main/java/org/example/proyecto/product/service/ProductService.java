package org.example.proyecto.product.service;

import org.example.proyecto.product.exceptions.InvalidProductException;
import org.example.proyecto.product.exceptions.ProductNotFoundException;
import org.example.proyecto.product.interfaces.ProductRepository;
import org.example.proyecto.product.model.Product;

import java.util.List;
import java.util.Optional;

public class ProductService {
   private final ProductRepository productRepository;

   public ProductService(ProductRepository productRepository) {
      this.productRepository = productRepository;
   }

   public List<Product> getAllProducts() throws InvalidProductException {
      return productRepository.findAll();
   }

   public Optional<Product> getProductById(Long id) {
      return productRepository.findById(id);
   }

   public void saveProduct(Product product) throws InvalidProductException {
      ProductValidator.validate(product);
      if (!productRepository.existsById(product.getId())) {

         productRepository.save(product);
      } else {
         throw new InvalidProductException("El producto con id " + product.getId() + " ya existe");
      }
   }

   public void deleteProduct(Long id) throws ProductNotFoundException {
      Optional<Product> optionalProduct = productRepository.findById(id);
      if (optionalProduct.isPresent()) {
         productRepository.delete(id);
         System.out.println("El producto con id " + id + " ha sido eliminado");
      } else {
         throw new ProductNotFoundException("El producto con id " + id + " no existe");
      }
   }

   public void updateProduct(Product product) throws ProductNotFoundException, InvalidProductException {
      ProductValidator.validate(product);
      Optional<Product> optionalProduct = productRepository.findById(product.getId());
      if (optionalProduct.isPresent()) {
         productRepository.update(optionalProduct);
         System.out.println("El producto con id " + product.getId() + " ha sido actualizado");
      } else {
         throw new ProductNotFoundException("El producto con id " + product.getId() + " no existe");
      }
   }
}
