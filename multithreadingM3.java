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

    }
}
