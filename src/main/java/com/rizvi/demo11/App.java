package com.rizvi.demo11;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class Processor implements Runnable {

    public Processor(CountDownLatch latch) {
        this.latch = latch;
    }

    private CountDownLatch latch;

    @Override
    public void run() {

        System.out.println("Started : ");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        latch.countDown();

    }
}


public class App {
    public static void main(String[] args) {

        CountDownLatch latch = new CountDownLatch(3);

        ExecutorService executor = Executors.newFixedThreadPool(3);
           for(int i =0; i < 3; i++){
               executor.submit(new Processor(latch));
           }

        try {
            latch.await();
            executor.shutdown();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Completed : ");
    }
}
