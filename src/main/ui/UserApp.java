// Reference: I get these code from JsonSerializationDemo
// Here's the repository: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git

package ui;

import java.util.*;

import model.Movie;
import model.MovieList;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

// Represents an userapp that users can do some operation to the program.
public class UserApp {
    private static final String JSON_STORE = "./data/movielist.json";
    private Scanner input;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    MovieList allMovies;

    // EFFECTS: run the user application.
    public UserApp() {
        runUser();
    }

    // MODIFIES: this
    // EFFECTS: process user input.
    private void runUser() {
        boolean keepGoing = true;
        String command = null;

        init();

        while (keepGoing) {
            displayMenu();
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("q")) {
                keepGoing = false;
            } else {
                processCommand(command);
            }
        } 

        System.out.println("Goodbye!");
    }

    // MODIFIES: this
    // EFFECTS: process user command.
    private void processCommand(String command) {
        if (command.equals("a")) {
            addMovie();
        } else if (command.equals("l")) {
            upvote();
        } else if (command.equals("d")) {
            downvote();
        } else if (command.equals("v")) {
            viewAllInCategory();
        } else if (command.equals("p")) {
            viewPopularity();
        } else if (command.equals("t")) {
            viewTop3();
        } else if (command.equals("g")) {
            loadMovieList();
        } else if (command.equals("s")) {
            saveMovieList();
        } else {
            System.out.println("Selection not valid...");
        }
    }

    @SuppressWarnings("methodlength")
    // MODIFIES: this
    // EFFECTS: initialize movies
    private void init() {
        input = new Scanner(System.in);
        allMovies = new MovieList("movies");
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

        input.useDelimiter("\r?\n|\r");
    }

    // EFFECTS: display menu of options to user.
    private void displayMenu() {
        System.out.println("\nSelect from:");
        System.out.println("\ta -> add a movie");
        System.out.println("\tl -> likes");
        System.out.println("\td -> dislikes");
        System.out.println("\tv -> view movies");
        System.out.println("\tp -> view popularity");
        System.out.println("\tt -> view top 3 movies");
        System.out.println("\tg -> load movie list from file");
        System.out.println("\ts -> save movie list to file");
        System.out.println("\tq -> quit");
    }

    // EFFECTS: get a movie and classify it into the corrresbonding category if the movie is not in the program.
    private void addMovie() {
        System.out.println("Enter the name of the movie you want to add: ");
        String name = input.next();
        if (allMovies.inTheList(name)) {
            System.out.println("The movie is already in the list!");
        } else {
            System.out.println("Enter the category of the movie: ");
            String choose = input.next();
            Movie m = new Movie(name, choose);
            allMovies.addToList(m);
        }
    }

    // EFFECTS: give a like to the movie.
    //          If the movie is not in the program, add it and classify it and give it a like.
    private void upvote() {
        System.out.println("Enter the name of the movie you like: ");
        String name = input.next();

        if (allMovies.getMovie(name) != null) {
            allMovies.getMovie(name).addLikes();
            System.out.println("Successfully give a like to the movie!");
        } else {
            System.out.println("Enter the category of the movie: ");
            String choose = input.next();
            Movie m = new Movie(name, choose);
            allMovies.addToList(m);
            allMovies.getMovie(name).addLikes();
            System.out.println("Successfully give a like to the movie!");
        }
    }

    // EFFECTS: give a dislike to the movie.
    //          If the movie is not in the program, add it and classify it and give it a dislike.
    private void downvote() {
        System.out.println("Enter the name of the movie you dislike: ");
        String name = input.next();

        if (allMovies.getMovie(name) != null) {
            allMovies.getMovie(name).addDislikes();
            System.out.println("Successfully give a dislike to the movie!");
        } else {
            System.out.println("Enter the category of the movie: ");
            String choose = input.next();
            Movie m = new Movie(name, choose);
            allMovies.addToList(m);
            allMovies.getMovie(name).addDislikes();
            System.out.println("Successfully give a dislike to the movie!");
        }
    }

    // EFFECTS: view movies in the category.
    private void viewAllInCategory() {
        System.out.print("Enter the category of a movie ");
        System.out.print("(Choose from: action, comedy, horror, mystery, crime, romance, sciencefiction): \n");
        String choose = input.next();
        MovieList movieList = allMovies.getMoviesInCategory(choose);
        List<String> list = new ArrayList<>();
        for (Movie movie : movieList.getList()) {
            list.add(movie.getName());
        }
        System.out.println(list);
    }

    // EFFECTS: see popularity of the movie.
    private void viewPopularity() {
        System.out.println("Enter the name of the movie you want to inquire: ");
        String name = input.next();

        if (allMovies.getMovie(name) != null) {
            System.out.println(allMovies.getMovie(name).getReview());
        } else {
            System.out.println("Sorry, the movie is not in the program!");
        }
    }

    // EFFECTS: see top 3 most popular movie in the category and their rate.
    private void viewTop3() {
        System.out.print("Enter the category of a movie ");
        System.out.print("(Choose from: action, comedy, horror, mystery, crime, romance, sciencefiction): \n");
        String choose = input.next();
        MovieList list = allMovies.getMoviesInCategory(choose);
        List<Movie> category = list.viewTop3();
        System.out.println("Here's top 3 movies in the category: ");
        System.out.println(category.get(0).getName() + "  " + category.get(0).getReview());
        System.out.println(category.get(1).getName() + "  " + category.get(1).getReview());
        System.out.println(category.get(2).getName() + "  " + category.get(2).getReview());
    }

     // EFFECTS: saves the workroom to file
    private void saveMovieList() {
        try {
            jsonWriter.open();
            jsonWriter.write(allMovies);
            jsonWriter.close();
            System.out.println("Saved all " + allMovies.getCategory() + " lists to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads workroom from file
    private void loadMovieList() {
        try {
            allMovies = jsonReader.read();
            System.out.println("Loaded " + allMovies.getCategory() + " from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

}
