package com.array;

import java.util.*;

class Employee {

	int emp_id;
	String name;
	String role;
	double salary;

	Employee(int emp_id, String name, String role, double salary) {
		this.emp_id = emp_id;
		this.name = name;
		this.role = role;
		this.salary = salary;
	}

	void display() {
		System.out.println(emp_id + " " + name + " " + role + " " + salary);
	}
}

public class EmployeeTask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Employee> list = new ArrayList<>();

        list.add(new Employee(101, "Shubham", "Developer", 20000));
        list.add(new Employee(102, "Soham", "Tester", 9000));
        list.add(new Employee(103, "Om", "Developer", 15000));
        list.add(new Employee(104, "Partik", "Tester", 12000));
        list.add(new Employee(105, "Riya", "Developer", 25000));
        
        
        System.out.println("All employees: ");
        
        for (int i = 0; i < list.size(); i++) {
            list.get(i).display();
        }
        
        System.out.println("All Testers: ");
        for (int i = 0; i < list.size(); i++) {

            if (list.get(i).role.equals("Tester")) {
                list.get(i).display();
            }
        }
        
        System.out.println("All Developers: ");
        for(int i = 0; i < list.size(); i++) {
        	
        	if(list.get(i).role.equals("Developer")) {
        		list.get(i).display();
        	}
        }
	}

}
