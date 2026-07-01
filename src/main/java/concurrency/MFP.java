package concurrency;

public class MFP {
    static final Object monitorForScan = new Object();
    static final Object monitorForPrint = new Object();

    public void scan(int leaf) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                synchronized (monitorForScan) {
                    for (int i = 1; i <= leaf; i++) {
                        System.out.println("Scanned " + i + " page(s)...");
                        try {
                            Thread.sleep(2000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            }
        }).start();
    }
    public void print(int leaf) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                synchronized (monitorForPrint) {
                    for (int i = 1; i <= leaf; i++) {
                        System.out.println("Printed " + i + " page(s)...");
                        try {
                            Thread.sleep(2000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            }
        }).start();
    }

}
