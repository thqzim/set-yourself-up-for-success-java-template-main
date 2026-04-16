package org.example;

import java.util.ArrayList;
public class App {
    public static void main(String[] args) {

        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(1);
        nums.add(3);
        nums.add(3);
        nums.add(5);
        nums.add(5);
        ArrayList<Integer> result = RemoveDuplicates.removeDuplicates(nums);
        System.out.println(result);
    }
}