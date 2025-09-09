// interface A{
//     void show();
// }

// interface B extends A {
//     void greet();
// }

// class C implements B {
//     @Override
//     public void show() {
//         System.out.println("Show method from C");
//     }

//     @Override
//     public void greet() {
//         System.out.println("Greet method from C");
//     }

//     public void info(){
//         System.out.println("In Info");
//     }
// }

// class Interface {
//     public static void main(String[] args) {
//         C c = new C();
//         c.show();
//         c.greet();
//         c.info();

//         A a = new C();
//         a.show();
//         // a.greet(); // This will cause a compile-time error because greet() is not defined in A

//         B b=new C();
//         b.show();
//         b.greet();
//     }
// }



// Another example of interface


interface  A{
    default void show(){
        System.out.println("Show method from A");
    }
    
}

interface B{
    default void show(){
        System.out.println("Show method from B");
    }
}

class C implements A, B {

    // public void show(){
    //     System.out.println("Show method from C");
    // }
}

class Interface{
    public static void main(String args[]){
        C c =new C();
        c.show(); // This will cause a compile-time error because show() is ambiguous between A and B
    }
}