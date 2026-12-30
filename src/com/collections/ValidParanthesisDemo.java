//Write a Java program to check if a given string
// of brackets `()`, `{}`, `[]` is valid using a Stack.
//Push opening brackets into the stack and pop when a matching closing bracket is found.
//If stack is empty at the end, print `true`, otherwise print `false`.

package com.collections;

import java.util.Stack;

public class ValidParanthesisDemo {
	public static void main(String[] args) {

		String values = "{[()))";
		Stack<Character> s = new Stack<>();
		boolean result = true;
		for (char ch : values.toCharArray()) {
		   if(ch == '(' || ch == '{' || ch == '[') {
			   s.push(ch);
		   }
		
		if(s.empty()) {
		   result = false;
		}else {
			if(ch ==')' && s.pop() != '(') {
			  result = false;
			}
			if(ch =='}' && s.pop() != '{') {
				  result = false;
			}
			if(ch ==']' && s.pop() != '[') {
				  result = false;
			}
		}
		}
		if(!s.empty()) {
		  result = false;
		}
		System.out.println(result);
	}
}
