package com.princeton;

public class Main {
    public static void main(String[] args) {

        int a = 25;
        int b = 25;
        int max = (a + b + Math.abs(a - b)) / 2;
        System.out.println(max);

    }
}
