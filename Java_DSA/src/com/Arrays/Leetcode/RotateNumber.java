package com.Arrays.Leetcode;

public class RotateNumber {
    public void rotate(int[] nums, int k) {
        k =k%nums.length;
        int n = nums.length - 1;
        reverse(nums, 0 ,n);
        reverse(nums,0,k-1);
        reverse(nums, k, n);
    }

    public static void reverse(int[] nums,int i , int j) {
        while(i<j){
            int temp= nums[i];
            nums[i]=nums[j];
            nums[j]=temp;
            i++;
            j--;
        }
    }
    public static void main(String[] args) {
        RotateNumber r = new RotateNumber();
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        r.rotate(arr,3);

    }
}

