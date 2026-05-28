package com.comparator;

public class Employee implements Comparable<Employee>{
	 int id;

	 int age;
	 String name;
	 public Employee(int id, int age, String name) {
			super();
			this.id = id;
			this.age = age;
			this.name = name;
		}

	@Override
	public int compareTo(Employee e) {
		// TODO Auto-generated method stub
		if(age==e.age) {
			return 0;
		}
		else if(age>e.age)  
			return 1;  
			else  
			return -1;  
		
	}

}
