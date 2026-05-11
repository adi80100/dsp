package Ass3;

class AddThread extends Thread{

    int arr[],s,e;
    int sum=0;

    AddThread(int arr[],int s, int e){
        this.arr=arr;
        this.s = s;
        this.e=e;
    }

    public void run(){
        for(int i=s;i<e;i++){
            sum = sum+arr[i];
        }
        System.out.println("Thread: " +Thread.currentThread().getId()+"partial sum "+sum);
    }
}

public class AddThreads {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9,10};
        int n=arr.length;
        int numThread = 4;

        AddThread threads[] = new AddThread[numThread];
        int chunk = n/numThread;

        for(int i=0;i<numThread;i++){
            int s = i*chunk;
            int e = (i==numThread-1)?n:s+chunk;
            threads[i] = new AddThread(arr, s, e);
            threads[i].start();

        }

        int total=0;
        for(int i=0;i<numThread;i++){
            try {
                threads[i].join();
                total =total+threads[i].sum;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
System.out.println("final sum "+total);

    }
}
