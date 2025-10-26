package com.dsa.recusrion;

public class IntroToRecursion {
    public static void main(String[] args) {
        print(5);
        print1_Num(10);
        printEven(10);
        printNum_1(10);

        printN_1Even(12);
    }
    static void print(int n){
        if(n==0){
            System.out.println("Happy Birthday");
            return;
        }
        System.out.println(n+" Days left for Birthday ");
        print(n-1);
    }
    public static void print1_Num(int n){
        if (n == 1) {
            System.out.println(n);
            return;
        }
        System.out.println(n);
        print1_Num(n-1);
    }
    static void printEven(int n){
        if(n==2){
            System.out.println(n);
            return;
        }
        if (n%2==0){
            System.out.println(n);
            printEven(n-2);
        }else {
            printEven(n - 1);
        }
    }
    static void printN_1Even(int N){
//        if(N==2){
//            System.out.println(N);
//            return;
//        }
//        if (N%2==0){
//            printN_1Even(N-2);
//            System.out.println(N);
//
//        }else {
//            printN_1Even(N - 1);
//        }
        if (N < 2) return;           // handle N==0, N==1 and negatives
        if (N % 2 != 0) N = N - 1;   // make N even
        printN_1Even(N - 2);         // recurse for smaller even
        System.out.println(N);
    }
    static void printNum_1(int N){
        if(N==1){
            System.out.println(N);
            return;
        }
        printNum_1(N-1);
        System.out.println(N);
    }
}
