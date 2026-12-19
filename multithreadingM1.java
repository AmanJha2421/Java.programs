class MyThread extends Thread{
    public void run(){
        int i=0;
        while(i<200){
        System.out.println("hello : "+i);
        i++;
        }
    }
}
class MyThread2 extends Thread{
    public void run(){
        int i=0;
        while(i<200){
        System.out.println("Namaste : "+i);
        i++;
        }
    }
}
public class multithreadingM1 {
    public static void main(String[] args){
        // System.out.println("Hello");
        MyThread m1 = new MyThread();
        MyThread2 m2 = new MyThread2();
        m1.setPriority(Thread.MAX_PRIORITY);
        m2.setPriority(Thread.MIN_PRIORITY);
        m1.start();
        m2.start();
        // System.out.println(m1.activeCount());
    }
}
