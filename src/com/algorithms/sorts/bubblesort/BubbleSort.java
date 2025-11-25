package com.algorithms.sorts.bubblesort;

import java.util.Arrays;

public class BubbleSort {

    // Sorting
    public static void bubbleSort(int[] array){
        for (var i=0;i<array.length-1;i++){
            for(var j=0;j< array.length-i-1;j++){
                if(array[j] > array[j+1]){
                    var temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                }
            }
        }
    }
    public static void main(String[] args){
        var nums = new int[]{4,2,6,5,1,3};
        System.out.println(Arrays.toString(nums));
        bubbleSort(nums);
        System.out.println(Arrays.toString(nums));
    }
}
