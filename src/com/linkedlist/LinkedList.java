package com.linkedlist;

import java.util.HashSet;
import java.util.Set;


public class LinkedList {

    private Node head;
    private Node tail;
    private int length;

    class Node {
        Node next;
        int value;

        public Node(int value) {
            this.value = value;
        }
    }

    public LinkedList(int value) {
        Node newNode = new Node(value);
        this.setHead(newNode);
        this.setTail(newNode);
        this.setLength(1);
    }

    public LinkedList() {
        Node newNode = null;
        this.setHead(newNode);
        this.setTail(newNode);
        this.setLength(0);
    }

    public void printList() {
        Node temp = this.head;
        if(temp != null) {
            while(temp != null) {
                System.out.print(temp+"("+temp.value+")"+" -> ");
                temp = temp.next;
            }
            System.out.print("\n");

        }else {
            System.out.println("List is empty");
        }
    }

    public Node getTail() {
        return this.tail;
    }

    public void setTail(Node tail) {
        this.tail = tail;
    }

    public Node getHead() {
        return this.head;
    }

    public void setHead(Node head) {
        this.head = head;
    }

    public int getLength() {
        System.out.println("List length:"+this.length);
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }



    public void append(int value) {
        Node newNode = new Node(value);
        if(this.length == 0) {
            this.head = newNode;
            this.tail = newNode;
            this.tail.next = null;
        }else {
            this.tail.next = newNode;
            this.tail = this.tail.next;
            this.tail.next = null;

        }
        this.length ++;
    }

    public Node removeLast() {
        Node temp = this.head;
        Node pre = this.head;
        if(this.length == 0) {
            System.out.println("Cannot remove node: list is empty");
            return null;
        }
        else {
            while(temp.next != null) {
                pre = temp;
                temp = temp.next;
            }

            this.tail = pre;
            this.tail.next = null;
            this.length --;
            if(this.length == 0) {
                this.head = null;
                this.tail = null;
            }

        }
        return temp;
    }

    public void prepend(int value) {
        Node newNode = new Node(value);
        if(this.length == 0) {
            this.setHead(newNode);
            this.setTail(newNode);
            this.tail.next = null;
        } else {
            newNode.next =this.head;
            this.setHead(newNode);
        }
        this.length ++;
    }

    public Node removeFirst() {
        Node temp = this.head;
        if(this.head == null) {
            System.out.println("Cannot remove node: list is empty");
        }else {
            this.setHead(this.head.next);
            this.length --;
            if(this.length == 0) {
                this.setTail(null);
            }
        }
        return temp;
    }

    public Node get(int index) {
        if(this.head != null) {
            if(index < 0 || index >= this.length) {
                System.out.println("Index out of range! [0,"+this.length+"[");
                return null;
            }else {
                Node temp = this.head;
                for(int i = 0; i < index ; i++) {
                    temp = temp.next;
                }
                return temp;
            }
        }else {
            System.out.println("List is empty...");
        }
        return null;
    }

    public boolean set(int value,int index) {
        Node temp = this.get(index);
        if(temp != null) {
            temp.value = value;
            return true;
        }
        return false;
    }

    public boolean insert(int index,int value) {
        if(index < 0 || index > this.length) {
            System.out.println("Index out of range!");
            return false;
        }

        if(index == 0) {
            this.prepend(value);
            return true;
        }
        if(index == this.length) {
            this.append(value);
            return true;
        }

        Node newNode = new Node(value);
        Node temp = this.get(index - 1);
        newNode.next = temp.next;
        temp.next = newNode;
        this.length ++;
        return true;

    }

    //

    public Node remove(int index) {

        if(index < 0 || index >= this.length) {
            System.out.println("Index out of range!");
            return null;
        }

        if(index == 0) {
            return this.removeFirst();
        }

        if(index == this.length - 1) {
            return this.removeLast();
        }

        Node prev = this.get(index - 1);
        Node temp = prev.next;
        prev.next = temp.next;
        temp.next = null;
        this.length --;
        return temp;
    }

    //
    public void reverse() {
        Node temp = this.head;
        this.head = this.tail;
        this.tail = temp;
        Node after = temp.next;
        Node before = null;
        for(int i= 0;i < this.length;i++) {
            after = temp.next;
            temp.next = before;
            before = temp;
            temp = after;
        }
    }

    // Interview questions
    // Find middle node without using length
    public Node findMiddleNode() {
        Node fast = this.head;
        Node slow = this.head;
        while(fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
    }
    // Has loop
    public boolean hasLoop() {
        Node fast = this.head;
        Node slow = this.head;
        while(fast != null && fast.next !=null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        if(slow == fast) {
            System.out.println("linkedlist has a loop");
            return true;
        }
        System.out.println("linkedlist has not a loop");
        return false;
    }
    // FindKthFromEnd
    public Node findKthFromEnd(int k) {
        Node fast = this.head;
        Node slow = this.head;

        for(int i=0;i < k;i++) {
            if(fast == null) {
                return null;
            }
            fast = fast.next;
        }

        while(fast != null) {
            slow= slow.next;
            fast = fast.next;
        }
        return slow;
    }
    // Partitions
    public void partitionList(int x) {
        Node dummy1 = new Node(0);
        Node dummy2 = new Node(0);
        Node lessThanChain = dummy1;
        Node greatThanChain = dummy2;
        Node current = this.head;
        if(this.head == null) {
            return;
        }
        while(current != null) {
            if(current.value < x) {
                lessThanChain.next = current;
                lessThanChain = current;
            }else {
                greatThanChain.next = current;
                greatThanChain = current;
            }
            current = current.next;
        }
        greatThanChain.next = null;
        lessThanChain.next = dummy2.next;
        this.head = dummy1.next;

    }
    // Remove duplicates
    public void removeDuplicates() {
        Node temp = this.head;
        Set<Integer> set = new HashSet<Integer>();
        while(temp != null) {
            set.add(temp.value);
            temp = temp.next;
        }

        System.out.println(set);


    }
}
