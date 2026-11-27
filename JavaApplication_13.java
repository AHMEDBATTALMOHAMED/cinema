/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication_13;

/**
 *
 * @author Ms
 */
import java.util.Scanner;
public class JavaApplication_13 {

   static char[][] arr= new char[5][6];
      static String[] movies = {
    "Superman",
    "Avatar",
    "Minecraft",
    "Inside Out",
    "F1"
       };
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
       // int row = in.nextInt();
       //  int col = in.nextInt();
              for(int i=0;i<arr.length;i++){
         for(int j=0;j<arr[i].length;j++){
         arr[i][j]='O';
         }
       }
       int choice; 
       do{
         System.out.println("1. DISPLAY_SEATS");
         System.out.println("2. BOOK_SEAT");
         System.out.println("3. CANCEL_BOOKING");
         System.out.println("4. DISPLAY_MOVIES");
         System.out.println("5. SEAT_STATISTICS");
         System.out.println("0. EXIT");
           choice = in.nextInt();
        
         switch (choice) {
             case 1 -> {
             for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
            System.out.print(arr[i][j] + " ");
                  }
              System.out.println();
               }
               }
           //case 1 -> System.out.println("Display Seats");
            case 2 -> { System.out.println("Enter Seat Number:");
             int seat = in.nextInt();

             int row = seat / 10;
             int col = seat % 10;

             row--;
             col--;

            
            if (row >= 0 && row < arr.length &&
             col >= 0 && col < arr[row].length) {

             if (arr[row][col] == 'O') {
              arr[row][col] = 'X';
               System.out.println("Booking Successful");
            } else {
            System.out.println("Seat already booked");
            }

              } else {
             System.out.println("Invalid Seat");
                   }}
           //case 2 -> System.out.println("Book Seat");
            case 3 -> {
            System.out.println("Enter Seat Number:");
              int seat = in.nextInt();

                 int row = seat / 10;
                int col = seat % 10;

                    row--;
                    col--;

            if (row >= 0 && row < arr.length &&
              col >= 0 && col < arr[row].length) {

            if (arr[row][col] == 'X') {
            arr[row][col] = 'O';
            System.out.println("Booking Cancelled");
            } else {
            System.out.println("Seat is not booked");
            }

            } else {
            System.out.println("Invalid Seat");
             }
             }
          // case 3 -> System.out.println("Cancel Booking");
           case 4 ->{
               for( int x=0 ; x < movies.length;x++){
               System.out.println((x + 1) + ". " +movies[x]);
               }}
           //case 4 -> System.out.println("Display Movies");
           case 5 -> {
    int available = 0;
    int booked = 0;

    for (int i = 0; i < arr.length; i++) {
        for (int j = 0; j < arr[i].length; j++) {

            if (arr[i][j] == 'O') {
                available++;
            } else if (arr[i][j] == 'X') {
                booked++;
            }

        }
    }

    System.out.println("Available Seats: " + available);
    System.out.println("Booked Seats: " + booked);
}
           //case 5 -> System.out.println("Seat Statistics");
           case 0 -> System.out.println("Goodbye!");
           default -> System.out.println("Invalid Choice");
           }
         
       }while ( choice != 0);

    }
    
}
