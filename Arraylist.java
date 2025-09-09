import java.util.*;

class Arraylist{
    public static void main(String args[]){
        ArrayList<Integer> a =new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(10);
        // a.add("hello");

        // Scanner sc=new Scanner(System.in);
        // for(int i=0;i<5;i++){
        //     System.out.print("Enter an element to add to the ArrayList: ");
        //     String input = sc.nextLine();
        //     try {
        //         int num = Integer.parseInt(input);
        //         a.add(num);
        //     } catch (NumberFormatException e) {
        //         a.add(input); // If input is not an integer, add it as a string
        //     }
        // }
        System.out.println("Size of ArrayList: " + a.size()+"\nGet element at index 2: " + a.get(2));

        System.out.println("ArrayList: " + a);

        Set<Integer> set = new HashSet<>(a);
        System.out.println("Set created from ArrayList: " + set);

        Set<Integer> set2 = new LinkedHashSet<>(a);
        System.out.println("LinkedHashSet created from ArrayList: " + set2);

        Iterator<Integer> i = set2.iterator();
        while(i.hasNext()){
            System.out.println(i.next());
        }

        Set<Integer> set3 = new TreeSet<>(a);
        System.out.println("TreeSet created from ArrayList: " + set3);
    }
}