/*
 Author: Aditya Kakde
 Description: Java program to print a mirrored number pyramid using nested loops.
*/
public class Pyramid {

    public static void main(String[] args) {
	
        int n = 5; //used n=5 because it was asked in the assignment to print the exact same pattern
        for (int i = 1; i <= n; i++) {

            for (int j = i; j < n; j++) {
                System.out.print("  ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }

            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j + " ");
            }

            System.out.println();
        }
    }
}
