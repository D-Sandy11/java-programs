// import java.util.*;

// class Student {
//     String name;
//     int age;

//     public Student(String name, int age) {
//         this.name = name;
//         this.age = age;
//     }

//     @Override
//     public String toString() {
//         return "Student{name='" + name + "', age=" + age + '}';
//     }
// }

// class ComparatorExample {
// public static void main(String[] args) {
//     Comparator<Student> c = new Comparator<Student>() {
//         public int compare(Student s1, Student s2) {
//             return s1.age - s2.age;
//         }
//     };

//     List<Student> students = new ArrayList<>();
//     students.add(new Student("Alice", 20));
//     students.add(new Student("Bob", 22));
//     students.add(new Student("Charlie", 19));
//     students.add(new Student("David", 21));

//     Collections.sort(students, c);

//     for(Student student : students) {
//         System.out.println(student);
//     }
// }
// }

// Difference between Comparator and Comparable:
// 1. Comparator is an interface that defines a method for comparing two objects, while Comparable is an interface that defines a method for comparing an object with another object of the same type.
// 2. Comparator can be used to define multiple sorting orders for a class, while Comparable defines a single natural order.
// 3. Comparator can be implemented in a separate class or as an anonymous class, while Comparable is implemented within the class itself.
// 4. Comparator can be used to sort objects of different classes, while Comparable is used to sort objects of the same class.
// 5. Comparator allows for more flexibility in sorting, as it can be used to sort by different attributes or in different orders, while Comparable is limited to the natural ordering defined by the class itself.
// 6. Comparator can be used with collections that do not implement Comparable, while Comparable requires the class to implement the compareTo method.
// 7. Comparator can be used to sort collections in a way that is not defined by the class itself, while Comparable defines the natural ordering of the class.

// Using Comparable
import java.util.*;

class Student implements Comparable<Student> {
    String name;
    int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + '}';
    }

    public int compareTo(Student other) {
        return this.age - other.age;
    }
}

class ComparatorExample {
public static void main(String[] args) {
    // Comparator<Student> c = new Comparator<Student>() {
    //     public int compare(Student s1, Student s2) {
    //         return s1.age - s2.age;
    //     }
    // };

    List<Student> students = new ArrayList<>();
    students.add(new Student("Alice", 20));
    students.add(new Student("Bob", 22));
    students.add(new Student("Charlie", 19));
    students.add(new Student("David", 21));

    Collections.sort(students);

    for(Student student : students) {
        System.out.println(student);
    }
}
}