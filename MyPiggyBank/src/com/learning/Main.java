package com.learning;

public class Main {
    public static void main(String[] args) {
        // สร้างกระปุกใหม่ ชื่อเจ้าของ "น้องพอใจ"
        PiggyBank bank = new PiggyBank("น้องพอใจ");

        // ดูเงินครั้งแรก (ควรเป็น 0)
        bank.showMoney();

        // หยอดเงินเข้าไป
        bank.addMoney(20);
        bank.addMoney(50);
        bank.addMoney(100);

        // ดูเงินอีกครั้งหลังหยอด
        bank.showMoney();
    }
}
