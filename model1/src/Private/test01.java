package Private;

public class test01 {
    public  static void main(String[] args) {
        Person person = new Person();
        /*person.name="车银优";
        person.age="28";*/
        person.setName("车银优");
        person.setAge(28);
        String name=person.getName();
        int age=person.getAge();
        System.out.println("姓名:"+name+"年龄:"+age);

    }
}
