class A{
    String name;
    int age;
    float marks;
     public A(String name, int age, float marks){
        this.name=name;
        this.age=age;
        this.marks=marks;
     }

     void set(String name,int age, float marks){
        this.name=name;
        this.age=age;
        this.marks=marks;

     }
     void get(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
     }
}

class Super{
    public static void main(String args[]){
        A a=new A("Sandy", 20, 85.5f);
        A b=new A("John", 20, 85.5f);
        // System.out.println("Name: " + a.name);
        a.name = "Doe"; 
        // System.out.println("Updated Name: " + a.name);
        // System.out.println("Age: " + a.age);
        // System.out.println("Marks: " + a.marks);
        // a.set("Alice", 22, 90.0f);
        a.get();
        b.get();
    }
}