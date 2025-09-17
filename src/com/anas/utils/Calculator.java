package com.anas.utils;

import com.anas.geometry.Circle;
import com.anas.geometry.Rectangle;

public class Calculator {
    public static void main(String[] args) {
        Circle circle = new Circle(12.5);
        Rectangle rect = new Rectangle(12, 8);

        double circleArea = Math.PI * Math.pow(circle.radius, 2);
        int rectangleArea = rect.length * rect.breadth;

        System.out.printf("Area of circle: %.2f%nArea of rectangle: %d" , circleArea, rectangleArea);
    }
}
