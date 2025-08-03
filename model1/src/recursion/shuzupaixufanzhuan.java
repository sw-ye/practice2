package recursion;

public class shuzupaixufanzhuan {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7};
        for (int min=0,max=arr.length-1;min<max;min++,max--){
            int temp=arr[min];
            arr[min]=arr[max];
            arr[max]=temp;
        }
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }

        /*for(int j=0;j<arr.length-1;j++){
            for(int i=0;i< arr.length-1-j;i++){
                if(arr[i]<arr[i+1]){
                    int temp=arr[i];
                    arr[i]=arr[i+1];
                    arr[i+1]=temp;
                }
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }*/
    }
}
