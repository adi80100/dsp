package Ass1;
import java.util.*;
import java.rmi.*;
import java.rmi.server.*;
class AddClient {
    
    public static void main(String args[])throws Exception{
        Scanner sc = new Scanner(System.in);

        System.out.println("enter no a:");
        int a = sc.nextInt();
        System.out.println("Enter no b: ");
        int b = sc.nextInt();

        AddServerIntf addServerIntf = (AddServerIntf) Naming.lookup("AddServer");

        System.out.println("add: "+addServerIntf.add(a,b));

    }
}
