/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import main.Payable;

/**
 *
 * @author kilia
 */
public class Cliente extends Person implements Payable{

    private int memberid;
    private double balance;

    public Cliente(int memberid, double balance, String name) {
        super(name);
        this.memberid = memberid;
        this.balance = balance;
    }

    final int MEMBER_ID = 456;
    final double BALANCE = 50.00;

    @Override
    public Boolean pay(double amount) {
        double saldoFinal = (this.balance - amount);

        if (saldoFinal >= 0) {
            return true;
        } else {
            return false;   
        }
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return "ID = " + this.memberid + "Saldo = " + balance;
    }

}
