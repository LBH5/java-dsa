package com.linkedlist;

public class Main {

    public static void main(String[] args) {
        LinkedList linkedlist = new LinkedList(2);
        linkedlist.append(8);
        linkedlist.append(5);
        linkedlist.append(10);
        linkedlist.printList();
        linkedlist.removeDuplicates();
//		linkedlist.partitionList(5);
        linkedlist.printList();
//		linkedlist.getTail().next = linkedlist.getHead().next;
//		linkedlist.insert(1, 5);
//		linkedlist.getLength();
//		linkedlist.getHead();
//		linkedlist.getTail();
//		linkedlist.reverse();
//		System.out.println(linkedlist.findMiddleNode());
//		linkedlist.hasLoop();
//		System.out.println(linkedlist.findKthFromEnd(5));
    }

}
