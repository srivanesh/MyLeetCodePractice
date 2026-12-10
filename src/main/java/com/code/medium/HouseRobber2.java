package com.code.medium;


import static com.code.medium.HouseRobber.robHouse;

public class HouseRobber2 {

    public static void main(String[] args) {
        System.out.println(robHouse(new int[]{1, 2, 3, 1}));
        System.out.println(robHouse(new int[]{2, 3, 2}));
        System.out.println(robHouse(new int[]{1, 2, 3}));
    }

    static int robHouse(int[] nums){
        int n = nums.length;
        if( n == 0 ) return 0;
        if( n == 1) return nums[0];

        return Math.max(robLinear(nums,0,n-2),
                robLinear(nums,1,n-1));
    }

     static int robLinear(int[] nums, int start, int end){
        int prev1 = 0, prev2 = 0;
        for(int i=start; i <= end; i++){
            int current = Math.max(prev1, prev2 + nums[i]);
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }
}
