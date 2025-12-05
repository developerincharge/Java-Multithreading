package com.rizvi.demo16;


public class App {
    public static void main(String[] args) {
        final Runner runner = new Runner();

        Thread t1 = new Thread(new Runnable() {
            public void run() {

                try {
                    runner.firstThread();
                } catch (Exception e) {
                   Thread.currentThread().interrupt();
                }
            }
        });


        Thread t2 = new Thread(new Runnable() {
            public void run() {

                try {
                    runner.secondThread();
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
            runner.finished();
        } catch (InterruptedException e) {
           Thread.currentThread().interrupt();
        }
    }
}
