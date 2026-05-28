package com.comparator;
import java.util.*;
//https://www.javatpoint.com/difference-between-comparable-and-comparator
public class TestComparable {
	public static void main(String[] args) {
		ArrayList<Employee> emp=new ArrayList<>();
		emp.add(new Employee(12,35,"sathish"));
		emp.add(new Employee(8,33,"keerthi"));
		emp.add(new Employee(24,52,"ramesh"));
		Collections.sort(emp);
		for(Employee e:emp) {
			System.out.println(e.id+" "+e.age+" "+e.name);
		}
		
	}

}
