package com.rizvi.demo19;

import java.util.Random;

public class App {

    public static void main(String[] args) {

        System.out.println("Starting the Thread ...");
        Thread t1 = new Thread(new Runnable() {

            @Override
            public void run() {
                Random rand = new Random();
                for (int i = 0; i < 1E6; i++) {

//                   if(Thread.currentThread().isInterrupted()){
//                       System.out.println("Interrupted !!!");
//                       break;
//                   }

                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        System.out.println("Interrupted !!!");
                       break;
                    }

                    Math.sin(rand.nextDouble());
                }
            }
        });

        t1.start();
        t1.interrupt();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }


        try {
            t1.join();
            System.out.println("Thread Finished !");
        } catch (InterruptedException e) {
         Thread.currentThread().interrupt();
        }


    }
}
