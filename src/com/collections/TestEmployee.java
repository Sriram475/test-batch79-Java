package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Employee implements Comparable<Employee>{

  private int empid;
  private String name;
  private double salary;
  
  @Override
  public String toString() {
	return "Employee : [empid=" + empid + ", name=" + name + ", salary=" + salary + " ]";
  }

  
  public Employee(int empid, String name, double salary) {
	super();
	this.empid = empid;
	this.name = name;
	this.salary = salary;
  }


  @Override
  public int compareTo(Employee o) {
     if(this.salary < o.salary){
    	 return -1;
     }else if(this.salary > o.salary) {
    	 return 1;
     }else {
     return 0;
     }
  }
    
}
public class TestEmployee {

	public static void main(String[] args) {
		
     Employee emp = new Employee(1,"ram",45000.00);
     Employee emp1 = new Employee(2,"kishore",35000.00);
     Employee emp2 = new Employee(3,"chandu",27000.00);
     Employee emp3 = new Employee(4,"charan",30000.00);
     Employee emp4 = new Employee(5,"siva",60000.00);
     Employee emp5 = new Employee(6,"sriram",50000.00);
     
     
     List<Employee> Emplist = new ArrayList<>();
     Emplist.add(emp);
     Emplist.add(emp1);
     Emplist.add(emp2);
     Emplist.add(emp3);
     Emplist.add(emp4);
     Emplist.add(emp5);
     
     Collections.sort(Emplist);
     
     for(Employee e : Emplist) {
     System.out.println(e);
     }
     
	}

}
