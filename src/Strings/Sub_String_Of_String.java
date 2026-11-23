package Strings;

public class Sub_String_Of_String {
    public static void main(String[] args){
        String s = "Gopi";
        for(int i = 0;i<=s.length();i++){
            for(int j = i+1;j<=s.length();j++){
                System.out.print(s.substring(i,j)+" ");
            }
            System.out.println();
        }
    }
}
