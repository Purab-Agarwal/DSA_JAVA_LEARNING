package Strings;

public class String_Builders {
    public static void main(String[] args){
        StringBuilder s = new StringBuilder(7);
        s.append("Agarwal");
        System.out.print(s + " " + s.capacity() );
    }
}
