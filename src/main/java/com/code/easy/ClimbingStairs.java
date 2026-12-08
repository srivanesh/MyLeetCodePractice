package com.code.easy;

public class ClimbingStairs {
    public static void main(String[] args) {
        System.out.println("Result of Climbing Stairs::"+climbStairs(4));
    }

    public static int climbStairs(int n) {
        if ( n < 1){
            throw new NumberFormatException("Not an Nuber");
        }

        if( n == 1){
            return n;
        }

        int stepPrev2 = 1;
        int stepPrev1 = 1;
        for (int i=2; i<= n; i++){
            int current = stepPrev2 + stepPrev1;
            stepPrev2 = stepPrev1;
            stepPrev1 = current;
        }

        return stepPrev1;
    }
}
