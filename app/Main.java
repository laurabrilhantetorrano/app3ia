package app;

import enums.FurColor;
import model.Cat;

public class Main {

    public static void main(String[] args) {

        Cat cat = new Cat(
                "Luna",
                2,
                3.8,
                FurColor.CALICO,
                false,
                "Chicken",
                30,
                false
        );

        cat.makeSound();

        cat.sleep();

        cat.move(5);

        cat.move(10, 20);

        cat.move(3, "bird");

        cat.purr();

        cat.loseLife();

        cat.displayInfo();
    }
}