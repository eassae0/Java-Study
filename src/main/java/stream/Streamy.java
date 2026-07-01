package stream;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class Streamy {
    public static void main(String[] args) {

        List<User> list = new ArrayList<>();
        list.add(new User("Hannah", 43));
        list.add(new User("Bob", 35));
        list.add(new User("Ethan", 19));
        list.add(new User("Diana", 41));
        list.add(new User("Charlie", 22));
        list.add(new User("Fiona", 30));
        list.add(new User("Julia", 49));
        list.add(new User("George", 26));
        list.add(new User("Ivan", 24));
        list.add(new User("Alice", 48));

        Optional<User> firstWithL = list.stream()
                .filter(user -> user.getName().contains("l"))
                        .findFirst();

        firstWithL.ifPresentOrElse(System.out::println, () -> System.out.println("User not found"));

    }
}
