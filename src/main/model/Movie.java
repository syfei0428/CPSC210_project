package model;

import org.json.JSONObject;
import persistence.Writable;

// Represent a movie with its name, category and the review from the user.
public class Movie implements Writable {
    private String name;        // movie name
    private String category;    // movie category
    private int likes;          // the number of people who like the movie
    private int dislikes;       // the number of people who dislike the movie
    private int review;         // the overall review of the movie

    // REQUIRES: movieName has a non-zero length
    // EFFECTS: name on movie is set to movieName;
    //          category on movie is set to movieCategory;
    //          the initial likes and dislikes should be 0;
    //          the number of review is the difference between likes and dislikes.
    public Movie(String movieName, String categoryName) {
        name = movieName;
        category = categoryName;
        likes = 0;
        dislikes = 0;
    }

    // EFFECTS: get the name of the movie.
    public String getName() {
        return name;
    }

    // EFFECTS: get the category of the movie.
    public String getCategory() {
        return category;
    }

    // EFFECTS: get the likes of the movie.
    public int getLikes() {
        return likes;
    }

    // EFFECTS: get the dislikes of the movie.
    public int getDislikes() {
        return dislikes;
    }

    // EFFECTS: get the review of the movie.
    public int getReview() {
        review = likes - dislikes;
        return review;
    }

    // MODIFIES: this
    // EFFECTS: add one to the number of likes.
    public void addLikes() {
        likes++;
        EventLog.getInstance().logEvent(new Event("Like added"));
    }

    // MODIFIES: this
    // EFFECTS: add one to the number of likes for load.
    public void addLikesForLoad() {
        likes++;
    }

    // MODIFIES: this
    // EFFECTS: add one to the number of dislikes.
    public void addDislikes() {
        dislikes++;
        EventLog.getInstance().logEvent(new Event("Dislike added"));
    }

    // MODIFIES: this
    // EFFECTS: add one to the number of dislikes for load.
    public void addDislikesForLoad() {
        dislikes++;
    }

    // MODIFIES: this
    // EFFECTS: give movie its category.
    public void classify(String categoryName) {
        this.category = categoryName;
        EventLog.getInstance().logEvent(new Event("The movie is in " + categoryName));
    }

    // EFFECTS: return a string representation of this movie.
    public String getInfo() {
        return "[name: " + name
                + ", category: " + category 
                + ", review: " + review + "]";
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("category", category);
        json.put("likes", likes);
        json.put("dislikes", dislikes);
        return json;
    }

}
