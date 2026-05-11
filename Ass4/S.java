package Ass4;
import java.net.*;
import java.io.*;
import java.util.*;

class S {
    public static void main(String args[])throws Exception{

        ServerSocket server = new ServerSocket(8989);
        System.out.println("server is runing 8989");

        List<Long> diffs = new ArrayList<>();
        for(int i=0;i<3;i++){
            Socket s = server.accept();

            ObjectInputStream in = new ObjectInputStream(s.getInputStream());
            ObjectOutputStream out = new ObjectOutputStream(s.getOutputStream());

            Date clientTime = (Date) in.readObject() ;
            Date serverTime = new Date();
            out.writeObject(serverTime);

            long diff = serverTime.getTime() - clientTime.getTime();
            diffs.add(diff);
            s.close();

        }

        // sum
        long sum=0;
        for(long d:diffs) sum+=d;

        // avg
        long avg = sum/diffs.size();
        System.out.println("Average is: "+avg);
        

        // /time adjust
        Calendar cal =  Calendar.getInstance();
        cal.add(Calendar.MILLISECOND,(int)avg);

        System.out.println("Adjusted time :"+cal.getTime());
        System.out.printf("Adjusted time: %tT.%tL\n",cal,cal);

    }
}
