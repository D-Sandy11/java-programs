class Counter{
    int count=0;
    public synchronized void increment(){
        count++;
    }
}

class A extends Thread{
    public void run(){
        Counter counter = new Counter();
        for(int i=0;i<1000;i++){
            counter.increment();
        }
        System.out.println("Final count: " + counter.count);
    }
}

class B extends Thread{
    public  void run(){
        Counter counter = new Counter();
        for(int i=0;i<1000;i++){
            counter.increment();
        }
    }
}

class Race{
    public static void main(String args[]) throws InterruptedException {

        Counter c= new Counter();
        
        // A obj1=new A();
        // B onj2=new B();
        Runnable r1=()->{
            for(int i=0;i<1000;i++){
                c.increment();
            }
        };
        Runnable r2=()->{
            for(int i=0;i<1000;i++){
                c.increment();
            }
        };
       

        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();
     
        System.out.println("Final count: " + c.count);


    }
}