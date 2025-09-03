package oop.lsp;
//Flyable birds can move,
//so Flyable can be used where a Moveable is expected
//But not every bird are flyable
public interface Flyable extends Moveable{
    void fly();
}
