package com.doublylinkedlist;

public class DoublyLinkedList {
    private Node head;
    private Node tail;
    private int length;

    // Constructors
    public DoublyLinkedList(int value){
        Node newNode = new Node(value);
        this.head = newNode;
        this.tail = newNode;
        this.length = 1;
    }
    public DoublyLinkedList(){
        this.head = null;
        this.tail = null;
        this.length = 0;
    }



    //
    class Node{
        Node next;
        Node prev;
        int value;

        // Constructor
        public Node(int value){
            this.value = value;
        }
    }

    // Getters and Setters
    public void setHead(Node head){
        this.head = head;
    }
    public Node getHead(){
        return this.head;
    }
    public void setTail(Node tail){
        this.tail = tail;
    }
    public Node getTail(){
        return this.tail;
    }
    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }
    //
    public void printList(){
        Node temp  = this.head;
        while(temp != null){
            System.out.print(temp+"("+temp.value+")->");
            temp = temp.next;
            if (temp == null){
                System.out.println("null");
            }
        }
    }
    // Append
    public void append(int value){
        Node newNode = new Node(value);

        if(this.head == null) {
            this.head = newNode;
            this.tail = newNode;
        }else{
            this.tail.next = newNode;
            newNode.prev = this.tail;
            this.tail = newNode;
        }
        this.length++;
    }
    // Pop : remove last
    public Node removeLast(){
       Node temp = this.tail;
       if(this.head == null){
           System.out.println("Cannot remove an element from an empty list");
           return null;
       }
       if (this.length == 1){
           this.head = null;
           this.tail = null;
       }else{
           this.tail = this.tail.prev;
           this.tail.next = null;
           temp.prev = null;
       }
       this.length--;
       return temp;
    }
    // Prepend: add first
    public void prepend(int value){
        Node newNode = new Node(value);

        if(this.head == null){
            this.head = newNode;
            this.tail = newNode;
        }else {
            newNode.next = this.head;
            this.head.prev = newNode;
            this.head = newNode;
        }
        this.length++;
    }

    // Remove first
    public Node removeFirst(){
        Node temp = this.head;
        if(this.head == null){
            System.out.println("Cannot remove an item from an empty list");
            return null;
        }
        if(this.length == 1) {
            this.head = null;
            this.tail = null;
        }else{
            this.head = this.head.next;
            this.head.prev = null;
            temp.next = null;
        }
        this.length --;
        return temp;
    }
    public Node get(int index){
        if(index < 0 || index >= this.length){
            System.out.println("Index out of range");
            return null;
        }
        Node temp = this.tail;
        if (index >= this.length/2){
            for (int i = length-1; i > index ;i--){
                temp = temp.prev;
            }
        }else {
            temp = this.head;
            for (int i=0 ; i < index;i++){
                temp = temp.next;
            }
        }
        return temp;
    }

    // Set
    public Boolean set(int index,int value){
        Node node = this.get(index);
        if (node != null){
            node.value = value;
            return true;
        }
        return false;
    }
    // Insert
    public boolean insert(int index ,int value){
        if(index == 0){
            this.prepend(value);
            return true;
        }
        if(index == this.length){
            this.append(value);
            return true;
        }
        Node before = this.get(index-1);
        Node after = before.next;
        Node newNode = new Node(value);
        before.next = newNode;
        newNode.prev = before;
        newNode.next = after;
        after.prev = newNode;
        this.length++;
        return true;
    }
    // Remove
    public Node remove(int index){
        if(index < 0 || index >= this.length){
            System.out.println("Index out of range");
            return null;
        }
        
        if(index == 0){
            return this.removeFirst();
        }
        if(index == this.length -1){
            return this.removeLast();
        }
        Node temp = this.get(index);
        Node before = temp.prev;
        Node after = temp.next;
        before.next = after;
        after.prev = before;
        temp.next = null;
        temp.prev = null;

        this.length --;
        return temp;
    }

    // Swap last and first nodes
    public void swapFirstLast(){
        if(this.head == null || this.length == 1){
            return;
        }
        Node tempHead = this.head;
        Node tempTail = this.tail;
        Node afterHead = tempHead.next;
        Node beforeTail = tempTail.prev;
        afterHead.prev = this.tail;
        afterHead.prev.next = afterHead;
        afterHead.prev.prev = null;
        beforeTail.next = this.head;
        beforeTail.next.prev = beforeTail;
        beforeTail.next.next = null;
        Node temp = null;
        temp = tempHead;
        this.head = tempTail;
        this.tail = temp;
    }
    // Reverse
    public void reverse(){
        if(this.head == null) return;
        Node current = this.head;
        Node temp = null;
        while (current != null){
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev;
        }
        temp = this.head;
        this.head = this.tail;
        this.tail = temp;
    }

    public boolean isPalindrome(){
        if(this.length <= 1) return true;
        for(int i = 0;i<this.length/2;i++){
            if(this.head.value != this.tail.value) return false;
            this.head = this.head.next;
            this.tail = this.tail.prev;
        }
        return true;
    }
    public void swapPairs(){
        if(this.length <= 1) return;
        Node temp = this.head;
        while(this.head.next != null){
            this.head = temp.next;
            this.head.next = temp;
            this.head = this.head.next.next;
        }
    }
}
