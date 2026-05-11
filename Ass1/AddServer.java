package Ass1;
import java.util.*;
import java.rmi.*;
import java.rmi.server.*;

class AddServer {
    
    public static void main(String args[]) throws Exception{
        AddServerImpl addServerImpl = new AddServerImpl();
        Naming.rebind("AddServer",addServerImpl);
        System.out.println("Server is running");

    }
}
