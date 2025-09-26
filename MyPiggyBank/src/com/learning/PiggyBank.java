package com.learning;

public class PiggyBank {
    // Fields
    private String ownerName;
    private double money;

    // Constructor
    public PiggyBank(String ownerName) {
        this.ownerName = ownerName;
        this.money = 0.0; // เริ่มต้นด้วย 0 เสมอ
    }

    // Method 1: addMoney
    public void addMoney(double amount) {
        money += amount;
        System.out.println("หยอดเงินใส่กระปุกของ " + ownerName + " จำนวน " + amount + " บาท");
    }

    // Method 2: showMoney
    public void showMoney() {
        System.out.println("กระปุกของ " + ownerName + " มีเงินทั้งหมด " + money + " บาท");
    }
}