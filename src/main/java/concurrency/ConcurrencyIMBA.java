package concurrency;

public class ConcurrencyIMBA {

    private static final int FULL_ARRAY = 50_000_000;
    private static final int HALF_ARRAY = FULL_ARRAY / 2;

    public static void methodWithOutConcurrency() {
        float[] array = new float[FULL_ARRAY];
        for (int i = 0; i < FULL_ARRAY; i++) {
            array[i] = 1f;
        }
        long start = System.currentTimeMillis();
        for (int i = 0; i < FULL_ARRAY; i++) {
            float f = (float) i;
            array[i] = (float) (array[i] * Math.sin(0.2f + f / 5) * Math.cos(0.2f + f / 5) * Math.cos(0.4f + f / 2));
        }
        long finish = System.currentTimeMillis();
        System.out.println("БЕЗ: " + (finish - start));
    }
    public static void methodWithConcurrency() {
        float[] array = new float[FULL_ARRAY];
        for (int i = 0; i < FULL_ARRAY; i++) {
            array[i] = 1f;
        }
        long start = System.currentTimeMillis();

        float[] firstPart = new float[HALF_ARRAY];
        float[] secondPart = new float[HALF_ARRAY];
        System.arraycopy(array, 0, firstPart, 0, HALF_ARRAY);
        System.arraycopy(array, HALF_ARRAY, secondPart, 0, HALF_ARRAY);

        Thread thread1 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < HALF_ARRAY; i++) {
                    float f = (float) i;
                    array[i] = (float) (array[i] * Math.sin(0.2f + f / 5) * Math.cos(0.2f + f / 5) * Math.cos(0.4f + f / 2));
                }
            }
        });
        Thread thread2 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < HALF_ARRAY; i++) {
                    float f = (float) i;
                    array[i] = (float) (array[i] * Math.sin(0.2f + f / 5) * Math.cos(0.2f + f / 5) * Math.cos(0.4f + f / 2));
                }
            }
        });
        thread1.start();
        thread2.start();
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.arraycopy(firstPart, 0, array, 0, HALF_ARRAY);
        System.arraycopy(secondPart, 0, array, HALF_ARRAY, HALF_ARRAY);
        long finish = System.currentTimeMillis();

        System.out.println("C: " + (finish - start));
    }


    public static void main(String[] args) {
        Thread timer = new Thread(new Runnable() {
            @Override
            public void run() {
                int second = 0;
                try {
                    while (true) {
                        second++;
                        System.out.println(second);
                        Thread.sleep(1000);
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        timer.setDaemon(true);
        timer.start();
        methodWithOutConcurrency();
        methodWithConcurrency();
    }


}
