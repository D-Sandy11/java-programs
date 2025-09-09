enum Status{
    Running,Success,Failure,Pending;
}

class Enum{
    public static void main(String args[]){
        Status s = Status.Running;
        s.ordinal(); // Get the ordinal value of the enum constant
        System.out.println("Status: " + s);
    }
}