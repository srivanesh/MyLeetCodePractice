package com.code.medium;

public class ClimbingStairs2 {

    public static void main(String[] args) {
//        int n = 4;
//        int[] costs = new int[]{1, 2, 3, 4};

        int n = 4;
        int[] costs = new int[]{5, 1, 6, 2};
        System.out.println(climbStairs(n,costs));
    }



    public static int climbStairs(int n, int[] costs) {
        int a =0, b=0, c= 0;
        for(int i=0; i < n; i++){
            int nextC = Math.min(Math.min(a+9, b+4), c+1) + costs[i];
            a = b;
            b = c;
            c = nextC;
        }
        return c;
    }
}