package com.code.easy;

public class Fibonacci {
    public static void main(String[] args) {
        System.out.println("Fibonacci number is ::" + fib(10));
    }

    static long fib(long n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }

        if (n <= 1) {
            return n;
        }

        long prev2 = 0;
        long prev1 = 1;

        for (long i = 2; i <= n; i++) {
            long current = prev2 + prev1;
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}