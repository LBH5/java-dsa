package com.heaps;

import java.util.ArrayList;
import java.util.List;

public class Main {


    //
    public static  int findKthSmallest(int[] nums,int k){
        var heap = new Heap();
        for(var num:nums){
            heap.insert(num);
            if(heap.getHeap().size()>k) heap.remove();
        }
        return heap.remove();
    }
    //
//    public static List<Integer> streamMax(int[] nums){
//        var list  = new ArrayList<Integer>();
//        for(var i=0;i<nums.length;i++){
//            var max = nums[i];
//            for(var j=0;j<i+1;j++){
//                if (nums[j]>max) max=nums[j];
//            }
//            list.add(max);
//        }
//        return list;
//    }
    public static List<Integer> streamMax(int[] nums){
        var list = new ArrayList<Integer>();
        var heap = new Heap();
        for (var num:nums){
            heap.insert(num);
            var removedItem = heap.remove();
            list.add(removedItem);
            heap.insert(removedItem);
        }
        return list;
    }

    public static void main(String[] args){

//        var heap = new Heap();
//        heap.insert(95);
//        heap.insert(75);
//        heap.insert(80);
//        heap.insert(55);
//        heap.insert(60);
//        heap.insert(50);
//        heap.insert(65);
//        System.out.println(heap.getHeap());
//        heap.remove();
//        System.out.println(heap.getHeap());
//        heap.remove();
//        System.out.println(heap.getHeap());
//        int[] numss = {7, 10, 4, 3, 20, 15};
//        int k = 3;
//        System.out.println(findKthSmallest(numss, k));
        int[] nums = {1, 5, 2, 9, 3, 6, 8};
        List<Integer> result = streamMax(nums);
        System.out.println(result);
    }
}
