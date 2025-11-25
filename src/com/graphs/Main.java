package com.graphs;

public class Main {


    public static  void main(String[] args){

        var graph = new Graph();
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");
        graph.addVertex("E");
        graph.addEdge("A","B");
        graph.addEdge("A","B");
        graph.addEdge("A","E");
        graph.addEdge("B","C");
        graph.addEdge("C","D");
        graph.addEdge("D","E");
        graph.printGraph();
        graph.removeVertex("E");
        graph.printGraph();


    }
}
