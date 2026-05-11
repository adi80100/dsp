package Ass2;
import CalculatorApp.*;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import org.omg.CosNaming.*;

class CalcImpl extends CalculatorPOA{
    public float add(float a,float b){return a+b;}
    public float sub(float a,float b){return a-b;}
    public float mul(float a,float b){return a*b;}
    public float div(float a,float b){return a/b;}


}

class S {
    public static void main(String args[]){
        ORB orb = orb.init(args,null);
        POA poa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
        poa.the_POAManager().activate();
        
        CalcImpl obj = new CalcImpl();
        Calculator ref = CalculatorHelper.narrow(poa.servant_to_reference(obj));

        NamingContextExt nc = NamingContextExtHelper.narrow(orb.resolve_initial_references("NameService"));
        nc.rebind(nc.to_name("Calculator"),ref);
        System.out.println("server running");
        orb.run();



    }
}