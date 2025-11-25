package com.queue;

public class Queue {
    private Node first;
    private Node last;
    private int length;

    //
    public Queue(int value){
        var newNode = new Node(value);
        this.first = newNode;
        this.last = newNode;
        this.length = 1;
    }
    public class Node{
        private int value;
        private Node next;

        public Node(int value){
            this.value = value;
        }
    }

    //
    public void printQueue(){
        var temp  = this.first;
        while(temp != null){
            System.out.println(temp.value);
            temp = temp.next;
        }
    }
    //
    public void getLength(){
        System.out.println("Length:"+this.length);
    }
    public void getFirst(){
        System.out.println("First:"+this.first.value);
    }
    public void getLast(){
        System.out.println("Last:"+this.last.value);
    }
    // Queue methods
    public void enqueue(int value){
        var newNode = new Node(value);
        if(length == 0){
            this.first = newNode;
            this.last = newNode;
        }else{
            this.last.next = newNode;
            this.last = newNode;
        }
        this.length++;
    }

    public Node dequeue(){
        if(this.length == 0) return null;
        var temp = this.first;
        if(this.length == 1) {
            this.first = null;
            this.last = null;
        }else{
            this.first = this.first.next;
            temp.next = null;
        }
        this.length --;
        return temp;
    }
}
