package com.graphs;

import java.util.ArrayList;
import java.util.HashMap;

public class Graph {
    private final HashMap<String, ArrayList<String>> adjList = new HashMap<>();

    //
    public boolean addVertex(String vertex){
        if (adjList.containsKey(vertex)) return false;
        adjList.put(vertex, new ArrayList<String>());
        return true;
    }
    //

    public boolean addEdge(String vertex1,String vertex2){
        var vertexOne = adjList.get(vertex1);
        var vertexTwo = adjList.get(vertex2);
        if((vertexOne != null && !vertexOne.contains(vertex2))
                && vertexTwo != null && !vertexTwo.contains(vertex1)){
            vertexOne.add(vertex2);vertexTwo.add(vertex1);
            return true;
        }
        return false;
    }

    //
    public boolean removeEdge(String vertex1,String vertex2){
        var vertexOne = adjList.get(vertex1);
        var vertexTwo = adjList.get(vertex2);
        if((vertexOne != null && vertexOne.contains(vertex2))
                && vertexTwo != null && vertexTwo.contains(vertex1)){
            vertexOne.remove(vertex2);vertexTwo.remove(vertex1);
            return true;
        }
        return false;
    }

    //
    public boolean removeVertex(String vertex){
        var existingVertex = adjList.get(vertex);
        if(existingVertex != null && !existingVertex.isEmpty()){
            for (var ver:existingVertex){
                var tempVer = adjList.get(ver);
                if(tempVer != null) tempVer.remove(vertex);
            }
            adjList.remove(vertex);
            return true;
        }
        return false;
    }

    //
    public void printGraph(){
        System.out.println(adjList);
    }
}
