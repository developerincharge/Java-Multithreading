package com.rizvi.demo17;

import java.util.concurrent.Semaphore;

class Connection {

    private Semaphore semaphore = new Semaphore(10, true);

    private static Connection instance = new Connection();

    private int connections = 0;

    private Connection(){

    }
    public static Connection getInstance(){
   return instance;
    }
    public void connect() {
        try {
            semaphore.acquire();
        } catch (InterruptedException e) {
          Thread.currentThread().interrupt();
        }
        doConnect();
        semaphore.release();
    }

    public void doConnect() {

         synchronized (this) {
             connections++;
             System.out.println("Current connections  :  "+connections);
         }

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

        }

        synchronized (this) {
             connections--;
             System.out.println("Current connections  :  "+connections);
         }
    }
}
