class Human{
    private String name;
    private int age;
    
    void setData(String name, int age){
        this.name = name;
        this.age = age;
    }

    String getName(){
        return name;
    }

    int getAge(){
        return age;
    }
}

class Encapsulation{
    public static void main(String args[]){
        Human h=new Human();
        h.setData("Alice", 25);
        System.out.println("Name: " + h.getName() + ", Age: " + h.getAge());
    }
}