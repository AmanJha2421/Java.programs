class thr extends Thread{
    public thr(String name){
        super(name);
    }
    public void run(){
        System.out.println("Hehehhee");
    }
}
class thr2 implements Runnable{
    public void run(){
        System.out.println("Hohohohoo");
    }
}
class thr3 extends Thread{
    public thr3(ThreadGroup tg,String name){
        super(tg,name);
    }
    public void run(){
        System.out.println("Hehehhee");
    }
}
public class multithreadingM3 {
    public static void main(String[] args){
        thr t1 = new thr("Aman");
        t1.start();
        System.out.println("ID : "+t1.getId());
        System.out.println("Name : "+t1.getName());
        thr2 t2 = new thr2();
        Thread tt2 = new Thread(t2,"Ashu");
        tt2.start();
        System.out.println("ID : "+tt2.getId());
        System.out.println("Name : "+tt2.getName());
        ThreadGroup tg1 = new ThreadGroup("Thread group 1");
        thr3 t31 = new thr3(tg1, "Thread 1");
        thr3 t32 = new thr3(tg1,"Thread 2");
        thr3 t33 = new thr3(tg1,"Thread 3");
        System.out.println("Thread group name : "+tg1.getName());
        System.out.println("Thread name : "+t31.getName());
        System.out.println("Thread name : "+t32.getName());
        System.out.println("Thread name : "+t33.getName());
        t31.start();
        t32.start();
        t33.start();
        System.out.println(tg1.activeCount());
        System.out.println(tg1.activeGroupCount());
        tg1.list();
        System.out.println(tg1.getMaxPriority());
        tg1.setMaxPriority(5);
        System.out.println(tg1.getMaxPriority());




    }
}
