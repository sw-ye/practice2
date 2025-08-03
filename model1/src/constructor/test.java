package constructor;

public class test {
    public static void main(String[] args) {
        Person person = new Person();
        Person person1 = new Person("车银优",29);
        System.out.println(person1.getName()+"<UNK>,<UNK>"+person1.getAge());
    }
}
