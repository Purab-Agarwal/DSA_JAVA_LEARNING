package Strings;

import java.util.Scanner;

public class Count_Digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = ""+n;
        System.out.println(s.length());

        String str = "1324567898";
        int a = Integer.parseInt(str);
        System.out.print(a+1);
    }
}
