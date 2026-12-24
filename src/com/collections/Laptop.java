package com.collections;

public class Laptop {
	
	private String model;
	private String brand;
	private String color;
	private double price;
	
	@Override
	public String toString() {
		return "Laptop [model=" + model + ", brand=" + brand + ", color=" + color + ", price=" + price + "]";
	}

	public Laptop(String model, String brand, String color, double price) {
		this.model = model;
		this.brand = brand;
		this.color = color;
		this.price = price;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

}
