package recursion;

public class erfengchazhao {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8,9,10};
        int index=binary(arr,8);
        System.out.println(index);
    }
    public static int binary(int[] arr,int data){
        int min=0;
        int mid=0;
        int max=arr.length-1;
        while (min<=max){
            mid=(min+max)/2;
            if (data<arr[mid]){
                max=mid-1;
            }else if (data>arr[mid]){
                min=mid+1;
            }else {
                return mid;
            }
        }
        return -1;
    }
}
