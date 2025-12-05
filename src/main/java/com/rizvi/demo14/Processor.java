package com.rizvi.demo14;

import java.util.LinkedList;
import java.util.Random;

public class Processor {

    private LinkedList<Integer> list = new LinkedList<>();
    private final int LIMIT = 10;
    private Object lock = new Object();

    public void produce(){
        int value = 0;
       while(true){
           synchronized (lock){
               while(list.size() == LIMIT){
                   try {
                       lock.wait();
                   } catch (InterruptedException e) {
                       Thread.currentThread().interrupt();
                   }
               }
               list.add(value++);
               lock.notify();
           }

       }
    }

    public void consume(){

        Random random = new Random();

       while(true){

           synchronized (lock) {
               while(list.size() == 0){
                   try {
                       lock.wait();
                   } catch (InterruptedException e) {
                       throw new RuntimeException(e);
                   }
               }
               System.out.print("List size is :  " + list.size());
               int value = list.removeFirst();
               System.out.println(" ;  Value is  : " + value);
               lock.notify();

           }
           try {
               Thread.sleep(random.nextInt(1000));

           } catch (InterruptedException e) {
               Thread.currentThread().interrupt();
           }
       }
    }
}
