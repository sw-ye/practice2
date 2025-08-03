package object_a;

public class Demo01 {
    public static void main(String[] args) {
        Person[] arr=new Person[3];
        Person p1=new Person("车银优",28);
        Person p2=new Person("叶世雯",25);
        Person p3=new Person("易烊千玺",25);
        arr[0]=p1;
        arr[1]=p2;
        arr[2]=p3;
        for(int i=0;i<arr.length;i++){
            System.out.println("姓名"+arr[i].getName()+"年龄"+arr[i].getAge());
        }
    }
}
