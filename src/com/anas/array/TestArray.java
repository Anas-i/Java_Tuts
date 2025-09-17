package com.anas.array;

public class TestArray {
    public static void main(String[] args) {
        ArrayOperations arop = new ArrayOperations(new int[]{2,8,15,7,5,6});
        ArrayOperations.Statistics statistics = arop.new Statistics();
        System.out.println(statistics.mean());
        System.out.println(statistics.median());
    }
}
