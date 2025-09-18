package org.example.proyecto.product.controller;

import org.example.proyecto.product.exceptions.InvalidProductException;
import org.example.proyecto.product.model.Product;
import org.example.proyecto.product.service.ProductService;
import org.example.proyecto.product.utils.Validates;

import java.util.List;
import java.util.Optional;

public class ProductController {
   private final ProductService productSevice;

   public ProductController(ProductService productSevice) {
      this.productSevice = productSevice;
   }

   public void addProduct(Product product) throws InvalidProductException {
      Validates.validateObject(product, "El producto no puede ser nulo");
      productSevice.saveProduct(product);
   }

   public void removeProduct(Long id) throws InvalidProductException {
      Validates.validateNumber(id, "El id no puede ser nulo");
      productSevice.deleteProduct(id);
   }

   public List<Product> getAllProducts() throws InvalidProductException {
      return productSevice.getAllProducts();
   }

   public void updateProduct(Product product) throws InvalidProductException {
      productSevice.updateProduct(product);
   }

   public Optional<Product> getProductById(Long id) throws InvalidProductException {
      Validates.validateNumber(id, "El id no puede ser nulo");
      return productSevice.getProductById(id);
   }


}
