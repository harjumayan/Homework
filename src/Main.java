import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
         /*
        1.Create a class with a private static field and a public static method that modifies the value of the field.
          Write a test class to verify that the value of the field is correctly updated.
        */
        System.out.println("Initial count: " + Counter.getCount());
        int x=19;
        Counter.setCount(x);
        System.out.println("Updated count: " + Counter.getCount());

         /*
        2.Create a class with a static method that accepts an array of integers and returns the index of the maximum value in the array.
          Use this method in another class to find the index of the maximum value in a randomly generated array of integers.
         */
        CheckArray.CheckBiggestNumber(new int[]{19,26,77,55,95,24,101,999});

        /*
            3.Create a class with a static field that is initialized with a random value between 1 and 100.
            Write a program that allows the user to guess the value of the field. The program should provide feedback to the user indicating
            whether the guess is too high, too low, or correct.
         */

//        ??
        GuessGame.guessGame(55);


        /*
           4.Create a class with a final static field that is initialized with the current date and time.
           Write a program that calculates the number of seconds that have elapsed since the field was initialized
         */
//        ??




        /*
         5.Create a class with a static method that accepts an array of objects and returns the object with the highest value according
         to a specific criterion. Use this method in another class to find the oldest person in a list of people.
         */
//      ??


        /*
        6.Create a class with a static method that accepts two strings and returns a string that contains all the characters
        that appear in both strings. Use this method in another class to find the common characters in two randomly generated strings.
         */
        System.out.println(StringUtil.findCommonCharacters("hello","barev"));

    }
}