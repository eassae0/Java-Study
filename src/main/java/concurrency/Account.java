public class Account {
    private int amount1;
    private int amount2;
    private final Object monitor1 = new Object();
    private final Object monitor2= new Object();

    public void transferFrom1To2(int amount) {
        synchronized (monitor1) {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if (amount <= amount1) {
                System.out.println("Dostatochno");
                synchronized (monitor2) {
                    amount1 -= amount;
                    amount2 += amount;
                }
            } else {
                System.out.println("no money");
            }
        }
    }

    public void transferFrom2To1(int amount) {
        synchronized (monitor2) {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if (amount <= amount2) {
                System.out.println("Dostatochno");
                synchronized (monitor1) {
                    amount2 -= amount;
                    amount1 += amount;
                }
            } else {
                System.out.println("no money");
            }
        }
    }

    public Account(int amount1, int amount2) {
        this.amount1 = amount1;
        this.amount2 = amount2;
    }
}
