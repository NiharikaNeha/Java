// import java.util.Scanner;

public class cgu {
    public static void main(String[] args) {
/* Write a program to initialize single array and print each elements of the array. */
        // int[] arr = {10, 20, 30, 40, 50};

        // System.out.println("Elements of the array:");
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.println(arr[i]);
        // }

/* Write a program to initialize two 2-D array and find out the sum of the array. */
        // Creating Of Array
        // int[][] arr1 = {
        //     {1, 2},
        //     {4, 5}
        // };
        // int[][] arr2 = {
        //     {7, 8},
        //     {10, 11}
        // };

        // int rows = arr1.length;
        // int cols = arr1[0].length;
        // int[][] sum = new int[rows][cols];

        // for (int i = 0; i < rows; i++) {
        //     for (int j = 0; j < cols; j++) {
        //         sum[i][j] = arr1[i][j] + arr2[i][j];
        //     }
        // }

        // System.out.println("Sum of the two 2-D arrays:");
        // for (int i = 0; i < rows; i++) {
        //     for (int j = 0; j < cols; j++) {
        //         System.out.print(sum[i][j] + " ");
        //     }
        //     System.out.println();
        // }

/* Write a program to initialize two 2-D array and find out the multipliction of the array. */
        // Creating Of Array
        // int[][] arr3 = {
        //     {1, 2},
        //     {4, 5}
        // };
        // int[][] arr4 = {
        //     {7, 8},
        //     {10, 11}
        // };

        // int rows = arr3.length;
        // int cols = arr4[0].length;
        // int common = arr3[0].length;
        // int[][] product = new int[rows][cols];

        // for (int i = 0; i < rows; i++) {
        //     for (int j = 0; j < cols; j++) {
        //         for (int k = 0; k < common; k++) {
        //             product[i][j] += arr3[i][k] * arr4[k][j];
        //         }
        //     }
        // }

        // System.out.println("Multiplication of the two 2-D arrays:");
        // for (int i = 0; i < rows; i++) {
        //     for (int j = 0; j < cols; j++) {
        //         System.out.print(product[i][j] + " ");
        //     }
        //     System.out.println();
        // }

/*Write a program to initialize a single 2-D array and find out the Transpose of the array.*/
        // Creating Of an array
        // int[][] arr5 = {
        //     {1, 2, 3},
        //     {4, 5, 6}
        // };

        // int rows = arr5.length;
        // int cols = arr5[0].length;
        // int[][] transpose = new int[cols][rows];

        // for (int i = 0; i < rows; i++) {
        //     for (int j = 0; j < cols; j++) {
        //         transpose[j][i] = arr5[i][j];
        //     }
        // }

        // // Orginal Array
        // System.out.println("Original array:");
        // for (int i = 0; i < rows; i++) {
        //     for (int j = 0; j < cols; j++) {
        //         System.out.print(arr5[i][j] + " ");
        //     }
        //     System.out.println();
        // }

        // // Transpose Of An Array
        // System.out.println("Transpose of the array:");
        // for (int i = 0; i < cols; i++) {
        //     for (int j = 0; j < rows; j++) {
        //         System.out.print(transpose[i][j] + " ");
        //     }
        //     System.out.println();
        // }

/* Create an 2-D array to store the time and value of different stocks with their respective time.
 Print the values at the respective timed interval. */
        // Scanner sc = new Scanner(System.in);

        // // Input For Time
        // System.out.print("Enter number of time intervals: ");
        // int rows = sc.nextInt();

        // // Input For Stocks
        // System.out.print("Enter number of stocks: ");
        // int numStocks = sc.nextInt();

        // // Storing The Stock Values 
        // String[][] stocks = new String[rows][numStocks + 1];

        // // Entering The No.of Time Intervals
        // for (int i = 0; i < rows; i++) {
        //     System.out.print("Enter time for interval " + (i + 1) + ": ");
        //     stocks[i][0] = sc.next();

        // // Entering The Value Of Stocks
        //     for (int j = 1; j <= numStocks; j++) {
        //         System.out.print("Enter value for Stock-" + j + " at " + stocks[i][0] + ": ");
        //         stocks[i][j] = sc.next();
        //     }
        // }

        // // Final Output
        // System.out.println("\nStock values at respective time intervals:");
        // System.out.print("Time\t");
        // for (int j = 1; j <= numStocks; j++) {
        //     System.out.print("Stock-" + j + "\t");
        // }
        // System.out.println();

        // // Showing The Stock Values
        // for (int i = 0; i < rows; i++) {
        //     for (int j = 0; j <= numStocks; j++) {
        //         System.out.print(stocks[i][j] + "\t");
        //     }
        //     System.out.println();
        // }

        // sc.close();

/*  Count The Frequency Of Each Element In An Array And Print The Count. */
        // int[] arr6 = {10, 20, 30, 50, 30, 20, 20, 50};
        // int[] newArr = new int[arr6.length];

        // for (int i = 0; i < arr6.length; i++) {
        //     if (newArr[i] == 1) {
        //         continue;
        //     }

        //     int count = 1;
        //     for (int j = i + 1; j < arr6.length; j++) {
        //         if (arr6[i] == arr6[j]) {
        //             count++;
        //         }
        //     }

        //     System.out.println(arr6[i] + " => " + count);
        // }    

/* Create an array to manage booking of conference room. To book the conference room provide details
        like -  date, start time, end time, and your name. To check for the availability of same room , provide 
        the same details, check and provide the appropriate message. */ 
    }
}
