package recursion;

public class Demo02ReCuision {
    public static void main(String[] args) {
        int method=method(3);
        System.out.println(method);
    }
    public static int method(int a){
        if(a==1){
            return 1;
        }
        return a*method(a-1);
    }
}
