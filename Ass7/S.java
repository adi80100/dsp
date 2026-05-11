package Ass7;
import java.util.*;
import java.net.*;
import java.io.*;

 class S {
    
    public static void main(String args[])throws Exception{
        ServerSocket server = new ServerSocket(9090);
        System.out.println("Servre is running at: 9090");

        while(true){
            Socket s = server.accept();

            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            OutputStream out = s.getOutputStream();
            
            String request = in.readLine();
            String path = request.split(" ")[1];

            String op = path.split("\\?")[0].substring(1);
            String params[] = path.split("\\?")[1].split("&");

            int a = Integer.parseInt(params[0].split("=")[1]);
            int b = Integer.parseInt(params[1].split("=")[1]);

            int res=0;
            if(op.equals("add")) res=a+b;
            else if(op.equals("add")) res=a-b;

            String response="res : "+res;

            String http= "HTTP/1.1 200 OK \r\n"
                        +"Content-type plain/text\r\n\r\n"
                        +response;
            out.write(http.getBytes());
            s.close();
        }
    }
}
