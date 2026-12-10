package com.code.medium;

public class HouseRobber {

    static void main() {
        System.out.println(new int[]{2,3,2});
    }

    static int robHouse(int[] nums){
        int n = nums.length;;
        if(n ==0 ) return 0;
        if( n ==1 ) return  nums[0];

        int prev1 = nums[0];
        int prev2 = 0;
        for (int i=1; i<n; i++){
            int current = Math.max(prev1, prev2 + nums[i]);
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}
