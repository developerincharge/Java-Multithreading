package com.rizvi.demo6;

public class WhileLoopDemo {

    public static void main(String[] args) {


        int count = 1;

        while(count<=10){

            System.out.println("Count : "+count);

            count++;

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        }
    }
}
