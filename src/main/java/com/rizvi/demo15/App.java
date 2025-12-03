package com.rizvi.demo14;


public class App {
    public static void main(String[] args) {
        final Processor processor = new Processor();

        Thread t1 = new Thread(new Runnable() {
            public void run() {

                try {
                    processor.produce();
                } catch (Exception e) {
                   Thread.currentThread().interrupt();
                }
            }
        });


        Thread t2 = new Thread(new Runnable() {
            public void run() {

                try {
                    processor.consume();
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
           Thread.currentThread().interrupt();
        }
    }
}
