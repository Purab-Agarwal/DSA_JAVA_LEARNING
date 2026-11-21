package Strings;

public class Passing_String_To_Methods {
    public static void change(String x){
        x = "Kanu";
    }
    public static void main(String[] args){
        String x = "Purab Agarwal";
        System.out.println(x);
        change(x);
        System.out.println(x);

    }
}
