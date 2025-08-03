package com.atshiwen.arithmetic;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class demo01 {
    public static void main(String[] args) {

       /* Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();         输入语句
        System.out.println(a);*/

        /*Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();         三个数比大小
        int temp=a>b?a:b;
        int max=temp>c?temp:c;
        System.out.println(max);*/

        /*Random rand=new Random();
        int a=rand.nextInt(10)+1;        随机数
        System.out.println(a);*/

        /*Scanner sc=new Scanner(System.in);
        System.out.println("请做出评价:");
        int a=sc.nextInt();
        switch (a){                //byte short int char 枚举类型 string
            case 1:
                System.out.println("满意");
                break;
                case 2:
                    System.out.println("<一般>");
                    break;
                    case 3:
                        System.out.println("<不满意>");
                        break;
            default:
                System.out.println("无");
                break;
        }*/

        /*Scanner sc=new Scanner(System.in);
        System.out.println("请输入一个月份:");
        int a=sc.nextInt();
        switch (a){
            case 12:
            case 1:
            case 2:
                System.out.println("winter");
                break;
            case 3:
            case 4:
            case 5:
                    System.out.println("spring");
                    break;
            case 6:
            case 7:
            case 8:
                        System.out.println("summer");
                        break;
            case 9:
            case 10:
            case 11:
                            System.out.println("autumn");
                            break;
            default:
                    System.out.println("error");
                    break;}*/

       /* Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        if (a==b){
            System.out.println("相等");
        }else {
            System.out.println("不相等");
        }*/

       /* Random random=new Random();
        int a=random.nextInt(1000);
        System.out.println(a);
if (a%2==0){
    System.out.println("是偶数");
}
else {
    System.out.println("是奇数");
}*/

       /* Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int temp=0;
        if (a>b){
            temp=a;
        }else {
            temp=b;
        }
        if (temp>c){
            System.out.println(temp);
        }
        else{
            System.out.println(c);}*/

        /*Scanner sc=new Scanner(System.in);
        System.out.println("请输入年份");
        int year=sc.nextInt();
        if (year%4==0&&year%100!=0||year%400==0){
            System.out.println("二月有29天");
        }
        else{
            System.out.println("二月有28天");
        }*/

        /*Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        if(age>=0&&age<=6){
            System.out.println("婴幼儿");
        }else  if(age>6&&age<=18){
            System.out.println("青少年");
        }else  if(age>18&&age<=50){
            System.out.println("中年");
        }else  if(age>50&&age<=100){
            System.out.println("老年");
        }else {
            System.out.println("不符合实际");
        }*/

        /*Scanner sc=new Scanner(System.in);
        int year=sc.nextInt();
        int month=sc.nextInt();
        if(month==1 || month==3 || month==5 || month==7 || month==8 || month==10 || month==12){
            System.out.println("在"+year+"的"+month+"有31天");
        }else if(month==4 || month==6 || month==9 || month==11){
            System.out.println("在"+year+"的"+month+"有30天");
        }else if(month==2&&year%4==0&&year%100!=0||year%400==0) {
            System.out.println("在"+year+"的"+month+"有29天");
        }else {
            System.out.println("在"+year+"的"+month+"有28天");
        }*/

     /*int sum=0;
     for (int i=1;i<=10;i++){
     sum+=i;}
     System.out.println(sum);*/

       /* int sum=0;
        for(int i=1;i<=100;i++){
            if(i%2==0){
                sum+=i;
            }
        }
        System.out.println(sum);*/

        /*int count=0;
        for(int i=1;i<=100;i++){
            if(i%2==0){
                count++;
            }
        }
        System.out.println(count);*/

        /*int a=0;
        while (a<10){
            System.out.println(a);
            a++; }*/

        /*int sum=0;
        int i=1;
        while(i<=6){
            sum=sum+i;
            i++;
        }
        System.out.println(sum);*/

        /*int a=0;
        do {
            a=a+1;
        }while (a<10);
        System.out.println(a);*/

        /*for(int j=0;j<6;j++){
            for(int k=0;k<6;k++){
                System.out.print("* ");
            }
            System.out.println();
        }*/

       /* for (int i = 1; i <= 5; i++) {
            for (int j = 1; j < i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }*/

       /* for (int i = 1; i <= 8; i++) {
            for (int j = 1; j <= 8-i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }*/

        /*Scanner sc=new Scanner(System.in);
        Random rand=new Random();
        int b=rand.nextInt(100)+1;
        while(true) {
            System.out.println("请猜一个数:");
            int a = sc.nextInt();
            if(a>b){
                System.out.println("猜大了");
            } else if (a<b) {
                System.out.println("猜小了");
            } else if (a==b) {
                System.out.println("猜对了");
                break;
            }
        }*/




        }


    }


