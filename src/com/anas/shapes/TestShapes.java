package com.anas.shapes;

public class TestShapes {
    public static void main(String[] args) {
        Circle cir = new Circle(12.5);
        Square sq = new Square(16);

        System.out.println(cir.calculateArea());
        System.out.println(sq.calculateArea());
    }
}
