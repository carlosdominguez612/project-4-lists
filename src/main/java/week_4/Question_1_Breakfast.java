package week_4;

import java.util.ArrayList;
import java.util.List;

/**
 *  ArrayList practice.

 *	Remove "Oatmeal" from the ArrayList.
 *	Add the name of your favorite breakfast food to the ArrayList.
 *	Add "Cornflakes" to the ArrayList.
 *	Display all of the items in the ArrayList.
 *	Print a message if the ArrayList contains “Special K”. Print a different message if it does not contain "Special K".
 *
 *	(optional) non-programming question: what does Captain Crunch have to do with computer hacking?
 *
 */

public class Question_1_Breakfast {

    public static void main(String[] args) {
        breakfast();
    }

    public static List<String> breakfast() {

        // Creating a new ArrayList.
        List<String> cereals = new ArrayList<>();

        // Don't modify these three lines
        cereals.add("Special K");
        cereals.add("Captain Crunch");
        cereals.add("Oatmeal");
        
       	/* Remove "Oatmeal" from the ArrayList. */
        cereals.remove("Oatmeal");
        System.out.println(cereals);
        
        // Add the name of your favorite breakfast food to the List.
        cereals.add("Honey Bunches of Oats");
        System.out.println(cereals);
        
        // Add the String "Cornflakes" to the List.
        cereals.add("Cornflakes");
        System.out.println(cereals);
        
        // Print all of the items in the ArrayList, one per line. Use a loop.
        // Enhanced for loop
        // Prints every element of list on new line
        for (String element: cereals) {
            System.out.println(element);
        }

        // An if-statement to print the exact message "Special K is in the list" if the list contains "Special K".
       	if (cereals.contains("Special K")) {
            System.out.println("Special K is in the list");
        }
        // A different message if it does not contain "Special K".
        else {
            System.out.println("Special K is not in the list");
        }

        // A message with the number of items in the list
        System.out.println("The number of breakfast items in the list is " + cereals.size());

        //  what does Captain Crunch have to do with computer hacking?
        /*Famous hacker, John Draper, a.k.a. Captain Crunch, used a toy
        * whistle found in a Captain Crunch cereal box that he used for
        * hacking into telephone lines to make long distance calls*/

        //new comment

        // This line needs to be the last line in this method,
        // so write all of your code before this line.
        // Don't modify this line.
        // The test needs the method to return your ArrayList after the modifications you make.
        return cereals;
    }
}
