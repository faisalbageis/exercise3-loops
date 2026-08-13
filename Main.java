package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

/*
1. Write a program that prints the numbers from 1 to 100 such that:
   If the number is a multiple of 3, you need to print "Fizz" instead of that number.
   If the number is a multiple of 5, you need to print "Buzz" instead of that number.
   If the number is a multiple of both 3 and 5, you need to print "FizzBuzz" instead of that number.
 */
        for(int i =1;i<=100;i++){
            if(i%3==0&&i%5==0){
                System.out.println("FizzBuzz");
            } else if (i%3==0) {
                System.out.println("Fizz");
            } else if (i%5==0) {
                System.out.println("BUZZ");
            }else {
                System.out.println(i);
            }
        }
//=================================================================================
/*
2.Write a Java program to reverse a string.
Test Data: Input a string: The quick brown fox Expected Output: Reverse string: xof nworb kciuq ehT
 */
        Scanner scanner =new Scanner(System.in);
        System.out.print("please enter the String you want to reverse: ");
        String sentnce =  scanner.nextLine();
        System.out.print("Reverse string: ");
         for(int i =sentnce.length()-1;i>=0;i--){
             System.out.print(sentnce.charAt(i));
         }
        System.out.println(" ");



//==================================================================================
/*
3. Write a program to find the factorial value of any number entered through the keyboard.
*/
        int fictorial = 1;
        System.out.print("please enter the number to get  factorial: ");
        int num1 = scanner.nextInt();
        for(int i = num1 ;i>0;i--){
            fictorial *= i;
        }
        System.out.println("the fictorial is : "+fictorial);

//=====================================================================================
/*
4.Two numbers are entered through the keyboard. Write a program to find the value of
one number raised to the power of another. (Do not use Java built-in method)
*/
        System.out.print("please enter the base number :");
        int base = scanner.nextInt();

        System.out.print("enter the power :");
        int power = scanner.nextInt();
         int reeult = base;
        for(int i =1;i<power;i++){
            reeult *= base;
        }
        System.out.println("the result is :"+reeult);

//============================================================================
/*
5. Write a program that reads a set of integers, and then prints the sum of the even and odd integers.
 */
        boolean resume = true;
        int sum_odd=0;
        int sum_even=0;
        int num;
        while (resume){
            System.out.print("please enter number : ");
            num = scanner.nextInt();
            if(num %2==0){
                sum_even +=num;
            }else {
                sum_odd+=num;
            }

            System.out.print("do you want to add another number (true/false) : ");
            resume = scanner.nextBoolean();
        }
        System.out.println("the odd sum = " + sum_odd);
        System.out.println("the even sum = "+ sum_even);


//==============================================================================
/*
6. Write a program that prompts the user to input a positive integer.
It should then output a message indicating whether the number is a prime number.
 */
        System.out.print("please enter positive integer : ");
        int positiveInt = scanner.nextInt();
        boolean prime = true;
        if(positiveInt >1){
            for(int i =2 ;i<positiveInt;i++){
                if(positiveInt%i==0){
                    prime = false;
                }
            }
        }
        if(prime){
            System.out.println("the number is prime");
        }else{
            System.out.println("the number is not prime ");
        }
//==========================================================================================
/*
7.Use a for loop to print headings for four weeks (Weeks 1 - 4).
Then use another for loop to print the days (Days 1 -7) for each week.
Expected Output:
Week 1
Day1
Day2
Day3
Day4
Day5
Day6
Day7
Week 2
Day1
Day2
•••
*/
        for(int i =1;i<=4;i++){
            System.out.println("weak "+ i);
            for(int y =1;y<=7;y++){
                System.out.println("day "+y);
            }
        }
//==============================================================================================
/*
8. Write a program thats check if the word is a palindrome or not.
hint: A string is said to be a palindrome if it is the same if we start reading it from left to right or right to left.
 */
        System.out.print("please enter the word you want to check : ");
        scanner.nextLine();
        String word = scanner.nextLine();
        String revWord = "";
       for(int i = word.length()-1;i>=0;i--){
           revWord += word.charAt(i);
       }
        if(word.equals(revWord)){
            System.out.println("the word is palindrome ");
        }else {
            System.out.println("the word in not palindrome");
        }

    }
}