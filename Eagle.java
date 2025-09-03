package oop.lsp;

public class Eagle implements Flyable{
    //Eagle can move and fly
    @Override
    public void fly() {
        System.out.println("Eagle can fly.");
    }

    @Override
    public void move() {
        System.out.println("Eagle can move.");
    }
}
