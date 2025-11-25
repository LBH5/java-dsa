package com.stack;

import java.util.ArrayList;

public class StackAL<T> {

    private ArrayList<T> stack = new ArrayList<T>();
    //

    public ArrayList<T> getStack(){
        return this.stack;
    }

    public void printStack(){
        for(var i=stack.size()-1;i>=0;i--){
            System.out.println(stack.get(i));
        }
    }

    public void push(T value){
        stack.add(value);
    }

    public T pop(){
        if(stack.isEmpty()) return null;
        return stack.removeLast();
    }

    public T peek(){
        if(stack.isEmpty()) return null;
        return stack.getLast();
    }

    public  Boolean isEmpty(){
        return stack.isEmpty();
    }

}
