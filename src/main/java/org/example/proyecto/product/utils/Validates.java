package org.example.proyecto.product.utils;

import org.example.proyecto.product.exceptions.InvalidProductException;

public class Validates {
   public static <T extends Number>void validateNumber(T value, String message) throws InvalidProductException {
      if(value == null) {
         throw new InvalidProductException(message);
      }
   }

   public static <T> void validateObject(T object, String message) throws InvalidProductException {
      if (object == null){
         throw new InvalidProductException(message);
      }
   }

   public static void validateText(String txt, String message) throws InvalidProductException {
      if (txt == null || txt.trim().isEmpty()) {
         throw new InvalidProductException(message);
      }
   }
}
