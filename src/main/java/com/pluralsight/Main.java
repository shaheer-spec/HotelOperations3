package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        Employee employee1 = new Employee(123, "john", "example", 12.3);
        employee1.punchIn();
        employee1.punchOut();

        System.out.println(employee1.getHoursWorked());
    }
}
