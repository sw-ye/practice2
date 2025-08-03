package Var;

public class Demo01Var {
    public static void main(String[] args) {
        sum(1,3,4);
        sum1(3,5,3,8,5,9);
    }
    public static void sum(int...arr){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        System.out.println(sum);
    }

    public static void sum1(int i,int...arr){

    }
}
