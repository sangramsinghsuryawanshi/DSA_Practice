package dsa.multithreading;

public class SleepAndJoin implements Runnable{
    static int count=1;
    public void run(){
        if(count<=5){
            for(int i=1;i<=5;i++){
                System.out.println(i);
                count++;
            }
        }else{
            for(int i=6;i<=10;i++){
                System.out.println(i);
            }
        }
    }
    public static void main(String[] args) throws InterruptedException {
        SleepAndJoin s = new SleepAndJoin();
        Thread t = new Thread(s);
        t.start();

        SleepAndJoin s1 = new SleepAndJoin();
        Thread t1 = new Thread(s1);
        Thread.sleep(3000);
        t1.start();
    }
}
