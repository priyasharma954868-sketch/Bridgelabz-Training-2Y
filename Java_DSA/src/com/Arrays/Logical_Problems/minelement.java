package com.Arrays.Logical_Problems;

public class minelement {
    public static void main(String[] args) {
        {
            int[] arr = {5, 2, 8, 1, 9};
            int mine = arr[0];
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] < mine) {
                    mine = arr[i];
                }
            }
            System.out.println("mine element = " + mine);
        }
    }
}

