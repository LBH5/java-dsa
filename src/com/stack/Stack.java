package com.stack;

public class Stack {

    private Node top;
    private int height;

    public Stack(int value){
        this.top = new Node(value);
        this.height = 1;
    }
    class Node{
        private int value;
        private Node next;

        public Node(int value){
            this.value = value;
        }
    }

    // Print stack values
    public void printStack(){
        var temp = this.top;
        while(temp != null){
            System.out.println(temp.value);
            temp = temp.next;
        }
    }

    // Getters and setters

    public void getTop(){
        System.out.println("Top:"+this.top.value);
    }

    public void getHeight(){
        System.out.println("Height:"+this.height);
    }
    // Stack Methods
    // Pushing an item on top of a stack
    public void push(int value){
        var newNode = new Node(value);
        if(this.height == 0) this.top = newNode;
        newNode.next = this.top;
        this.top = newNode;
        this.height ++;
    }

    public Node pop(){
        if(height == 0){
            System.out.println("Stack is empty...");
            return null;
        }
        var temp = this.top;
        this.top = this.top.next;
        temp.next = null;
        this.height --;
        return temp;
    }
}
