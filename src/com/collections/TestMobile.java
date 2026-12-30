package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestMobile {

	public static void main(String[] args) {
		
		Mobile m1 = new Mobile("10T", "OnePlus", "Blue", 50000.00);
		Mobile m2 = new Mobile("S24", "Samsung", "Black", 75000.00);
		Mobile m3 = new Mobile("iPhone 16", "Apple", "White", 85000.00);
		Mobile m4 = new Mobile("Edge 50", "Motorola", "Green", 30000.00);
		Mobile m5 = new Mobile("15 Pro", "Apple", "Natural Titanium", 120000.00);
		Mobile m6 = new Mobile("Note 14", "Redmi", "Silver", 18000.00);
		Mobile m7 = new Mobile("V40", "Vivo", "Blue", 35000.00);
		Mobile m8 = new Mobile("Reno 12", "Oppo", "Purple", 28000.00);
		Mobile m9 = new Mobile("Narzo 70", "Realme", "Yellow", 16000.00);
		Mobile m10 = new Mobile("Pixel 9", "Google", "Black", 80000.00);
		
		List<Mobile> mobileList = new ArrayList<>();
		
		mobileList.add(m1);
		mobileList.add(m2);
		mobileList.add(m3);
		mobileList.add(m4);
		mobileList.add(m5);
		mobileList.add(m6);
		mobileList.add(m7);
		mobileList.add(m8);
		mobileList.add(m9);
		mobileList.add(m10);
		
		Collections.sort(mobileList);
		
		for(Mobile m : mobileList) {
		System.out.println(m);
		}

	}

}
