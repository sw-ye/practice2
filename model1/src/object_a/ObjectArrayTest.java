package object_a;

public class ObjectArrayTest {
    public static void main(String[] args) {
        Student[] students=new Student[3];
        students[0]=new Student("叶世雯",100);
        students[1]=new Student("车银优",90);
        students[2]=new Student("易烊千玺",80);
        for(int j=0;j<students.length-1;j++){
            for(int i=0;i<students.length-1-j;i++){
                if(students[i].getScore()<students[i+1].getScore()){
                    Student temp=students[i];
                    students[i]=students[i+1];
                    students[i+1]=temp;

                }
            }
        }
        for(int i=0;i<students.length;i++){
            System.out.println(students[i].getName()+"      "+students[i].getScore());
        }
    }
}
