package oop.IInterfaces;

public class RestaurantWaiter implements Waiter {
    @Override
    public void bringOrder(String order) {
        System.out.println("Ваш заказ - " + order);
    }
}
