package Var;

public class Demo03Var {
    public static void main(String[] args) {
        String result=concat("~","车银优","叶世雯","易烊千玺");
        System.out.println(result);
    }
    public static String concat(String regex,String...s){
        String str="";
        for(int i=0;i<s.length;i++){
            str+=s[i]+regex;
        }
        return str;
    }
}
