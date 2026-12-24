package com.collections;

public class Mobile implements Comparable<Mobile>{
	
	 private String model;
	 private String brand;
	 private String color;
	 private double price;
	 
	 public Mobile(String model,String brand,String color,double price) {
		 this.model=model;
		 this.brand=brand;
		 this.color=color;
		 this.price=price;
	 }
	 
	 @Override
	 public String toString() {
		return "Mobile [model=" + model + ", brand=" + brand + ", color=" + color + ", price=" + price + "]";
	 }

	 @Override
	 public int compareTo(Mobile o) {
//		if(this.price < o.price) {
//			return -1;
//		}else if(this.price > o.price) {
//			return 1;
//		}else {
//			return 0;
//		}
		 return this.brand.compareTo(o.brand);
	 }
	 
	 

}
