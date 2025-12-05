package com.rizvi.demo;

class MyRunnable implements Runnable{
   public void run(){
       for(int i = 1; i < 5; i++){
           System.out.println(Thread.currentThread().getName()+" - Count: "+i);

           try {
               Thread.sleep(400);
           } catch (InterruptedException e) {
               Thread.currentThread().interrupt();
               System.out.println(e);
           }
       }
   }
}



public class Main {


    public static void main(String[] args) {


        MyRunnable runnable = new MyRunnable();

        Thread thread1 = new Thread(runnable);
        Thread thread2 = new Thread(runnable);

        thread1.start();
        thread2.start();
    }
}
