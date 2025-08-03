package com.atshiwen.arithmetic;

import java.util.Scanner;

public class method {
    public static void main(String[] args) {
     //int a=3,b=4;
        /*sum(10,3);
        System.out.println(sum1());
        int sum2=sum2(12,43);
        System.out.println(sum2);
        int i=13;
        int j=23;
        boolean result=compare(i,j);
        System.out.println(result);
        Scanner sc=new Scanner(System.in);
        int a4=sc.nextInt();
        String date=compare1(a4);
        System.out.println(date);
        int ye=sum3();
        System.out.println(ye);
        ying(3);*/
        int[] arr1={1,2,3};
        shuzu(arr1);
    }
    public static void sum(int a,int b){
        int sum=a+b;
        System.out.println(sum);
    }

    public static int sum1(){
        int a1=1;
        int b1=5;
        int sum1=a1+b1;
        return sum1;
    }
    public static int sum2(int a2,int b2){
        int sum2=a2+b2;
        return sum2;
    }
    public static boolean compare(int a,int b){
        Scanner sc=new Scanner(System.in);
        if (a>b){
            return true;
        }else  {
            return false;
        }
    }

    public static String compare1(int a4){
        if(a4%2==0){
            return "偶数";
        }else  {
            return "奇数";
        }
    }

    public static int sum3(){
        int sum4=0;
        for (int i=0;i<=100;i++){
            sum4+=i;
        }
        return sum4;
    }
    public static void ying(int a5){
        for(int i=1;i<=a5;i++){
            System.out.println("我是一个优秀的人");
        }
    }
    public static void shuzu(int[] arr2){
        for(int i=0;i<=arr2.length;i++){
            System.out.println(arr2[i]);
        }
    }

}
