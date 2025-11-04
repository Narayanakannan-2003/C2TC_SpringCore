package com.tnsif.Springiocid;

import java.util.ArrayList;
public class cart {
 
 // List to store multiple Product objects
 private ArrayList<product> productList;

 /**
  * Getter method to retrieve the list of products in the cart.
  * @return ArrayList of Product objects.
  */
 public ArrayList<product> getProductList() {
     return productList==null ? new ArrayList<>():productList;
 }

 /**
  * Setter method to inject the list of products into the cart.
  * This method is used by Spring when autowire="byName".
  * @param productList ArrayList of Product objects to be set in the cart.
  */
 public void setProductList(ArrayList<product> productList) {
     this.productList = productList;
 }
}
