package constructor;

public class Person {
    private String name;
    private int age;

    public Person() {
        System.out.println("无参构造");
    }

    public Person(String name, int age) {
        this.name = name;//有参构造
        this.age=age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public int getAge() {
        return age;
    }
}
