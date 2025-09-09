record Alien(int id, String name){}

class NewFeature{
    public static void main(String args[]){
        Alien a =new Alien(1,"Sandhya");
        Alien b =new Alien(2,"Vinaya");

        System.out.println(a.equals(b));
        System.out.println(a);
        System.out.println(b);
    }
}