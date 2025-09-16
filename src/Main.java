//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Create Object for MyThread

//        MyThread t1 =  new MyThread();
//        Thread thread  = new Thread(t1);
//        thread.start();

//        ThreadOperations t=new ThreadOperations();
//        t.ThreadOp();
//        //Get the current thread name
//        Thread thread=Thread.currentThread();
//        String name = thread.getName();
//        System.out.println(name);
//
//        //Set the thread name
//        thread.setName("HelloThread");
//        System.out.println(thread.getName());

        Company comp = new Company();
        Producer p = new Producer(comp);
        Consumer c = new Consumer(comp);

        p.start();
        c.start();

    }
}