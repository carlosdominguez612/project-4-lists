package week_4;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static input.InputUtils.positiveIntInput;
import static input.InputUtils.yesNoInput;

/**

 Finish this program to roll a set of dice. Generate a random number between 1 and 6 for
 each dice to be rolled, and save the values in a list.

 Display the total of all the dice rolled.

 In some games, rolling the same number on all dice has a special meaning.
 In your program, check if all dice have the same value, and print a message
 if all the dice show the same value.  In other words, you'll need to write a method that
 checks if all of the values in a list are the same.
 
 */

public class Question_2_Dice_Roll {

    public static final String SAME_VALUES = "All the dice have the same value!";

    static Random rnd = new Random();   // You will use this Random number generator in your roll method.

    public static void main(String[] args) {

        // You don't need to modify this method.
        // test

        // How many dice to roll?
        int numberOfDice = positiveIntInput("How many dice would you like to roll?");

        // A do loop is similar to a while loop, but the condition is
        // checked at the end of one loop iteration.
        // So the set of dice are always rolled at least one time.

        do {
            // Roll the dice
            List<Integer> diceValues = roll(numberOfDice);

            // Print the dice values rolled
            System.out.println("The dice have the values: " + diceValues);
            System.out.println("The total of all dice: " + diceTotal(diceValues));

            if (allSameValue(diceValues)) {
                System.out.println(SAME_VALUES);
            }

        } while (yesNoInput("Do you want to roll again?"));
    }


    public static List<Integer> roll(int numberOfDice) {

        // Use the Random rnd variable declared on line 28 to generate random numbers.
        // Don't create another Random object.

        // An ArrayList of Integer values.
        List<Integer> diceValues = new ArrayList<>();

        // loop to roll the given number of dice. Store the values in an ArrayList and return it.
        // if the numberOfDice is 0 or negative, return an empty List.
        if (numberOfDice >= 1) {
            for (int i = 0; i < numberOfDice; i++) {
                diceValues.add(rnd.nextInt(6) + 1); //random number between 1 and 6
            }
        }

        return diceValues;

    }


    public static int diceTotal(List<Integer> diceValues) {

        // if the diceValues List is null, return 0.  (hint: do this check first)
        if (diceValues == null) {
            return 0;
        }
        // if the diceValues List is empty, return 0.
        if (diceValues.isEmpty()) {
            return 0;
        }
        
        // Add up all of the values in the List and return this total.
        // this should still work for any number of dice in the diceValues List.
        int total = 0;
        for (Integer diceValue : diceValues) {
            total = total + diceValue;
        }

        return total;
    }


    public static boolean allSameValue(List<Integer> diceValues) {

        boolean allSameValue = true;

        // if the diceValues List is null, return false. (hint: do this check first)
        if (diceValues == null) {
            return false;
        }
        // if the diceValues List is empty, return false
        if (diceValues.isEmpty()) {
            return false;
        }
    
        // returns true if all of the values in the diceValues List are the same.
        // this method works for 0 dice, 1 dice, 2 dice, 3 dice, 100 dice...
//        for (Integer diceValue : diceValues) {
//            if (diceValue == diceValues.get(1)) {
//                return true;
//            } else {
//                return false;
//            }
//        }
        int diceOne = diceValues.get(0);
        for (int i = 1; i < diceValues.size(); i++) {
            if (diceOne != diceValues.get(i)) {
                allSameValue = false;
                break;
            }
        }

        return allSameValue;

        // TODO In some games, the order of the dice matters, so don't sort or otherwise modify the diceValues list.

    }
    
}
