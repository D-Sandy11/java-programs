class Static{
    static int a = 10;
    String name;
    int roll_no;
    static{
        System.out.println("Static block executed");
        a = 20;
    }
    void show(){
        System.out.println("Name: " + name + ", Roll No: " + roll_no+", a : " + a);
    }
    public static void main(String args[]){

        System.out.println("Main method executed");
        System.out.println("Value of a: " + a);

        Static s1 = new Static();
        s1.name = "John";
        s1.roll_no = 1;
        s1.a=25;
        s1.show();

         Static s2 = new Static();
        s2.name = "Sandy";
        s2.roll_no = 2;
        s1.a=30;
        s2.show();
        s1.show();

        System.out.println("Value of a after s1: " + Static.a);
    }
}