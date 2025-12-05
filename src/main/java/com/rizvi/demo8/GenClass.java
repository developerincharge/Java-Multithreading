package com.rizvi.demo8;

class GenClass<T> {
    // declare an object "obj" of the type T
    private T obj;
    
    // Constructor - fixed syntax
    public GenClass(T obj) {
        this.obj = obj;
    }
    
    public void showType() {
        System.out.println("Type: " + obj.getClass().getName());
    }
    
    // Getter method to access the object
    public T getObj() {
        return obj;
    }
}

class Main {
    public static void main(String[] args) {
        // create an instance of GenClass named "newObj" of String type and assign any value to it
        GenClass<String> newObj = new GenClass<>("Hello Generics!");
        
        newObj.showType();
        System.out.println("Value: " + newObj.getObj());
        
        // Additional examples with different types
        GenClass<Integer> intObj = new GenClass<>(42);
        intObj.showType();
        System.out.println("Value: " +


                intObj.getObj());
        
        GenClass<Double> doubleObj = new GenClass<>(3.14159);
        doubleObj.showType();
        System.out.println("Value: " + doubleObj.getObj());
    }
}