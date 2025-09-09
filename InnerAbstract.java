abstract class A{
    abstract void show();
     void greet() {
        System.out.println("Hi from A");
    }
}

class B extends A{
    @Override
    void show(){
        System.out.println("Hello from B");
    }

    void info(){
        System.out.println("Info from B");
    }
    
}

class InnerAbstract {
    public static void main(String[] args) {
        B a = new B();
        a.show(); 
        a.greet();
        a.info();

        A a1=new B();
        a1.show();
        a1.greet();
        a1.info(); // This will cause a compile-time error because info() is not defined in A

    }
}