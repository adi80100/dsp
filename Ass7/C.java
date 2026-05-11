package Ass7;
import java.util.*;
import java.net.*;
import java.io.*;
public class C {
    
        public static void main(String args[])throws Exception{
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter no a: ");
            int a=sc.nextInt();

            System.out.println("Enter no b: ");
            int b = sc.nextInt();

            System.out.println("Enter opp: ");
            String opp = sc.next();

            URL url = new URL("http://localhost:9090/"+opp+"?a="+a+"&b="+b);

            BufferedReader in = new BufferedReader(new InputStreamReader(url.openStream()));

            System.out.println("response : "+in.readLine());

            sc.close();
            in.close();


        }
}
