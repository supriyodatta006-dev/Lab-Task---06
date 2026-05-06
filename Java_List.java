import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Java_List{

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner in = new Scanner(System.in);
        int N = in.nextInt();
        List<Integer> list = new ArrayList<Integer>();
        for(int i=0; i<N; i++){
            list.add(in.nextInt());
        }
        int Q = in.nextInt();
        for(int a0 = 0; a0 < Q; a0++){
            String op = in.next();
            if(op.equals("Insert")){
                int x = in.nextInt();
                int y = in.nextInt();
                list.add(x, y);
            }
            else if(op.equals("Delete")){
                int x = in.nextInt();
                list.remove(x);
            }
        }
        for(int i=0; i<list.size(); i++){
            System.out.print(list.get(i) + " ");
        }
        in.close();
    }
}