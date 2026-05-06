//import java.io.*;
import java.util.*;

public class String_Reverse {

    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        String A=sc.next();
        sc.close();
        /* Enter your code here. Print output to STDOUT. */
        StringBuilder reversed = new StringBuilder(A);
        reversed.reverse();
        if (A.equals(reversed.toString())) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}



