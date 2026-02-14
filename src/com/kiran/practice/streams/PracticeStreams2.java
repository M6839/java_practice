package com.kiran.practice.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PracticeStreams2 {
	public static void main(String[] args) {
		/*  Basics
1. Find all employees from a specific city and get the count
2. Find all employees where salary is greater than a particular value
3. Print all the employee names only in upper case and alphabetical order
4. Get the first employee where dept is "HR" and if not available throw exception
5. Get the total salary of all employees in a specific department

Intermediate
6. Check if all employees have a salary greater than a specific Value
7. Get the sum of salaries of all employees and the average salary
8. Get a Map of Employee Names and their salaries
9. Print the employee details from highest to lowest salary
10. Get the employees with the highest salary 
11. Get the employees with the second highest salary 
12. Get the employees who are earning above the average salary
13. Get the employee with the longest name

Advanced
14.Group all employees by department 
15.Get the count of employees by department
16.Get the sum of salaries of all employees by department
17.Get the average salaries of all employees per department
18.Check if all employees belong to a specific department
19.List all employees grouping by cities but belong to the same department
20.Find the department with the highest average salary

 */
		List<Employee> emp=new ArrayList<>();
		emp.add(new Employee(1,"kiran",50000,"nandyal","IT"));
		emp.add(new Employee(2,"ram",30000,"Benguluru","Bank"));
		emp.add(new Employee(3,"phani",100000,"Anantapur","IT"));
		emp.add(new Employee(4,"mohan",80000,"Anantapur","income tax"));
		emp.add(new Employee(5,"kalyan",80000,"Hyderabad","HR"));
		emp.add(new Employee(6,"kumar",60000,"Kurnool","IT"));
		
		System.out.println("1. Find all employees from a specific city and get the count");
		long res1=emp.stream().filter(e->e.getCity().equalsIgnoreCase("Anantapur")).count();
		System.out.println(res1);
		System.out.println("2. Find all employees where salary is greater than a particular value");
		List<Employee> res2=emp.stream().filter(e->e.getSalary()>50000).toList();
		System.out.println(res2);
		System.out.println("3. Print all the employee names only in upper case and alphabetical order");
		List<String> res3=emp.stream().map(e->e.getName().toUpperCase()).sorted().toList();
		System.out.println(res3);
		System.out.println("4. Get the first employee where dept is \"HR\" and if not available throw exception");
		Employee res4=emp.stream().filter(e->e.getDepartment().equalsIgnoreCase("HR")).findFirst().orElseThrow();
		System.out.println(res4);
        System.out.println("5. Get the total salary of all employees in a specific department");
        double res5=emp.stream().filter(e->e.getDepartment().equalsIgnoreCase("IT")).mapToDouble(Employee::getSalary).sum();
		System.out.println("6. Check if all employees have a salary greater than a specific Value");
		boolean res6=emp.stream().allMatch(e->e.getSalary()>50000);
		System.out.println(res6);
	    System.out.println("7. Get the sum of salaries of all employees and the average salary");
	    double res7=emp.stream().mapToDouble(e->e.getSalary()).sum();
	    System.out.println(res7);
	    double res7_1=emp.stream().mapToDouble(e->e.getSalary()).average().orElseThrow();
	    System.out.println(res7_1);
	    System.out.println("8. Get a Map of Employee Names and their salaries");
	    Map<String,Double> res8=emp.stream().collect(Collectors.toMap(e->e.getName(), e->e.getSalary()));
	    System.out.println(res8);
        System.out.println("9. Print the employee details from highest to lowest salary");
        List<Employee> res9=emp.stream().sorted((a, b) -> Double.compare(b.getSalary(), a.getSalary())).toList();
        System.out.println(res9);
        System.out.println("10. Get the employees with the highest salary ");
        double maxSalary = emp.stream()
                .mapToDouble(Employee::getSalary)
                .max()
                .orElseThrow();

        List<Employee> res10 = emp.stream()
                .filter(e -> e.getSalary() == maxSalary)
                .toList();
        System.out.println(res10);
        System.out.println("11. Employees with second highest salary");
        double secondHighest = emp.stream()
                .map(Employee::getSalary)
                .distinct()
                .sorted((a, b) -> Double.compare(b, a))
                .skip(1)
                .findFirst()
                .orElseThrow();

        List<Employee> res11 = emp.stream()
                .filter(e -> e.getSalary() == secondHighest)
                .toList();
        System.out.println(res11);
        System.out.println("12. Employees earning above average salary");
        double avg = emp.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0);

        List<Employee> res12 = emp.stream()
                .filter(e -> e.getSalary() > avg)
                .toList();
        System.out.println(res12);
        System.out.println("13. Employee with the longest name");
        Employee res13 = emp.stream()
                .max((a, b) -> Integer.compare(
                        a.getName().length(), b.getName().length()))
                .orElseThrow();
        System.out.println(res13);
        System.out.println("14.Group all employees by department ");
        Map<Object, List<Employee>> res14=emp.stream().collect(Collectors.groupingBy(e->e.getDepartment()));
        System.out.println(res14);
        System.out.println("15.Get the count of employees by department");
        Map<String, Long> res15 =
                emp.stream().collect(
                        Collectors.groupingBy(Employee::getDepartment, Collectors.counting())
                );

        System.out.println(res15);
        System.out.println("16. Sum of salaries by department");
        Map<String, Double> res16 =
                emp.stream().collect(
                        Collectors.groupingBy(Employee::getDepartment,
                                Collectors.summingDouble(Employee::getSalary))
                );
        System.out.println(res16);
        System.out.println("17. Average salary by department");
        Map<String, Double> res17 =
                emp.stream().collect(
                        Collectors.groupingBy(Employee::getDepartment,
                                Collectors.averagingDouble(Employee::getSalary))
                );
        System.out.println(res17);
        System.out.println("18. Check if all employees belong to IT department");
        boolean res18 = emp.stream()
                .allMatch(e -> e.getDepartment().equalsIgnoreCase("IT"));
        System.out.println(res18);
        System.out.println("19. Group employees by city but same department");
        Map<String, Map<String, List<Employee>>> res19 =
                emp.stream().collect(
                        Collectors.groupingBy(Employee::getCity,
                                Collectors.groupingBy(Employee::getDepartment))
                );
        System.out.println(res19);
        System.out.println("20. Department with highest average salary");
        String res20 = emp.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElseThrow();
        System.out.println(res20);




        

	}

}
