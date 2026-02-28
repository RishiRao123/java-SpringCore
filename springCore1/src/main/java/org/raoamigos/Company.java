package org.raoamigos;


public class Company {

    private Employee employee;

    public Company(Employee employee) {
        this.employee = employee;
    }

    public void printEmployee() {
        employee.emp();
        System.out.println("Company xyz");
    }

}
