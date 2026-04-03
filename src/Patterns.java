import java.util.*;
import java.math.*;

public class Patterns{
    public static void main(String[] args) {

        // TODO Q1 Rectangle

//        int n = 4;
//        int m = 5;
//
//        // here we will use print instead of println so that * should be printed in same line
//        for(int i = 1; i <= n; i ++){
//            for (int j = 1; j<= m;j++){
//                System.out.print("*");
//            }
//            // this empty println() means we are skipping a how line
//            System.out.println();
//        }
//    }

        // TODO Q2 Hollow Rectangle

//    int n = 4;
//    int m = 5;
//        for (int i = 1; i <= n ; i++) {
//            for (int j = 1; j <= m ; j++) {
//                // here we imagine the pattern as matrix, so it was looking like
//                // it is in outer layer only, means by using concept of n x m
//                if (  i == 1 || j == 1 || i == n || j== m ) {
//                    System.out.print("*");
//                }else System.out.print(" ");
//            }
//            System.out.println();
//          }

        // Todo Q3 Half Pyramid

//        int n = 4;
//        for (int i = 1; i <= n ; i++) {
//            for (int j = 1; j <= i; j++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }

        // TODO Q4 Inverted Half Pyramid
        // Here to get this pattern we inverted the outer loop condition
//        int n = 6;
//        for (int i = n; i >= 1 ; i--) {
//            for (int j = 1; j <= i; j++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }

        // TODO Q5 Inverted Half Pyramid        *
        //                                    * *
        //                                  * * *
        //                                * * * *

//        int n = 4;
//        for (int i = 1; i <= n ; i++) {
//            for (int j = 1; j <= n-i; j++) {
//                System.out.print("  ");
//            }
//            for (int j = 1; j <=i; j++) {
//                System.out.print(" *");
//            }
//            System.out.println();
//        }


        // TODO Q6 number half pyramid

//        int n = 4;
//        for (int i = 1; i <= n ; i++) {
//            for (int j = 1; j <= i; j++) {
//                System.out.print(j+ " ");
//            }
//            System.out.println();
//        }

        // TODO Q7 Number Inverted Half pyramid
//        int n = 5;
//        int s =1;
//        for (int i = 1; i <= n ; i++) {
//            for (int j = 1; j <= i; j++) {
//                System.out.print(s+" ");
//                s++;
//            }
//            System.out.println();
//        }

        //ToDo Q9 half triangle which contains 0's and 1's

//        int n = 5;
//
//        for (int i = 1; i <= n ; i++) {
//            for (int j = 1; j <= i; j++) {
//                int s = i+j;
//                if (s%2 == 0){
//                    System.out.print("1 ");
//                }else System.out.print("0 ");
//            }
//            System.out.println();
//        }

        //Advance Pattern Questions

        // Q1 Butterfly pattern

//        int n = 4;
//        // Upper half
//        for (int i = 1; i <=n ; i++) {
//            for (int j = 1; j <= i ; j++) {
//                System.out.print("*");
//            }
//            int spaces = 2*(n-i);
//            for (int j = 1; j <=spaces ; j++) {
//                System.out.print(" ");
//            }
//            for (int j = 1; j <= i ; j++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//        // Lower half
//        for (int i = n; i >=1 ; i--) {
//            for (int j = 1; j <= i ; j++) {
//                System.out.print("*");
//            }
//            int spaces = 2*(n-i);
//            for (int j = 1; j <=spaces ; j++) {
//                System.out.print(" ");
//            }
//            for (int j = 1; j <= i ; j++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }


        // Q2
//        int n= 4;
//        int m =5;
//        for (int i = 1; i <=n ; i++) {
//            for (int j = 1; j <=m ; j++) {
//                if ((i==1 || i==n || j==m || j==1 )) {
//                    System.out.print("* ");
//                }else System.out.print("  ");
//            }
//            System.out.println();


//        int n =4;
//        for (int i = 0; i < n+1 ; i++) {
//            for (int j = 0; j < n+1; j++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }

//        int n =4;
//        for (int i = 0; i < n+1 ; i++) {
//            for (int j = 0; j < i; j++) {
//                System.out.print(j);
//            }
//            System.out.println();
//        }
//        int n =4;
//        for (int i = 0; i < n+1 ; i++) {
//            for (int j = 0; j < i; j++) {
//                System.out.print(i);
//            }
//            System.out.println();
//        }

//        int n =4;
//        for (int i = n; i >0 ; i--) {
//            for (int j = 0; j < i; j++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }

//        int n =4;
//        for (int i = n; i >0 ; i--) {
//            for (int j = 0; j < i; j++) {
//                System.out.print(j);
//            }
//            System.out.println();
//        }

        //TODO Pyramid
//        int n = 4;
//        for (int i = 0; i < n ; i++) {
//            //Space
//            for (int j = 0; j < n-i-1 ; j++) {
//                System.out.print(" ");
//            }
//            //Star
//            for (int j = 0; j < 2*i +1 ; j++) {
//                System.out.print("*");
//            }
//            //Space
//            for (int j = 0; j < n-i-1 ; j++) {
//                System.out.print(" ");
//            }
//            System.out.println();
//        }

        //TODO Inverted Pyramid
        int n = 5;
        for (int i = 0; i < n ; i++) {
            //Space
            for (int j = 0; j < i ; j++) {
                System.out.print(" ");
            }
            //Star
            for (int j = 0; j < 2*n - (2*i - 1) ; j++) {
                System.out.print("*");
            }
            //Space
            for (int j = 0; j < i ; j++) {
                System.out.print(" ");
            }
            System.out.println();u
        }
        }
    }
