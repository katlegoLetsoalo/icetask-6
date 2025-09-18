/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package icestask6;
import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
public class Icestask6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scanner = new Scanner(System.in);
        int numberToGuess = 7; // Fixed number between 1 and 10
        int userGuess = 0; // Initialize with a value that can't be correct initially

        System.out.println("Guess the number between 1 and 10:");

        while (userGuess != numberToGuess) {
            System.out.print("Enter your guess: ");
            userGuess = scanner.nextInt();

            if (userGuess != numberToGuess) {
                System.out.println("Try again!");
            }
        }

        System.out.println("Congratulations! You guessed it!");
        scanner.close();
    }
    
}
