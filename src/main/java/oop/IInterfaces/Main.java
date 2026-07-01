package oop.IInterfaces;

public class Main {
    public static void main(String[] args) {

        Client client = new Client();
        client.makeOrder(new Waiter() {
            @Override
            public void bringOrder(String order) {
                System.out.println("Ваш заказ - " + order);
            }
        }, "Утка по-пекински");
    }
}
