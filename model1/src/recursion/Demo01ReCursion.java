package recursion;

public class Demo01ReCursion {
    public static void main(String[] args) {
        method(3);
    }
    public static void method(int a){
        if(a==1){
            System.out.println(a);
            return;
        }
        System.out.println(a);
        a--;
        method(a);
    }
}
