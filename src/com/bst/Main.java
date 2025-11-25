package com.bst;

public class Main {

    public static void main(String[] args){
        var bst = new BST();
        bst.rInsert(47);
        bst.rInsert(76);
        bst.rInsert(21);
        bst.rInsert(18);
        bst.rInsert(27);
        bst.rInsert(52);
        bst.rInsert(82);
        System.out.println("Root = "+bst.root.value);
        System.out.println("Root right= "+bst.root.right.value);
        System.out.println("Root left= "+bst.root.left.value);

        //
//        var results = bst.DFSPreOrder();
//        var results = bst.DSFPostOrder();
        var results = bst.DFSInOrder();
        System.out.println(results);


    }
}
