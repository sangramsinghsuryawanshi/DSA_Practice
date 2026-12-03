package dsa.multithreading;

public class ThreadClass extends Thread{
    public static void main(String[] args) {
        ThreadClass tc = new ThreadClass();
        System.out.println("start");
        tc.start();
        System.out.println("end");
    }
    public void run(){
        for(int i=0;i<=100;i++){
            System.out.println(i+" "+Thread.currentThread().getName());
        }
    }
}
