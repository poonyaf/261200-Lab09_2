package oop.lsp;

public class Sparrow implements Flyable{
    //Sparrow can move and fly
    @Override
    public void fly() {
        System.out.println("Sparrow can fly.");
    }

    @Override
    public void move() {
        System.out.println("Sparrow can move.");
    }
}
