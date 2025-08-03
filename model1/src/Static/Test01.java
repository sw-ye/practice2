package Static;


public class Test01 {
    public static void main(String[] args) {

        //静态成员赋值
        Student.classRoom = "666";
        Student s1 = new Student();
        s1.name="车银优";
        s1.age=28;
        //s1.classRoom="111";
        System.out.println("姓名"+s1.name+"年龄"+s1.age+"班级"+Student.classRoom);

        System.out.println("分割线---------------------");

        Student s2 = new Student();
        s2.name="叶世雯";
        s2.age=25;
       // s2.classRoom="111";
        System.out.println("<UNK>"+s2.name+"<UNK>"+s2.age+"<UNK>"+Student.classRoom);
    }
    public
    int[] arr={1,4,2,6,8};

}
