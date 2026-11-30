
import java.util.*;

public class starpatterns {
    public static void main(String[] args) {

//        int n = 5;
//        pattern1(n);
//        pattern2(6);
        //pattern4(4);
        //pattern5(4);
        //   pattern6(8);
        pattern7(4);
    }

    static void pattern1(int n) {

        for (int row = 1; row <= n; row++) {

            for (int col = n; col >= 1; col--) {
                System.out.print(" * ");
            }
            System.out.println(" ");

        }

    }

    static void pattern2(int n) {

        for (int row = 0; row <= n; row++) {

            for (int col = 1; col <= n - row; col++) {
                System.out.print(" * ");
            }
            System.out.println();

        }
    }

    static void pattern3(int n) {

        for (int row = 1; row <= n; row++) {

//            for(int i=1;i<=n-row;i++){
//                System.out.print(" ");
//            }

            for (int col = 1; col <= n - row + 1; col++) {
                System.out.print("*");
            }
            System.out.println();

        }
    }

    static void pattern4(int n) {

        for (int row = 1; row <= n; row++) {

//            for(int i=1;i<=n-row;i++){
//                System.out.print(" ");
//            }

            for (int col = 1; col <= n - row + 1; col++) {
                System.out.print(col + " ");
            }
            System.out.println();

        }
    }

    static void pattern5(int n) {

        for (int row = 1; row <= n * 2 - 1; row++) {

//            for(int i=1;i<=n-row;i++){
//                System.out.print(" ");
//            }

            int totalrow = row;
            if (row > n) {
                totalrow = 2 * n - row;
            }

            for (int col = 1; col <= totalrow; col++) {

                System.out.print("*");
            }
            System.out.println();

        }
    }

    static void pattern6(int n) {

        for (int row = 1; row <= n; row++) {

            //for sapce
            for (int s = 1; s <= row - 1; s++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= n - row + 1; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int row = 1; row <= n; row++) {

            //for space

            for (int s = 1; s <= n - row; s++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    //      *
//              * * *
//              * * * * *
//              * * * * * * *
//              * * * * *
//              * * *
//              *
    static void pattern7(int n) {

        // ================= 1. TOP HALF (1 se n) =================
        for (int row = 1; row <= n; row++) {

            // Spaces ghat rahe hain: 3, 2, 1, 0
            for (int s = 1; s <= n - row; s++) {
                System.out.print("  "); // 2 spaces
            }

            // Stars odd badh rahe hain: 1, 3, 5, 7
            for (int col = 1; col <= 2 * row - 1; col++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        // ================= 2. BOTTOM HALF (1 se n - 1) =================
        for (int row = 1; row <= n - 1; row++) {

            // Spaces badh rahe hain: 1, 2, 3
            for (int s = 1; s <= row; s++) {
                System.out.print("  "); // 2 spaces
            }

            // Stars odd ghat rahe hain: 5, 3, 1
            for (int col = 1; col <= 2 * (n - row) - 1; col++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}


