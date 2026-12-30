package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestLaptop {

	public static void main(String[] args) {
		
		Laptop l1 = new Laptop("Intel Graphics", "Dell", "Gray", 120000.00);
		Laptop l2 = new Laptop("AMD Radeon", "HP", "Silver", 85000.00);
		Laptop l3 = new Laptop("NVIDIA RTX 4060", "ASUS", "Black", 150000.00);
		Laptop l4 = new Laptop("Intel UHD", "Lenovo", "Blue", 65000.00);
		Laptop l5 = new Laptop("NVIDIA RTX 3050", "Acer", "Black", 95000.00);
		Laptop l6 = new Laptop("AMD Radeon", "Apple", "Space Gray", 180000.00);
		Laptop l7 = new Laptop("Intel Iris Xe", "Samsung", "Silver", 110000.00);
		Laptop l8 = new Laptop("NVIDIA RTX 4070", "MSI", "Black", 175000.00);
		Laptop l9 = new Laptop("Intel Arc", "Dell", "White", 105000.00);
		Laptop l10 = new Laptop("AMD Radeon", "HP", "Gold", 90000.00);

		List<Laptop> lapList = new ArrayList<>();

		lapList.add(l1);
		lapList.add(l2);
		lapList.add(l3);
		lapList.add(l4);
		lapList.add(l5);
		lapList.add(l6);
		lapList.add(l7);
		lapList.add(l8);
		lapList.add(l9);
		lapList.add(l10);
		

		Comparator<Laptop> C = new Comparator<>() {
			@Override
			public int compare(Laptop o1, Laptop o2) {
				if(o1.getPrice() < o2.getPrice()) {
					return 1;
				}else if(o1.getPrice() > o2.getPrice()) {
					return -1;
				}else {
					return 0;
				}
			}
			
		};
		
		Collections.sort(lapList,C);
		
		for(Laptop l : lapList) {
		  System.out.println(l);
		}

	}

}
