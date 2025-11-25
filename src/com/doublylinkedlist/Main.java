package com.doublylinkedlist;

public class Main {
    public static void main(String[] args){
        DoublyLinkedList list = new DoublyLinkedList();
        list.append(1);
        list.append(2);
        list.append(3);
        list.append(2);
        list.swapPairs();
        list.printList();

//        list.append(9);
//        list.append(5);
//        System.out.println(list.removeFirst());
//        list.removeLast();
//        System.out.println("head ="+ list.getHead());
//        System.out.println("tail ="+ list.getTail());
//        System.out.println("length = "+ list.getLength());
//        list.printList();
////        list.reverse();
    }

}
