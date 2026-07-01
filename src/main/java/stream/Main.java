package stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Float> list = new ArrayList<>();

        for (int i = 0; i < 30_000_000; i++) {
            list.add((float) i);
        }

        long start = System.currentTimeMillis();

        List<Double> collect = list.parallelStream()
                .map(num -> (Math.sin(0.2f + num / 5) * Math.cos(0.2f + num / 5) * Math.cos(0.4f + num / 2)))
                .toList();
        long finish = System.currentTimeMillis();

        System.out.println(finish - start);

    }
}
