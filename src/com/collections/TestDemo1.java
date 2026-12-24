package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestDemo1 {

	public static void main(String[] args) {
	
	List<Integer> l = new ArrayList<>();
    l.add(1);
    l.add(3);
    l.add(5);
    l.add(7);
    System.out.println(l);
    
	int min=Integer.MAX_VALUE;
	int max=Integer.MIN_VALUE;
	
	for(int i : l){
		max = Math.max(max, i);
		min = Math.min(min, i);
	}
	
	while(min<max) {
		if(!l.contains(min)) {
		  System.out.println(min);
		}
		min++;
	}
}

}
