package dsa.multithreading;

public class MyRunnable implements Runnable {
    public static void main(String[] args) {
        MyRunnable mt=new MyRunnable();
        Thread t = new Thread(mt);
        t.start();
    }
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("Hello World");
        }
    }
}
