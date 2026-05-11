package Ass6;

import java.util.*;

public class B {
    static int n;
    static int coordinator;
    static boolean active[];

    public static void election(int init){
        System.out.println( " inittaor"+init+"itnitaes the elceiton");
        boolean higherAlive=false;
        for(int i=init+1;i<=n;i++){
            if(active[i]){
                System.out.println( " intitator"+init+"sends msg to "+i);
                
                higherAlive=true;

             }

        }
        if(!higherAlive){
            coordinator=init;
            System.out.println("coordinator will be"+init);
        }
        else{
            for(int i=init+1;i<=n;i++){
            if(active[i]){
                System.out.println( i+"sends ok msg to "+init);
                election(i);
                return;
            }

        }
        }
                    
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter no of process:");
        n = sc.nextInt();

        int process[]=new int[n+1];
        active = new boolean[n+1];
        for(int i=1;i<=n;i++){
            process[i]=sc.nextInt();
            active[i]=true;
        }

        coordinator=n;

        while(true){
            System.out.println( "\n1.Enter the process to down \n2.Enter intiatior \n3.Exit");
            int choice = sc.nextInt();

            switch(choice){
                case 1:
                    System.out.println( " Enter the process to down: ");
                    int down = sc.nextInt();
                    active[down]=false;
                    if(down == coordinator) System.out.println( " connection failed");
                    break;
                case 2:
                    System.out.println( " Enter the process to initiate the elceiton: ");
                    int init = sc.nextInt();
                    election(init);
                    System.out.println( " new Coordinator "+coordinator);
                    break;
                case 3:
                    return;

            }

        }
    }
}
