package com.algorithms.sorts.selectionsort;

import java.util.Arrays;

public class SelectionSort {

    public static void selectionSort(int[] array){

        for (var i=0;i<array.length;i++){
            var minIndex = i;
            for(var j=i+1;j<array.length;j++){
                if(array[minIndex] > array[j]) {
                    minIndex = j;
                }
            }
            if(i != minIndex){
                var temp = array[i];
                array[i] = array[minIndex];
                array[minIndex] = temp;
            }
        }
    }

    public static void main(String[] args){
        var nums = new int[]{4,2,6,5,1,3};
        System.out.println(Arrays.toString(nums));
        selectionSort(nums);
        System.out.println(Arrays.toString(nums));
    }
}
