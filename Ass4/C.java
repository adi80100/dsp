package Ass4;

import java.net.*;
import java.io.*;
import java.util.*;


class C {
    
    public static void main(String args[]) throws Exception{
        Socket s = new Socket("localhost",8989);
            ObjectOutputStream out = new ObjectOutputStream(s.getOutputStream());

            ObjectInputStream in = new ObjectInputStream(s.getInputStream());

            Date clientTime = new Date() ; 
            out.writeObject(clientTime);

            Date serverTime = (Date) in.readObject()  ;

            long diff = serverTime.getTime() - clientTime.getTime();
            System.out.println("diffs is: "+diff);
            s.close();
            in.close();
    }
}
