package com.rizvi.demo4;

import java.util.Scanner;

class Processor extends Thread {

    private boolean running = true;

    @Override
    public void run() {
        while (running) {

            System.out.println("Hello");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
    public void shutdown(){
      running = false;
    }


}


public class App {

    public static void main(String[] args) {

        Processor process1 = new Processor();
        process1.start();

        System.out.println("Press return key to stop the Thread");
        Scanner sc = new Scanner(System.in);
        sc.nextLine();
        process1.shutdown();


    }
}
