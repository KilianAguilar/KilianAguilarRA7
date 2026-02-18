/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import main.Logable;

/**
 *
 * @author kilia
 */
public class Employee extends Person implements Logable {

    private int employeeid;
    private String password;

    final int EMPLOYEE_ID = 123;
    final String PASSWORD = "test";

    public Employee(int employeeid, String password, String name) {
        super(name);
        this.employeeid = employeeid;
        this.password = password;
    }

    @Override
    public Boolean login(int user, String password) {

        return user == EMPLOYEE_ID && password.equals(PASSWORD);

    }

}
