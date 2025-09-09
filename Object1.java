public class Object1{
    String name;
    Object1(String name) {
        this.name = name;
    }
}

class Main{
    public static void main(String args[]){
        Object1 obj=new Object1("MyObject");
        System.out.println("Object created with name: " + obj.name);
    }
}