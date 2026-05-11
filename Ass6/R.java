package Ass6;
// System.out.println("");
import java.util.*;
            
 class R {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of preocess: ");
        int n = sc.nextInt();

        int process[]= new int[n];
        boolean active[]= new boolean[n];
                System.out.println("Enter process id: ");

        for(int i=0;i<n;i++){
            process[i]=sc.nextInt();
            active[i]=true;
        }
        System.out.println("Enter process to down: ");
        int down = sc.nextInt();
        for(int i=0;i<n;i++){
            if(process[i]==down) active[i]=false;
        }
        System.out.println("Enter process to intitate the election: ");
        int start = sc.nextInt();
        int max=start;
        for(int i=0;i<n;i++){
            int idx = (start-1+i)%n;
            if(active[idx]){
                int curr = process[idx];
                System.out.print( " "+curr+"->");
                if(curr>max) max=curr;
            }

        }
            System.out.print( "new leader: "+max);

    }
}
