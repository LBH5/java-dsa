package com.algorithms.sorts.insertionsort;

import java.util.Arrays;

public class InsertionSort {

    public static void insertionSort(int[] array){
        for (var i=1;i<array.length;i++){
            var temp = array[i];
            var j = i-1;
            while (j > -1 && temp < array[j]){
                array[j+1] = array[j];
                array[j] = temp;
                j--;
            }
        }
    }

    public static void main(String[] args){
        var nums = new int[]{4,2,6,5,1,3};
        System.out.println(Arrays.toString(nums));
        insertionSort(nums);
        System.out.println(Arrays.toString(nums));
    }
}
