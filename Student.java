class Student{
    String name;
    int roll_no;
    float marks;
}

class Demo {
    public static void main(String args[]){
        
        Student s1= new Student();
        s1.name="Sandhya";
        s1.roll_no=1;
        s1.marks=10;

        Student s2= new Student();
        s2.name="Vinaya";
        s2.roll_no=5;
        s2.marks=100;


        Student students[]=new Student[2];
        students[0] = s1; 
        students[1] = s2; 
        
        // for(int i=0;i<students.length;i++)
        // {
        //     System.out.println(students[i].name + " : "+ students[i].marks);
        // }

        for (Student s: students) {
            System.out.println(s.name + " : " + s.marks);
        }

    }
}