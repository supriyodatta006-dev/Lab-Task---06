//import java.io.*;
import java.util.*;

public class Java_Strings {

    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        String A=sc.next();
        String B=sc.next();
        sc.close();
        /* Enter your code here. Print output to STDOUT. */
        int l1 = A.length();
        int l2 = B.length();
        int sum = l1 + l2 ;
        System.out.println(sum);
        if (A.compareTo(B) > 0){
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
        char a1 = Character.toUpperCase(A.charAt(0));
        char b1 = Character.toUpperCase(B.charAt(0));
        System.out.println(a1 + A.substring(1) + " " + b1 + B.substring(1)  );
    }
}



