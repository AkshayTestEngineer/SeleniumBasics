package com.automationExercise;

import org.testng.annotations.Test;

public class TestNGAnnotations {
  @Test(priority = 0, enabled =true)
  public void login() {
	  System.out.println("Login to Flipkart.");
  }
  
  @Test(priority = 5, enabled = true, dependsOnMethods = {"trackOrder"})
  public void logout() {
	  System.out.println("Logout from Flipkart.");	  
  }
  @Test(dependsOnMethods = {"login"}, priority = 1, enabled=true)
  public void addToCart() {
	  System.out.println("Add perfume to the cart.");
  }
  
  @Test(dependsOnMethods= {"addToCart"}, priority = 2, enabled= true)
  public void applyCoupon() {
	  System.out.println("Apply coupon code.");
  }
  
  @Test(dependsOnMethods = {"applyCoupon"}, priority = 3, enabled=true)
  public void payment() {
	  System.out.println("Payment is successfull.");
  }
  
  @Test(dependsOnMethods = {"payment"}, priority = 4, enabled=false)
  public void balCheck() {
	  System.out.println("Check the account balance.");
  }
  
  @Test(dependsOnMethods = {"payment"}, priority=5, enabled= true)
  public void trackOrder() {
	  System.out.println("Track the order.");
  }
}
