package com.eazybtes;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create array for char & movie names
        char[][] seats = new char[5][6];
        String[] movieNames = {
                "The Great Wall",
                "Avatar",
                "Apex",
                "War Machine",
                "Crime 101"
        };


        // initializeSeats;
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = 'O';
            }
        }

        int choice;
        do {
            System.out.println("\n===== Cinema Booking System =====");
            System.out.println("1. Display Seats");
            System.out.println("2. Book Seat");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Show Movies");
            System.out.println("5. Show Available & Booked Seats");
            System.out.println("0. Exit");

            System.out.print("Enter Chosen Number: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                   //displaySeats();
                    System.out.println("\nSeat Layout");
                    for (int i = 0; i < seats.length; i++) {
                        System.out.print("Row " + (i + 1) + ": ");
                        for (int j = 0; j < seats[i].length; j++) {
                            System.out.print(seats[i][j] + " ");
                        }
                        System.out.println();
                    }
                    break;

                case 2:
                    // bookSeat
                    System.out.print("Enter Seat Number (Example 12): ");
                    int seatNumber = sc.nextInt();
                    int row = seatNumber/10;
                    int col = seatNumber%10;

                    if (row < 1 || row > 5 || col < 1 || col > 6) {
                        System.out.println("Invalid Seat.");
                        return;
                    }
                    if (seats[row - 1][col - 1] == 'X') {
                        System.out.println("Seat Already Booked.");
                    } else {
                        seats[row - 1][col - 1] = 'X';
                        System.out.println("Booking Successful.");
                    }
                    break;

                case 3:
                    //cancelBooking
                    System.out.print("Enter Seat Number: ");
                    int seatNumberToCancel = sc.nextInt();
                    int rowCancel = seatNumberToCancel/10;
                    int colCancel = seatNumberToCancel%10;


                    if (rowCancel < 1 || rowCancel > 5 || colCancel < 1 || colCancel > 6) {
                        System.out.println("Invalid Seat.");
                        return;
                    }
                    if (seats[rowCancel - 1][colCancel - 1] == 'O') {
                        System.out.println("Seat is already available.");
                    } else {
                        seats[rowCancel - 1][colCancel - 1] = 'O';
                        System.out.println("Booking Cancelled.");
                    }
                    break;

                case 4:
                    //showMovies
                    System.out.println("\nMovies");
                    for (int i = 0; i < movieNames.length; i++) {
                        System.out.println((i + 1) + ". " + movieNames[i]);
                    }
                    break;

                case 5:
                    // showStatistics
                    int booked = 0;
                    int available = 0;
                    for (int i = 0; i < seats.length; i++) {
                        for (int j = 0; j < seats[i].length; j++) {
                            if (seats[i][j] == 'X')
                                booked++;
                            else
                                available++;
                        }
                    }
                    System.out.println("Booked Seats = " + booked);
                    System.out.println("Available Seats = " + available);
                    int total = booked + available;
                    if ((booked * 100) / total > 80) {
                        System.out.println("Almost Full");
                    }
                    break;

                case 0:
                    System.out.println("Thank you for using the Cinema Booking System.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }
        } while (choice != 0);
    }
}
