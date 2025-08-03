package Private;

import javax.swing.plaf.SliderUI;

public class Person {

        private String name;
        private int age;

        //为name提供get/set方法
    public void setName(String xingming) {
        this.name = xingming;
    }
    public String getName(){
        return this.name;
    }
    public void setAge(int nianling) {
        if (nianling <= 0 || nianling > 100) {
            System.out.println("错误数据");
        } else {
            this.age = nianling;
        }
    }
    public int getAge(){
        return this.age;
    }

    }



