package com.queue;

import com.stack.StackAL;

public class MyQueue {
    private StackAL<Integer> stackOne = new StackAL<>();
    private StackAL<Integer> stackTwo = new StackAL<>();

    // To achieve our goal we have to select one of the stacks to be our final queue
    public void enqueue(int value){
        while(!stackOne.isEmpty()){
            stackTwo.push(stackOne.pop());
        }
        stackOne.push(value);
        while (!stackTwo.isEmpty()){
            stackOne.push(stackTwo.pop());
        }
    }

    public Integer dequeue(){
        if(stackOne.isEmpty()) return null;
        return stackOne.pop();
    }
}
