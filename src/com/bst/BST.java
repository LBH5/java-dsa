package com.bst;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BST {

    Node root;

    //
    public static class Node{

        int value;
        Node left;
        Node right;

        public Node(int value){
            this.value = value;
        }
    }

    // Insert method
    public boolean insert(int value){
        var newNode = new Node(value);
        if(root == null) {
            root = newNode;
            return true;
        };
        var temp = root;
        while (true){
            if(newNode.value == temp.value) return false;
            if(newNode.value > temp.value){
                if(temp.right == null) {
                    temp.right = newNode;
                    return true;
                }
                else temp = temp.right;
            }else {
                if(temp.left == null) {
                    temp.left = newNode;
                    return true;
                }
                else temp = temp.left;
            }
        }
    }

    // Contains method
    public boolean contains(int value){
        var temp = root;
        while (temp != null){
            if(temp.value == value) return true;
            else if(value > temp.value) temp = temp.right;
            else temp = temp.left;
        }
        return false;
    }

    // Recursive contains method
    private boolean rContains(Node currentNode,int value){
        if (currentNode == null) return false;
        if(currentNode.value == value) return true;
        if(value < currentNode.value) return rContains(currentNode.left,value);
        return rContains(currentNode.right,value);
    }

    public boolean rContains(int value){
        return this.rContains(root,value);
    }
    //
    private Node rInsert(Node currentNode,int value){
        if(currentNode == null) return new Node(value);
        if(value < currentNode.value){
            currentNode.left = rInsert(currentNode.left,value);
        }
        if (value > currentNode.value){
            currentNode.right = rInsert(currentNode.right,value);
        }
        return currentNode;
    }
    public void rInsert(int value){
        if(root == null) root = new Node(value);
        rInsert(root,value);
    }

    //

    private int minValue(Node currentNode){
        while (currentNode.left != null){
            currentNode = currentNode.left;
        }
        return currentNode.value;
    }
    private Node deleteNode(Node currentNode,int value){
        if (currentNode == null) return null;
        if(value < currentNode.value){
            currentNode.left = deleteNode(currentNode.left,value);
        }else if (value > currentNode.value){
            currentNode.right = deleteNode(currentNode.right,value);
        }else {
            if(currentNode.left == null && currentNode.right == null){
                return null;
            }else if(currentNode.left == null){
                currentNode = currentNode.right;
            }else if(currentNode.right == null){
                currentNode = currentNode.left;
            }else {
                int subThreeMin = minValue(currentNode.right);
                currentNode.value = subThreeMin;
                currentNode.right = deleteNode(currentNode.right,subThreeMin);
            }
        }
        return currentNode;
    }

    public void deleteNode(int value){
        deleteNode(root,value);
    }

    //
    public ArrayList<Integer> DFS(){
        var currentNode = root;
        var results  = new ArrayList<Integer>();
        Queue<Node> queue = new LinkedList<>();
        queue.add(currentNode);
        while (!queue.isEmpty()){
            currentNode = queue.remove();
            results.add(currentNode.value);
            if(currentNode.left != null) queue.add(currentNode.left);
            if (currentNode.right != null) queue.add(currentNode.right);

        }
        return results;
    }

    //
    public ArrayList<Integer> DFSPreOrder(){
        var results = new ArrayList<Integer>();
        class Traverse{
            public Traverse(Node currentNode){
                results.add(currentNode.value);
                if(currentNode.left != null)
                    new Traverse(currentNode.left);
                if(currentNode.right != null)
                    new Traverse(currentNode.right);
            }
        }
        new Traverse(root);
        return results;
    }
    //
    public ArrayList<Integer> DSFPostOrder(){
        var results = new ArrayList<Integer>();
        class Traverse{
            public Traverse(Node currentNode){
                if(currentNode.left != null)
                    new Traverse(currentNode.left);
                if(currentNode.right != null)
                    new Traverse(currentNode.right);
                results.add(currentNode.value);
            }
        }
        new Traverse(root);
        return results;
    }

    //
    public ArrayList<Integer> DFSInOrder(){
        var results  = new ArrayList<Integer>();
        class Traverse{
            public Traverse(Node currentNode){
                if(currentNode.left != null)
                    new Traverse(currentNode.left);
                results.add(currentNode.value);
                if(currentNode.right != null)
                    new Traverse(currentNode.right);
            }
        }
        new Traverse(root);
        return results;
    }

}
