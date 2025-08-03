package object_a;

public class test {
    public static void main(String[] args) {
        Citizen citizen=new Citizen();
        citizen.name="车银优";
        citizen.idCard="123456789";
        citizen.birthday.year=1999;
        citizen.birthday.month=1;
        citizen.birthday.day=1;
        System.out.println(citizen.name+citizen.idCard);
    }
}
