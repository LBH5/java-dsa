package com.hashtable;

import java.util.*;

public class Main {

//    public static int ItemInCommon(int[] arrayOne,int[] arrayTwo){
//        for (var i=0;i<arrayOne.length;i++){
//            for (var j=0;j<arrayTwo.length;j++){
//                if(arrayOne[i] == arrayTwo[j])
//                    return arrayOne[i];
//            }
//        }
//        return 0;
//    }
    public static boolean ItemInCommon(int[] arrayOne,int[] arrayTwo){
        var hashMap = new HashMap<Integer,Boolean>();
        for (var i:arrayOne){
            hashMap.put(i,true);
        }
        for (var i:arrayTwo){
            if (hashMap.get(i) != null) return true;
        }
        return false;
    }

    public static List<Integer> findDuplicates(int[] nums){
        var hashMap = new HashMap<Integer,Integer>();
        var duplicates = new ArrayList<Integer>();
        for (var num:nums){
            hashMap.put(num,hashMap.getOrDefault(num,0)+1);
        }
        for(var entry:hashMap.entrySet()){
            if(entry.getValue()>1) duplicates.add(entry.getKey());
        }

        return duplicates;
    }

    //
    public static Character firstNonRepeatingChar(String word){
        var hashMap = new HashMap<Character,Integer>();
        for(var ch:word.toCharArray()){
            hashMap.put(ch,hashMap.getOrDefault(ch,0)+1);
        }
        for(var i=0;i<word.length();i++){
            var ch = word.charAt(i);
            if(hashMap.get(ch) == 1) return ch;
        }
       return null;
    }

    //
    public static List<List<String>> groupAnagrams(String[] words){
        var hashMap = new HashMap<String,List<String>>();
        for(var word :words){
            var chars = word.toCharArray();
            Arrays.sort(chars);
            var sortedWord = new String(chars);
            if (hashMap.containsKey(sortedWord)){
                hashMap.get(sortedWord).add(word);
            }else {
                var group = new ArrayList<String>();
                group.add(word);
                hashMap.put(sortedWord,group);
            }
        }
        return new ArrayList<>(hashMap.values());
    }

    //
    public static int[] twoSum(int[] nums,int target){
        var hashMap = new HashMap<Integer,Integer>();
        for (var i=0;i<nums.length;i++){
            var num = nums[i];
            var difference = target - num;
            if(hashMap.containsKey(difference)){
                return new int[]{hashMap.get(difference),i};
            }
            hashMap.put(num,i);
        }
        return new int[0];
    }

    public static int[] subarraySum(int[] nums,int target){
        var hashMap = new HashMap<Integer,Integer>();
        var sum = 0;
        for (var i=0;i<nums.length;i++){
            sum += nums[i];
            if(hashMap.containsKey(sum - target)){
                return new int[]{hashMap.get(sum-target)+1,i};
            }
            hashMap.put(nums[i],i);
        }
        return new int[0];
    }
    //
    public static List<Integer> removeDuplicates(List<Integer> myList){
        var hashSet = new HashSet<Integer>(myList);
        return new ArrayList<Integer>(hashSet);
    }

    //
    public static boolean hasUniqueChars(String word){
        var hashSet = new HashSet<Character>();
        var arrayChars = word.toCharArray();
        for(var ch:arrayChars) hashSet.add(ch);
        return hashSet.size() == word.length();
    }
    //
    public static List<int[]> findPairs(int[] arr1, int[] arr2, int target){
        var hashSet = new HashSet<Integer>();
        var pairs = new ArrayList<int[]>();
        for(var i:arr1) hashSet.add(i);
        for (var j:arr2){
            var dif = target - j;
            if(hashSet.contains(dif)){
                pairs.add(new int[]{j,dif});
            }
        }
        return pairs;
    }

    //
    public static int longestConsecutiveSequence(int[] nums){
        var hashSet = new HashSet<Integer>();
        for(var i:nums)hashSet.add(i);
        var longestTrack = 1;
        for (var i=0;i<nums.length;i++){
            var currentNum = nums[i];
            if(!hashSet.contains(currentNum - 1)){
                while (hashSet.contains(currentNum+1)){
                    longestTrack++;
                    currentNum++;
                }
            }
        }
        return longestTrack;

    }
    //<-|->//
    public static void main(String[] args){
        var hashTable = new HashTable();
        hashTable.set("nails",100);
        hashTable.set("tile",50);
        hashTable.set("lumber",80);
        hashTable.set("bolts",200);
        hashTable.set("screws",140);
        hashTable.printTable();
        System.out.println("lumber:"+hashTable.get("nails"));
        System.out.println(hashTable.keys());

        var arrayOne = new int[] {1,3,5,6,7,7,2,3,1};
        var arrayTwo = new int[] {3,3};
        var word = "leetcode";
        var hello = "hello";
        System.out.println("Common item:"+ItemInCommon(arrayOne,arrayTwo));
        System.out.println("Duplicates:"+findDuplicates(arrayOne));
        System.out.println("First non duplicate character:"+firstNonRepeatingChar("aabbcc"));
        var words = new String[]{"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(groupAnagrams(words));
        System.out.println("Indices:"+ Arrays.toString(twoSum(arrayOne, 14)));
        int[] nums1 = new int[]{1, 2, 3, 4, 5};
        int target1 = 9;
        var result1 = subarraySum(nums1, target1);
        System.out.println(Arrays.toString(result1));
        var myList = List.of(1, 2, 3, 4, 1, 2, 5, 6, 7, 3, 4, 8, 9, 5);
        System.out.println(removeDuplicates(myList));
        System.out.println(hasUniqueChars("abcdefg"));
        System.out.println(hasUniqueChars("hello"));
        System.out.println(hasUniqueChars(""));
        System.out.println(hasUniqueChars("0123456789"));
        System.out.println(hasUniqueChars("abacadaeaf"));
        //
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {2, 4, 6, 8, 10};
        int target = 7;
        System.out.println("[");
        for (var array:findPairs(arr1,arr2,target)){
            System.out.println(Arrays.toString(array));
        }
        System.out.println("]");
        int[]  nums = {100, 4, 5,200, 1, 3, 2,0};
        System.out.println(longestConsecutiveSequence(nums));


    }
}
