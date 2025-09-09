class A{
    A(){
        System.out.println("A's constructor");
    }
    A(int x){
        System.out.println("A's parameterized constructor with value: " + x);
    }
}

class B extends A{
    B(){
        super(20);
        System.out.println("B's constructor");
    }
    B(int x){
        this();
        System.out.println("B's parameterized constructor with value: " + x);
    }
}

class Super1 {
    public static void main(String args[]){
        B b=new B(10);
    }
}