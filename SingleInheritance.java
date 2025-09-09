class A{
    public void display() {
        System.out.println("Class A");
    }
}
class B extends A{
    public void display() {
        super.display();
        System.out.println("Class B");
    }
}
class C extends B{
    public void display() {
        super.display();
        System.out.println("Class C");
    }
}
class SingleInheritance {
    public static void main(String[] args) {
        C obj=new C();
        obj.display();
    }
}