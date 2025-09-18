package org.example.proyecto;

import org.example.proyecto.product.controller.ProductController;
import org.example.proyecto.product.interfaces.ProductRepository;
import org.example.proyecto.product.repository.ProductRepositoryServices;
import org.example.proyecto.product.service.ProductService;
import org.example.proyecto.product.view.ProductView;

public class Main {
   public static void main(String[] args) {
      ProductRepository productRepository = new ProductRepositoryServices();
      ProductService productService = new ProductService(productRepository);
      ProductController productController = new ProductController(productService);
      ProductView view = new ProductView(productController);

      view.showMenu();
   }
}