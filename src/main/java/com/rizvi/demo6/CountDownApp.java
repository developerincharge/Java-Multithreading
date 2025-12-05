package com.rizvi.demo6;

public class CountDownApp {
    public static void main(String[] args) {

        int start = 10;
        for (int i = start; i > 0; i--) {
            System.out.println(i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("Happy New year !!");
    }
}
