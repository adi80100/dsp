package Ass5;
import java.util.*;
 class TR {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of process:");
        int n = sc.nextInt();

        for(int i=0;i<n;i++){
            System.out.print(i+" ");
        }
            System.out.println("0");

            int choice=0;
            do{
                        System.out.println("Enter sender:");

                int sender=sc.nextInt();
                        System.out.println("Enter receiver:");

                int receiver = sc.nextInt();
                        System.out.println("Enter data:");

                int data = sc.nextInt();

                int token=0;
                for(int i=token;i<sender;i++){
                    System.out.print(" "+i+"->");
                }
                System.out.println(" "+sender);

                System.out.println("Data flows :");

                for(int i=sender;i!=receiver;i=(i+1)%n){
                    System.out.println("Data "+data+"flows from "+i);

                }
                    System.out.println("Receiver "+receiver+"receives data"+data);
                token = sender;
                    System.out.println("Enter 1 to continue 0 to exit:");
                choice = sc.nextInt();
                sc.close();
            }
            while(choice==1);

    }
}   
