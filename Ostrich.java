package oop.lsp;

public class Ostrich implements Moveable{
    //Ostrich can move but cannot fly
    @Override
    public void move() {
        System.out.println("Ostrich can move.");
    }
}
