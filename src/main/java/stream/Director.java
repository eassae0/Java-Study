package stream;

public class Director {
    public String force(Worker worker, int i) {
        return worker.work(i);
    }
}
