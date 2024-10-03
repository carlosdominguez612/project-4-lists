package week_4;

import java.util.*;

import static input.InputUtils.*;

/**
 * Finish the methods in this program that creates and manages a movie watchlist.
 * Follow the instructions in the methods.
 */


public class Question_3_Movie_Watch_List {

    public static void main(String[] args) {

        /* You don't need to modify this main method but it won't affect the
        tests if you do. You may wish to add or modify this method to help test
        your new code.
        */

        // Create new ArrayList to contain names of movies to watch

        List<String> movieWatchList = new ArrayList<>();

        // Adding movies

        do {
            String newMovieName = stringInput("Enter name of movie to watch");
            addMovie(newMovieName, movieWatchList);
        } while (yesNoInput("Add more movies?"));
        System.out.println(movieWatchList);

        // Get the next movie to watch

        String nextMovie = getNextMovie(movieWatchList);
        if (nextMovie != null) {
            System.out.println("The next movie to watch is " + nextMovie);
        }
        else {
            System.out.println("There are no movies in the watchlist.");
        }

        // Getting a random movie

        String randomMovie = getRandomMovieFromWatchList(movieWatchList);
        if (randomMovie != null) {
            System.out.println("A random movie from the list is " + randomMovie);
        }
        else {
            System.out.println("There are no movies in the watchlist.");
        }

        // Removing a movie - you've watched it, or don't want to watch it

        String movieToRemove = stringInput("Enter the name of a movie to remove");
        removeMovie(movieToRemove, movieWatchList);

        // Display all movies in order added
        System.out.println("\n ** All movies, in order to watch **\n");
        printMoviesInWatchListOrder(movieWatchList);

        // Display all movies in name order
        System.out.println("\n ** All movies, in name order **\n");
        printMoviesInNameOrder(movieWatchList);

    }


    public static void addMovie(String movie, List<String> movies) {

        /* Part 1.



        This method should add the String movie to the END of the movies List,
        but only if the movie is not in the list.

        Don't change the case of the movie string when adding it to the movies list.
        If the movie is 'WALL-E' then add this exact string.
        If the movie is 'Star Wars: Episode IV – A New Hope' add this exact string.

        If the movies list contains ['Up', 'Jaws', 'Spiderman']
        and the movie String is 'Rocky' then it should be added to the end of the list.
        The movies list will become ['Up', 'Jaws', 'Spiderman', 'Rocky']
        Print the message "Movie added!"


        Don't add the movie if it is already in the movies list.
        Your check should be case-insensitive.
        If the movies list contains ['Up', 'Jaws', 'Spiderman']
        and if the movie String is 'Up' then it should NOT be added.
        or, if the movie String is 'up' then it should NOT be added.
        or, if the movie String is 'UP' then it should NOT be added.

        If the movie is already in the list, print the message "This movie is already in your watchlist!"

        This method does not need to return anything.

         */

        // assume movie is not in list, unless we find it when we search the list
        boolean movieInList = false;

            // for every String element in movies array
            for (String element : movies) {
                // if element is equal to movie String, then run nested code
                if (element.equalsIgnoreCase(movie)) {
                    // nested code
                    // prints message and sets boolean to true
                    System.out.println("This movie is already in your watchlist!");
                    movieInList = true;
                    break; // breaks as soon as boolean true
                }
            } // if element is not equal to movie String, then skip nested code
              // and run the rest of the code below

            // boolean is set to false from code above, then run nested code
            if (!movieInList) {
                // nested code
                // prints message and adds String
                System.out.println("Movie added!");
                movies.add(movie);
            }

    }


    public static String getNextMovie(List<String> movies) {

        /* Part 2.

         If the movies list is not null, and has as at least one movie in it,
         return the first movie in the list.

         Don't modify the movies list.

         If the movies list is null, or empty, return null.
         Hint: check if the list is null or empty first.

         */

        // if movies is not Null or empty, return null String
        if (movies == null || movies.isEmpty()) {
            return null;
        } else { // else return first element in array i.e. next in queue
            return movies.get(0);
        }

    }


    public static void removeMovie(String movie, List<String> movies) {

        /* Part 3.

         Remove the movie from the movies list.
         Your check should be case-insensitive.

         If the movie is in the movies list, remove that movie and print the
         message "Movie removed!"

         If the movies list contains ['Up', 'Jaws', 'Spiderman']
         and the movie String is 'Jaws' then the 'Jaws' entry in the list should be removed.
         or if the movie String is 'jaws' then the 'Jaws' entry in the list should be removed.
         or if the movie String is 'JAWS' then the 'Jaws' entry in the list should be removed.

         Print the message "Movie removed!"

         If the movies list contains ['Up', 'Jaws', 'Spiderman']
         and the movie String is 'Rocky' then don't modify the movies list
         Print the message "Movie not found!"

         If the movies list is null, or empty, print the message "Movie not found!"
         Hint: check if the list is null or empty first.

         */

        // Initializing boolean to false
        boolean movieInList = false;

        // Initializing index - will use to retrieve index in loop
        int index = 0;

        if (movies == null || movies.isEmpty()) {
            // prints this if null or empty
            System.out.println("Movie not found!");
        } else { // if not null or not empty, then nested code runs

            // for every String element in movies array...
            for (String element : movies) {
                if (element.equalsIgnoreCase(movie)) { // ... if String element matches String movie
                    // set boolean to true, if matches
                    movieInList = true;
                    // grab the index of element that set boolean to true
                    index = movies.indexOf(element);
                    // stop searching rest of list
                    break;
//                } else { // ... if String element does NOT match String movie, print message
//                    System.out.println("Movie not found!");
                }
            }
        }
        /*Values of initialized variable changed, if input went through if (element.equalsIgnoreCase(movie)) block of code above.
        * Regardless, the next block of code will execute only if boolean was set to true. */

        if (movieInList) {
            System.out.println("Movie removed!");
            movies.remove(index);
        } else {
            System.out.println("Movie not found!");
        }

    }


    public static String getRandomMovieFromWatchList(List<String> movies) {

        /*
         Part 4.

         Return the name of a random movie from the movies list.

         Don't modify the movies list.

         If the movies list is null, or empty, return null.
         Hint: check if the list is null or empty first.

         */

        if (movies == null || movies.isEmpty()) {
            return null;
        }

        // Random number generator
        Random rand = new Random();

        // Getting random number and storing in String variable
        int index = rand.nextInt(movies.size());
        return movies.get(index);

    }


    public static void printMoviesInNameOrder(List<String> movies) {

        /* Part 5.


         Print the movie names in alphabetical order, one movie per line.

         ** Don't modify the original movies list! **

         If the movies list contains ['Up', 'Jaws', 'Spiderman'] you will
         print

         Jaws
         Spiderman
         Up

         You should sort the movies using Java's default sort order for strings,
         and print the exact text of the movie names from the list.

         If the movies list contains ['Up', 'jaws', 'Spiderman']
         Note 'jaws' has lowercase 'j' and lowercase letters are sorted after
         uppercase letters.

         you will print

         Spiderman
         Up
         jaws


         If the movies list is empty or null, print the message 'No movies'

         This method will not return anything.
         */

        // new empty arrayList
        List<String> copyOfMovies = new ArrayList<>();

        // if movies array is null or empty print message
        if (movies == null || movies.isEmpty()) {
            System.out.println("No movies"); // message
        } else {
            // for each element (movie) in movies array...
            for (String movie : movies) {
                copyOfMovies.add(movie); // add element (movie) to copyOfMovies arrayList
                                        // can be coded with differently, hence squiggly line
            }
        }
        Collections.sort(copyOfMovies); // not sorting original list, rather sorting copy of list
        // printing elements (movie) of copyOfMovies arrayList on separate new lines
        for (String movie : copyOfMovies) {
            System.out.println(movie);
        }

    }


    public static void printMoviesInWatchListOrder(List<String> movies) {

        /* Part 6.

        TODO Print the movie names in watchlist order, one movie per line.
        Include a number to indicate the movie's position in the watch list.

         ** Don't modify the original movies list! **

         Don't print anything else - only the names of movies and the numbers.

         If the movies list contains ['Up', 'Jaws', 'Spiderman'] you will print

         1. Up
         2. Jaws
         3. Spiderman

         If the movies list is empty or null, print the message 'No movies'

        This method does not return anything.
          */
        if (movies == null || movies.isEmpty()) {
            System.out.println("No movies");
        } else {
            // runs through each element of movies, regardless of number of elements
            for (int i = 0; i < movies.size(); i++) {
                // prints (index + 1) for user readability
                // adds a ". " and adds String element at index i.
                System.out.println((i + 1) + ". " + movies.get(i));
            }
            }
        }

}


