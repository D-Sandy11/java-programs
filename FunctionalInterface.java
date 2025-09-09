import java.lang.reflect.Field;

interface  A{
    int add(int i,int j);
    default void show(){
        System.out.println("Show method from A");
    }

    String toString();
} 

class B{
    private int i=1;
    private String s="Sandhya";
}

class FunctionalInterface{
    public static void main(String[] args) throws Exception{
        // Two ways to implement a functional interface
        // A a = ( i ,j) -> (i+j);
        // int res=a.add(10,2);
        // System.out.println("Result: " + res);
        // a.show();

            // A a1 =new A(){
            //     @Override
            //     public void show() {
            //         System.out.println("Show method from A");
            //     }
            // };
            // a1.show();
        Class binfo = B.class;
        B obj = new B();
        Field[] field = binfo.getDeclaredFields(); // varibles 
        field[0].setAccessible(true); // make private field accessible
        field[0].set(obj, 10);
        field[1].setAccessible(true);
        field[1].set(obj, "Abc");
        System.out.println("Value of i: " + field[0].get(obj)); // Correctly retrieve the value of i
        System.out.println("Value of i: " + field[1].get(obj));


        for(Field f:field){
            f.setAccessible(true);
            System.out.println("Field Name: " + f.getName() + ", Value: " + f.get(obj));
        }
    
    }
}