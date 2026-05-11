package Ass1;
import java.util.*;
import java.rmi.*;
import java.rmi.server.*;

// mark it as remote interface
interface AddServerIntf extends Remote {
    double add(double d1,double d2) throws RemoteException;
}
