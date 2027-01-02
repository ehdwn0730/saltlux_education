package com.ohgiraffers.practice.level02.normal;

public class Application01 {

    public static void main(String[] args) {

        Employee[] employees = new Employee[3];
        employees[0] = new Employee("직원1", 3000);
        employees[1] = new Employee("직원2", 4000);
        employees[2] = new Employee("직원3", 5000);

        int totalSalary = 0;

        for (Employee employee : employees) {
            totalSalary += employee.salary;
        }

        double averageSalary = (double) totalSalary / employees.length;
        System.out.println("평균 급여: " + averageSalary);

    }

}
