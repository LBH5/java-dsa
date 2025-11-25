package com.hashtable;

import java.util.ArrayList;

public class HashTable {
    private int size = 7;
    private Node[] dataMap;

    //
    public HashTable(){
        dataMap = new Node[size];
    }

    //
    public static class Node{
        private int value;
        private String key;
        private Node next;

        //
        public Node(String key,int value){
            this.key = key;
            this.value = value;
        }
    }

    // print the table
    public void printTable(){
        for (var i=0;i<dataMap.length;i++){
            System.out.println(i+": ");
            var temp = dataMap[i];
            while (temp!=null){
                System.out.println(" {"+temp.key+"= "+temp.value+"}");
                temp = temp.next;
            }
        }
    }

    // set
    public void set(String key,int value){
        var index = hash(key);
        var newNode = new Node(key,value);
        if(dataMap[index] == null) dataMap[index]=newNode;
        else {
            var temp = dataMap[index];
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
        }
    }
    // Get
    public int get(String key){
        var index = hash(key);
        var temp = dataMap[index];
        while (temp != null){
            if (temp.key.equals(key)){
                return  temp.value;
            }
            temp = temp.next;
        }
        return 0;
    }
    // keys
    public ArrayList<String> keys(){
        var allKeys = new ArrayList<String>();
         for (var i=0;i<dataMap.length;i++){
             var temp = dataMap[i];
             while (temp != null){
                 allKeys.add(temp.key);
                 temp = temp.next;
             }
         }
         return allKeys;
    }

    //
    private int hash(String key) {
        var hash = 0;
        var keyChars = key.toCharArray();
        for (var i = 0; i < keyChars.length; i++) {
            int asciiValue = keyChars[i];
            hash = (hash + asciiValue * 23) % dataMap.length;
        }
        return hash;
    }
}
