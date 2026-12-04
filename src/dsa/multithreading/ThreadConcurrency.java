package dsa.multithreading;

public class ThreadConcurrency extends Thread {

    public void run(){
        for(int i=1;i<=10;i++){
            System.out.println(i);
        }
        for(int j=65;j<91;j++){
            System.out.println((char)j+":"+j);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ThreadConcurrency tc=new ThreadConcurrency();
        ThreadConcurrency tc1=new ThreadConcurrency();

        try{
            tc.start();
            tc.join();
            tc1.start();
            tc1.join();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
