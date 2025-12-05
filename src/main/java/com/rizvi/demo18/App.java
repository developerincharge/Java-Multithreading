package com.rizvi.demo18;

import java.io.IOException;
import java.util.Random;
import java.util.concurrent.*;

public class App {

   public static void main(String[] args) {
    ExecutorService executorService = Executors.newCachedThreadPool();
    Future<Integer> future = executorService.submit(new Callable<Integer>() {
         public Integer call() throws Exception {

             Random randon = new Random();
             int duration = randon.nextInt(4000);
             if(duration > 2000){
                 throw new IOException("Thread sleeping for too Long ");
             }
             System.out.println("Started  ....");

             try {
                 Thread.sleep(duration);
             } catch (InterruptedException e) {
                 Thread.currentThread().interrupt();
             }

             System.out.println("Finished ....");

             return duration;
         }
     });
      executorService.shutdown();
       try {
           executorService.awaitTermination(1, TimeUnit.DAYS);
       } catch (InterruptedException e) {
           Thread.currentThread().interrupt();
       }
       try {
           System.out.println("Result Value is : "+future.get());
       } catch (InterruptedException e) {
           Thread.currentThread().interrupt();
       } catch (ExecutionException e) {
           IOException ex = (IOException) e.getCause();
           System.out.println(ex.getMessage());
       }
   }
}
