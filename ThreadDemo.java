// class A extends Thread{
//     public void run(){
//         for(int i=0;i<100;i++){
//             System.out.println("Hii");
//             try{
//             Thread.sleep(100);
//             }catch(InterruptedException e){
//                 System.out.println("Thread interrupted: " + e.getMessage());
//             }
//         }
//     }
// }
// class B extends Thread{
//     public void run(){
//         for(int i=0;i<100;i++){
//             System.out.println("Hello");
//              try{
//             Thread.sleep(100);
//             }catch(InterruptedException e){
//                 System.out.println("Thread interrupted: " + e.getMessage());
//             }
//         }
//     }
// }

// class ThreadDemo {
//     public static void main(String args[]){
//         A obj=new A();
//         B obj2=new B();
//         System.out.println("Priority " + obj.getPriority());
//         obj2.setPriority(10); // Setting priority of thread obj2 to 10
//         obj.start();
//         obj2.start();
//     }
// }


// class A implements Runnable{
//     public void run() {
//         for (int i = 0; i < 10; i++) {
//             System.out.println("Hii");
//             try {
//                 Thread.sleep(100);
//             } catch (InterruptedException e) {
//                 System.out.println("Thread interrupted: " + e.getMessage());
//             }
//         }
//     }
// }

// class B implements Runnable{
//     public void run() {
//         for (int i = 0; i < 10; i++) {
//             System.out.println("Hello");
//             try {
//                 Thread.sleep(100);
//             } catch (InterruptedException e) {
//                 System.out.println("Thread interrupted: " + e.getMessage());
//             }
//         }
//     }
// }

class ThreadDemo {
    public static void main(String args[]) {
        // A obj = new A();
        // B obj2 = new B();

        // Thread thread1 = new Thread(obj);
        // Thread thread2 = new Thread(obj2);
        
        // Implementing Runnable directly using lambda expressions
        Runnable r1 =()->{
            for (int i = 0; i < 10; i++) {
                System.out.println("Hii");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    System.out.println("Thread interrupted: " + e.getMessage());
                }
            }
        };
        Runnable r2 = ()->{
            for (int i = 0; i < 10; i++) {
                System.out.println("Hello");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    System.out.println("Thread interrupted: " + e.getMessage());
                }
            }
        };

        Thread thread1 = new Thread(r1);
        Thread thread2 = new Thread(r2);
        
        thread1.start();
        thread2.start();
    }
}