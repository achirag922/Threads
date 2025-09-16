//Creating thread using implement
public class MyThread implements Runnable{
    @Override
    public void run() {

        //Task for thread
        for(int i=0;i<10;i++){
            System.out.println("i is " +i);
        }
    }
}
