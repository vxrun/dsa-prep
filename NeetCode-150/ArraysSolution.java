import java.util.*;

public class ArraysSolution {

    public static void main(String[] args) {
        ArraysSolution solution = new ArraysSolution();
        var sol = solution.isAnagram("rat", "car");
        System.out.println(sol);
    }

    /**
     * @question:
     * Given an array of strings strs, group the anagrams together. You can return the answer in any order.
     *
     * @example:
     *  Input: strs = ["eat","tea","tan","ate","nat","bat"]
     * Output: [["bat"],["nat","tan"],["ate","eat","tea"]]
     *
     * @explanation:
     * There is no string in strs that can be rearranged to form "bat".
     * The strings "nat" and "tan" are anagrams as they can be rearranged to form each other.
     * The strings "ate", "eat", and "tea" are anagrams as they can be rearranged to form each other.
     *
     * @solution:
     * all anagrams when sorted will result in same string.
     * make map and use that to make the list.
     * */
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String str: strs){
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray);
            String sortedString = new String(charArray);
            map.computeIfAbsent(sortedString, k->new LinkedList<>()).add(str);
        }
        List<List<String>> sol = new LinkedList<>();
        for(List<String> list : map.values()){
            sol.add(list);
        }
        return sol;
    }


    /**
     * @question:
     * You are given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.
     * You may assume that each input would have exactly one solution, and you may not use the same element twice.
     * You can return the answer in any order.
     *
     * @example:
     * Input: nums = [2,7,11,15], target = 9
     * Output: [0,1]
     *
     * @hint:
     * key-> refer to target-num. Use HashMap to store.
     * */
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> set = new HashMap<>();
        int i = 0;
        for(int num: nums){
            if(set.containsKey(target-num))
                return new int[]{set.get(target - num), i};
            set.put(num, i);
            i++;
        }
        return new int[] {-1};
    }

    /**
     * @question:
     *  Given two strings s and t, return true if t is an anagram of s, and false otherwise.
     * @example:
     * Input: s = "anagram", t = "nagaram"
     * Output: true
     * @hint:
     * used int[] char of size 26;
     * added and subtracted 1. if not zero false.
     * */
    public boolean isAnagram(String s, String t) {
        int[] chars = new int[26];
        for(char c: s.toCharArray()){
            chars[c-'a']++;
        }
        for(char c: t.toCharArray()){
            chars[c-'a']--;
        }
        for(int c: chars){
            if(c!=0) return false;
        }
        return true;
    }

    /**
     * @question:
     * Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.
     * @example
     * Input: nums = [1,2,3,1]
     * Output: true
     * @explanation:
     * The element 1 occurs at the indices 0 and 3.
     * @hint:
     * Used HashSet
     * */
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num: nums){
            if(set.contains(num))
                return true;
            set.add(num);
        }
        return false;
    }


}

