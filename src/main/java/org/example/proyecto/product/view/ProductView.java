package org.example.proyecto.product.view;

import org.example.proyecto.product.controller.ProductController;
import org.example.proyecto.product.exceptions.InvalidProductException;
import org.example.proyecto.product.exceptions.ProductNotFoundException;
import org.example.proyecto.product.model.Product;
import org.example.proyecto.product.model.ProductCategory;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class ProductView {
   private final ProductController productController;
   private final Scanner scanner;

   public ProductView(ProductController productController) {
      this.productController = productController;
      this.scanner = new Scanner(System.in);
   }

   public void showMenu() {
      while (true) {
         System.out.println("\n Menu seleccione una opcion");
         System.out.println("1. Agregar producto");
         System.out.println("2. Mostrar productos");
         System.out.println("3. Buscar producto por id");
         System.out.println("4. Eliminar producto por id");
         System.out.println("5. Mostrar producto por id");
         System.out.println("6. Salir");
         System.out.println("Opcion: ");

         int option = scanner.nextInt();
         scanner.nextLine();

         switch (option) {
            case 1 -> addProduct();
            case 2 -> showAllProducts();
            case 3 -> findProductById();
            case 4 -> deleteProduct();
            case 5 -> updateProduct();
            case 6 -> {
               scanner.close();
               return;
            }

         }
      }
   }

   public void addProduct() {
      try {
         Long id = readValidLong("Ingrese el id del producto: ", 0);
         String name = readNotEmptyString("Ingrese el nombre del producto: ");
         double prince = readValidDouble("Ingrese el precio del producto: ", 10);
         int stock = readValidInteger("Ingrese el stock del producto: ", 1);
         String categoryString = readNotEmptyString("Ingrese la categoria del producto: \n (Electronica, Ropa, Alimentos, Otros)");
         ProductCategory category = ProductCategory.valueOf(categoryString.trim().toUpperCase());

         Product product = new Product(id, name, prince, stock, category);
         productController.addProduct(product);
      } catch (InvalidProductException e) {
         System.out.println(e.getMessage());
      }
   }

   private void showAllProducts() {
      try {
         List<Product> products = productController.getAllProducts();
         products.forEach(this::showProduct);
      } catch (InvalidProductException e) {
         throw new RuntimeException(e);
      }
   }

   private void findProductById() {
      try {
         Long id = readValidLong("Ingrese el id del producto: ", 0);
         Optional<Product> product = productController.getProductById(id);
         product.ifPresentOrElse(
            this::showProduct,
            () -> System.out.println("El producto con id " + id + " no existe")
         );
      } catch (InvalidProductException e) {
         System.out.println(e.getMessage());
      }
   }

   private void updateProduct() {
      try {
         Long id = readValidLong("Ingrese el id del producto: ", 0);
         Optional<Product> product = productController.getProductById(id);
         
         if (product.isPresent()) {
             System.out.println("Producto a modificar: ");
             Product productToUpdate = product.get();
             showProduct(productToUpdate);

             System.out.println("Seleccione el campo a modificar: ");
             System.out.println("1. Nombre");
             System.out.println("2. Precio");
             System.out.println("3. Stock");
             System.out.println("4. Categoria");
             System.out.println("5. TODOS");

             int option = scanner.nextInt();
             scanner.nextLine();

             switch (option) {
                case 1:
                    product.get().setName(readNotEmptyString("Ingrese el nuevo nombre del producto: "));
                    break;
                case 2:
                    product.get().setPrice(readValidDouble("Ingrese el nuevo precio del producto: ", 0));
                    break;
                case 3:
                    product.get().setStock(readValidInteger("Ingrese el nuevo stock del producto: ", 0));
                    break;
                case 4: {
                    String categoryString = readNotEmptyString("Ingrese la nueva categoria del producto: \n (Electronica, Ropa, Alimentos, Otros)");
                    product.get().setCategory(ProductCategory.valueOf(categoryString.trim().toUpperCase()));
                    break;
                }
                case 5: {
                    product.get().setName(readNotEmptyString("Ingrese el nuevo nombre del producto: "));
                    product.get().setPrice(readValidDouble("Ingrese el nuevo precio del producto: ", 0));
                    product.get().setStock(readValidInteger("Ingrese el nuevo stock del producto: ", 0));
                    String categoryString = readNotEmptyString("Ingrese la nueva categoria del producto: \n (Electronica, Ropa, Alimentos, Otros)");
                    product.get().setCategory(ProductCategory.valueOf(categoryString.trim().toUpperCase()));
                    break;
                }
             }

             productController.updateProduct(productToUpdate);
         } else {
             System.out.println("El producto no se encuentra en la BD");
         }
      } catch (ProductNotFoundException | InvalidProductException e) {
         System.out.println(e.getMessage());
      }
   }

   private void deleteProduct(){
      long id = readValidLong("Ingrese el id del producto: ", 0);
      try {
         productController.removeProduct(id);
      } catch (ProductNotFoundException | InvalidProductException e) {
         System.out.println(e.getMessage());
      }
   }

   private void showProduct(Product product) {
      System.out.println("\n Producto:");
      System.out.println("Id: " + product.getId());
      System.out.println("Nombre: " + product.getName());
      System.out.println("Precio: " + product.getPrice());
      System.out.println("Stock: " + product.getStock());
      System.out.println("Categoria: " + product.getCategory());
      System.out.println("--------------------------");
   }

   private String readNotEmptyString(String message) {
      String input;
      do {
         System.out.println(message);
         input = scanner.nextLine().trim();
         if (input.length() < 3) {
            System.out.println("El campo no puede ser vacio o el nombre es muy corto");
         }
      } while (input.length() < 3);
      return input;
   }

   private long readValidLong(String message, long min) {
      long value;
      do {
         System.out.println(message);
         String input = scanner.nextLine().trim();
         try {

            value = Long.parseLong(input);

            if (value < min) {
               System.out.println("El valor debe ser menos " + min);
               continue;
            }
            return value;
         } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
         }
      } while (true);
   }

   private int readValidInteger(String message, long min) {
      int value;
      do {
         System.out.println(message);
         String input = scanner.nextLine().trim();
         try {

            value = Integer.parseInt(input);

            if (value < min) {
               System.out.println("El valor debe ser menos " + min);
               continue;
            }
            return value;
         } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
         }
      } while (true);
   }

   private double readValidDouble(String message, long min) {
      double value;
      do {
         System.out.println(message);
         String input = scanner.nextLine().trim();
         try {

            value = Double.parseDouble(input);

            if (value < min) {
               System.out.println("El valor debe ser menos " + min);
               continue;
            }
            return value;
         } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
         }
      } while (true);

   }
}
