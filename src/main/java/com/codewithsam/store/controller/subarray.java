package com.codewithsam.store.controller;

public class subarray {
    public static long countMajoritySubarrays(int[] nums, int target) {
        int count=0;
        for(int i=0;i<nums.length;i++){
            int majc=0;
            for(int j=i;j<nums.length;j++){
                if(nums[j]==target){
                    majc++;
                }
                else{
                    majc--;
                }
                if(majc>0){
                    count++;
                }
            }
        }
        return count;
    }

    static void main() {
        int [] nums={1,2,2,3};
        int target=2;
        System.out.println(countMajoritySubarrays(nums,target));
    }
}
