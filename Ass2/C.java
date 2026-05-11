package Ass2;
import CalculatorApp.*;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import org.omg.CosNaming.*;

class C {
    public static void main(String args[]){
        ORB orb = orb.init(args,null);

        NamingContextExt nc = NamingContextExtHelper.narrow(orb.resolve_initial_references("NameService"));

        Calculator cal = CalculatorHelper.narrow(nc.resolve_str("Calculator"));

        float a=10,b=5;
        System.out.println("add: "+cal.add(a,b));

    }
}
