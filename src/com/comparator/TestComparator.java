package com.comparator;
import java.util.*;
public class TestComparator {
	public static void main(String[] args) {
		ArrayList<Student> al=new ArrayList<>();
		al.add(new Student(12,"sathish","ECE"));
		al.add(new Student(6,"srinu","EEE"));
		al.add(new Student(15,"keerthi","Arch"));
		System.out.println("getting sorted details by id");
		Collections.sort(al,new IdCompare());
		for(Student s:al) {
			System.out.println(s.getId()+" "+s.getName()+" "+s.getBranch());
		}
		
		System.out.println("getting sorted details by name");
		Collections.sort(al, new NameComparator());
		for(Student n: al) {
			System.out.println(n.getId()+" "+n.getName()+" "+n.getBranch());
		}
	}

}
