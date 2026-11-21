package Strings;

public class Count_Number_Of_Vowels {
    public static void main(String[] args){
        String s  = "buagubarinadiiabnianbinaerpinaebadbjabldeipuhrgyqhbigribpqegaeiou";
        int temp =0;
        for(int i =0;i<s.length();i++){
            if(s.charAt(i)== 'a' || s.charAt(i)== 'e' || s.charAt(i)== 'i' || s.charAt(i)== 'o' || s.charAt(i)== 'u'){
                temp++;
            }
        }
        System.out.println(temp);
    }
}
