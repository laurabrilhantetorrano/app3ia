package app;

import enums.FurColor;
import model.Cat;

public class Main {

    public static void main(String[] args) {

        Cat cat = new Cat(
                "Mimi",
                3,
                4.2,
                FurColor.BLACK,
                true,
                "Fish",
                25,
                true
        );

        cat.makeSound();

        cat.sleep();

        cat.move(5);

        cat.move(10, 20);

        cat.move(3, "mouse");

        cat.purr();

        cat.loseLife();

        cat.displayInfo();
    }
}