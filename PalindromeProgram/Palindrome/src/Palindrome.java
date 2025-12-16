import java.util.*;
import java.util.Scanner;

public class Palindrome {

    public static void main(String[] args) {
    
        Scanner sc = new Scanner(System.in);

        System.out.println("***** Palindrome Checker ******");
        System.out.println("1. Check String Palindrome");
        System.out.println("2. Check Number Palindrome");
        System.out.print("Enter the choice : ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                sc.nextLine(); 
                System.out.print("Enter a word: ");
                String string = sc.nextLine();

                String reverseStr = "";
                for (int i = 0; i < string.length(); i++) {
                    reverseStr = string.charAt(i)+ reverseStr ;
                }

                if (string.toLowerCase().equals(reverseStr.toLowerCase())) {
                    System.out.println(string + " is a Palindrome String");
                } else {
                    System.out.println(string +" is not a Palindrome String");
                }
                break;

            case 2:
                System.out.print("Enter a number: ");
                int num = sc.nextInt();

                int Number = num;
                int reverseNum = 0;

                while (num > 0) {
                    int digit = num % 10;
                    reverseNum = reverseNum * 10 + digit;
                    num = num / 10;
                }

                if (Number == reverseNum) {
                    System.out.println(Number + " is a Palindrome Number");
                } else {
                    System.out.println(Number +" is not a Palindrome Number");
                }
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}

