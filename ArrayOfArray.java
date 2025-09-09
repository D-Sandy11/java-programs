import java.util.*;

class ArrayOfArray {
    public static void main(String[] args) {
        int[][] arr = new int[3][5]; // 3 rows, 5 columns
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter 15 integers (3 rows of 5 integers each):");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        
        System.out.println("You entered:");
        // for (int i = 0; i < arr.length; i++) {
        //     for (int j = 0; j < arr[i].length; j++) {
        //         System.out.print(arr[i][j] + " ");
        //     }
        //     System.out.println();
        // }
        
        // Another way to print the 2D array
        for(int num[]:arr){
            for(int n:num){
                System.out.print(n + " ");
            }
            System.out.println();
        }
    }
}