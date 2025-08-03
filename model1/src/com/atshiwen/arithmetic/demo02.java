package com.atshiwen.arithmetic;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class demo02 {
    public static void main(String[] args) {

 /*int[] arr = new int[10];
        int a[]=new int[3];
        int b[]=new int[]{1,2,3,4};
        int[] c=new  int[]{1,2,3,4};
        int[] d={1,2,3,4};*/

        /*int[] arr ={1,2,3,4,5};
        int sum= arr.length;
        System.out.println(sum);*/

        /*int[] arr=new int[3];
        arr[0]=10;
        arr[1]=20;
        arr[2]=30;*/

        /*String[] a=new String[3];
        a[0]="张三";
        a[1]="李四";
        a[2]="王五";*/

        /*int[] arr=new int[5];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }*/

       /* int[] arr=new int[10];
        Random rand=new Random();
        arr[0]=rand.nextInt(10)+1;*/

        /*int[] arr=new int[10];
        Random random=new Random();
        for(int i=0;i<arr.length;i++){
            arr[i]=random.nextInt(10);
        }*/

        /*String[] arr=new String[3];
        arr[0]="车银优";
        arr[1]="叶世雯";
        arr[2]="易烊千玺";
        System.out.println(arr[0]);*/

       /* int[] arr=new int[3];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int j=0;j<arr.length;j++){
            System.out.print(arr[j]+" ");
        }*/

        /*int[] arr={1,3,4,6,8};
        int max=arr[0];
        int min=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println(max);
        System.out.println(min);*/

        /*Random random = new Random();
        int[] arr = new int[10];
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(101);
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 3 == 0 && arr[i] % 5 == 0 && arr[i] % 7 != 0){
                count++;
            }
        }
        System.out.println(count);*/

        /*Random random=new Random();
        int[] arr=new int[50];
        int count=0;
        for(int i=0;i<arr.length;i++){
            arr[i]=random.nextInt(50);
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                count++;
            }
        }
        System.out.println(count);*/

        /*Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int flag=0;
        int[]arr={1,2,3,6,4,8,11,55,33};
        for(int i=0;i<arr.length;i++){
            if (n==arr[i]){
                System.out.println(i);
                flag++;
            }
        }
        if(flag==0){
            System.out.println("数据错误");
        }*/

        /*int[] arr1={1,2,3,4};
        int[] arr2=new int[4];
        for(int i=0;i<arr1.length;i++){
            arr2[i]=arr1[i];
        }
        System.out.println(Arrays.toString(arr2));*/

        /*int[] arr1={1,2,3,4};
        int[] arr2=new int[10];
        for(int i=0;i<arr1.length;i++){
            arr2[i]=arr1[i];
        }
        arr1=arr2;
        System.out.println(Arrays.toString(arr1));*/

        /*int[] arr1={1,2,3};
        int[] arr2={4,5,6};
        int[] new arr=new int[arr1.length+arr2.length];
        for(int i=0;i<arr1.length;i++){
            new arr[i]=arr1[i];
        }
        for(int i=0;i<arr2.length;i++){
            new arr[i+arr1.length]=arr2[i];
        }
        System.out.println(Arrays.toString(newarr));*/

        //int[][] arr=new int[m][n];   //m表示二维数组的长度;n表示二维数组中每一个一维数组的长度
        /*int[][] arr=new int[][]{{1,2,4,6},{4,2,7,5}};
        int[][] arr2={{1,4,3},{5,3,8}};*/

       /* String[][] arr={{"孙悟空","猪八戒","沙僧"},{"车银优","刘亦菲"},{"红楼梦","水浒传","西游记","三国演义"}};
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i].length);
        }*/

        /*String[][] arr={{"孙悟空","猪八戒","沙僧"},{"车银优","刘亦菲"},{"红楼梦","水浒传","西游记","三国演义"}};
        System.out.println(arr[1][0]);*/

        /*int[][] arr=new int[3][3];
        Random random=new Random();
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                arr[i][j]=random.nextInt(100);
            }
        }
        System.out.println(Arrays.deepToString(arr));*/

        String[][] arr=new String[3][3];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                arr[i][j]=sc.next();
            }
        }
        System.out.println(Arrays.deepToString(arr));
    }

}