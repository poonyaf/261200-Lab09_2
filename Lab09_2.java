package oop.lsp;

import java.util.ArrayList;
import java.util.List;

public class Lab09_2 {
    public static void main(String[] args) {
        //Creating different bird types
        Penguin penguin1 = new Penguin();
        Sparrow sparrow1 = new Sparrow();
        Ostrich ostrich1 = new Ostrich();
        Eagle eagle1 = new Eagle();

        //List of Moveable Birds
        List<Moveable> moveableBirdList = new ArrayList<>();
        moveableBirdList.add(penguin1);
        moveableBirdList.add(sparrow1);
        moveableBirdList.add(ostrich1);
        moveableBirdList.add(eagle1);

        System.out.println("--- Movable birds ---");

        //Traditional way of If-Clause
//        for (int i = 0; i < birdList.size(); i++) {
//            birdList.get(i).move();
//        }

        //Enhance by IDE, any moveable instance can be called
        for (Moveable bird : moveableBirdList) {
            bird.move();
        }

        //List of Flyable Birds
        List<Flyable> flyableBirdList = new ArrayList<>();
        flyableBirdList.add(sparrow1);
        flyableBirdList.add(eagle1);
        //flyableBirdList.add(penguin1); compile-time error, avoiding logical issues
        //flyableBirdList.add(ostrich1); compile-time error, avoiding logical issues

        System.out.println("--- Flyable birds ---");

        //Enhance by IDE, any flyable instance can be called
        for (Flyable bird : flyableBirdList) {
            //Following LSP, both functions are available because of inheritance
            bird.move(); 
            bird.fly();
        }
    }
}