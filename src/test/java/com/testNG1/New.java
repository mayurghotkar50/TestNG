package com.testNG1;

import org.testng.annotations.Test;

public class New {
  @Test
  public void f() {
	  System.out.println("first testNG");
  }
  
  //without priority it is run base on first check method name it start from capital letter
  //then execute as per sequence A to Z and then a to z small character
  
  @Test
  public void F() {
	  System.out.println("new");

	  
  }
}
