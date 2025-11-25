package com.queue;

public class Main {
    public static void main(String[] args){
        var queue  = new Queue(5);
        queue.printQueue();
        queue.enqueue(7);
        queue.printQueue();
        queue.dequeue();
        queue.dequeue();
        queue.dequeue();
        queue.printQueue();
    }
}
