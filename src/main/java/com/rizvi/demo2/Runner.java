package com.rizvi.demo2;

public class App implements Runnable {


    @Override
    public void run() {

        for(int i=0;i<10;i++){
            System.out.println("Hello "+ " "+ i);

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }



    }

    public static void main(String[] args) {

       Thread t1 = new Thread()
    }
}
