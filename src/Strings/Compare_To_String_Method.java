package Strings;

public class Compare_To_String_Method {
    public static int  compareto(String a , String b){
        int len = Math.min(a.length(), b.length());
        for(int i =0;i<len;i++){
            if(a.charAt(i) != b.charAt(i)){
                return a.charAt(i) - b.charAt(i);
            }
        }
        return a.length() - b.length();
    }
    public static void main(String[] args){
        String a = "Purab";
        String b = "Agarwal";
        System.out.println(a.concat(b));


        //System.out.println(compareto(a,b));
    }
}
