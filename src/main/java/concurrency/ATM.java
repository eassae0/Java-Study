package concurrency;

import java.util.ArrayList;
import java.util.List;

public class ATM {
    private int totalMoney;
    private final Object monitor = new Object();
    List n = new ArrayList();

    public void withdrawal(String name, int money) {
        synchronized (monitor) {
            System.out.println(name + " подошел к банкомату");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if (money > totalMoney) {
                System.out.println("Хочет снять " + money + ", а осталось в банкомате: " + totalMoney);
                System.out.println("Недостаточно денег в банкомате для " + name);
            } else {
                totalMoney -= money;
                System.out.println(name + " вывел " + money + " рублей\nВ банкомате осталось : " + totalMoney + " рублей");
            }
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("\n");
        }
    }

    public ATM(int totalMoney) {
        this.totalMoney = totalMoney;
    }
}