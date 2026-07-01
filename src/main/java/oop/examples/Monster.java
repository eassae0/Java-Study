package oop.examples;

public class Monster {
    int eyes;
    int hand;
    int leg;

    Monster(int eyes, int hand, int leg) {
        this.eyes = eyes;
        this.hand = hand;
        this.leg = leg;
    }

    Monster() {
        this(2);
    }

    public Monster(int count) {
        this(count, count, count);
    }

    void voice() {
        voice(1);
    }

    void voice(int count) {
        for (int i = 0; i < count; i++) {
            System.out.println("Grrrrrrrrrrrrrrrrrr...");
        }
    }

    void voice(int count, String word) {
        for (int i = 0; i < count; i++) {
            System.out.println(word);
        }
    }

}
