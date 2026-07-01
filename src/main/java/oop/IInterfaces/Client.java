package oop.IInterfaces;

public class Client {

    void makeOrder(Waiter waiter, String order) {
        waiter.bringOrder(order);
    }
}
