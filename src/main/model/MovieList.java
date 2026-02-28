package model;

import java.util.*;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

// Represent a list of movies
public class MovieList implements Writable {
    private String category;     // The category of the movie list;
    private List<Movie> list;    // The list of movies contains in the MovieList.

    // REQUIRES: category has a non-zero length.
    // EFFECTS: category we got is set to category;
    //          the initial list should be empty.
    public MovieList(String category) {
        this.category = category;
        list = new ArrayList<>();
    }

    // EFFECTS: get the category of movies in the list.
    public String getCategory() {
        return category;
    }

    // EFFECTS: get the category of movies in the list.
    public List<Movie> getList() {
        return list;
    }

    // REQUIRES: inTheList(movie) = false.
    // MODIFIES: this
    // EFFECTS: add the movie to the list and add one to the num.
    public void addToList(Movie movie) {
        list.add(movie);
        EventLog.getInstance().logEvent(new Event("Movie " + movie.getName() + " added"));
    }

    // REQUIRES: inTheList(movie) = false.
    // MODIFIES: this
    // EFFECTS: add the movie to the list for load.
    public void addWithoutRecord(Movie movie) {
        list.add(movie);
    }

    // EFFECTS: determine whether the movie is in the list.
    public boolean inTheList(String name) {
        name = name.toLowerCase();
        if (this.isEmpty()) {
            return false;
        }
        for (Movie movie : list) {
            if (movie.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    // EFFECTS: get all the movies i the list that are in the category;
    public MovieList getMoviesInCategory(String category) {
        MovieList movieList = new MovieList(category);
        for (Movie movie : list) {
            if (movie.getCategory().equals(category)) {
                movieList.addWithoutRecord(movie);
            }
        }
        return movieList;
    }

    // REQUIRES: list.size()>=3.
    // EFFECTS: view the top 3 in the list.
    public List<Movie> viewTop3() {
        List<Movie> movies = new ArrayList<>(list);
        Collections.sort(movies, new Comparator<Movie>() {
            @Override
            public int compare(Movie m1, Movie m2) {
                return Double.compare(m2.getReview(), m1.getReview());
            }
        });
        return movies.subList(0, 3);
    }
    
    // EFFECTS: get a movie from the list, return null if the movie is not in the list.
    public Movie getMovie(String name) {
        for (Movie movie : list) {
            if (movie.getName().equals(name)) {
                return movie;
            }
        }
        return null;
    }

    // EFFECTS: check whether the movielist is empty.
    public boolean isEmpty() {
        if (list.size() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("category", category);
        json.put("movies", moviesToJson());
        return json;
    }

    // EFFECTS: returns movies in this movie list as a JSON array
    private JSONArray moviesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Movie m : list) {
            jsonArray.put(m.toJson());
        }

        return jsonArray;
    }
    
}
