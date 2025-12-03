package com.rizvi.demo13;

import java.util.Scanner;

public class Processor {

    public void produce(){
        synchronized (this){
            System.out.println("Producer thread running ..... ");
            try {
                wait();
                System.out.println("Resumed .... ");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void consume(){
        try {
            Thread.sleep(2000);
            Scanner scan = new Scanner(System.in);
            synchronized (this){
                System.out.println("Waiting for the return key");
                scan.nextLine();
                System.out.println("return key Pressed.");
                notify();
                Thread.sleep(5000);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
