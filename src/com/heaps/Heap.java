package com.heaps;

import java.util.ArrayList;
import java.util.List;

public class Heap {

    private final List<Integer> heap = new ArrayList<>();

    //
    public List<Integer> getHeap(){
        return new ArrayList<Integer>(this.heap);
    }

    //

    private int leftChild(int index){
        return 2 * index + 1;
    }

    private int rightChild(int index){
        return 2 * index + 2;
    }

    private int parent(int index){
        return (index - 1) / 2 ;
    }

    private void swap(int index1,int index2){
        var temp = heap.get(index1);
        heap.set(index1, heap.get(index2));
        heap.set(index2,temp);
    }

    //
    public void insert(int value){
        heap.add(value);
        var current = heap.size()-1;
        while (current > 0 && heap.get(current) > heap.get(parent(current))){
            swap(current,parent(current));
            current = parent(current);
        }
    }

    //
    public Integer remove(){
        if(heap.isEmpty()) return null;
        if(heap.size() == 1) return heap.removeFirst();
        var max = heap.getFirst();
        heap.set(0, heap.removeLast());
        sinkDown(0);
        return max;
    }

    //
    private void sinkDown(int index){
        var current = index;
        while (true){
            var leftIndex = leftChild(current);
            var rightIndex = rightChild(current);
            if(leftIndex < heap.size() && heap.get(leftIndex) > heap.get(current)){
                current = leftIndex;
            }
            if(rightIndex< heap.size() && heap.get(rightIndex) > heap.get(current)){
                current = rightIndex;
            }
            if(current != index){
                swap(index,current);
                index = current;
            } else{
                return;
            }
        }
    }

}
