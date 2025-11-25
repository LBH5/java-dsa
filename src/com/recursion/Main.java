package com.recursion;

public class Main {

    public static void methodThree(){
        System.out.println("Three");
    }

    public static void methodTwo(){
        methodThree();
        System.out.println("Two");
    }

    public static void methodOne(){
        methodTwo();
        System.out.println("One");
    }

    public static int factorial(int num){
        if(num <=1 ) return 1;
        return num * factorial(num-1);
    }
    public static  void main(String[] args){
        var fac = factorial(4);
        System.out.println(fac);
    }
}
