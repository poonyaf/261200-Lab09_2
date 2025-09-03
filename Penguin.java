package oop.lsp;

public class Penguin implements Moveable{
    //Penguin can move but cannot fly
    @Override
    public void move() {
        System.out.println("Penguin can move.");
    }
}
