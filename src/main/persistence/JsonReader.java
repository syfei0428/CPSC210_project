// Reference: I get these code from JsonSerializationDemo
// Here's the repository: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git

package persistence;

import model.Event;
import model.EventLog;
import model.Movie;
import model.MovieList;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads movie list from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads movie list from file and returns it;
    // throws IOException if an error occurs reading data from file
    public MovieList read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseMovieList(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses movie list from JSON object and returns it
    private MovieList parseMovieList(JSONObject jsonObject) {
        String category = jsonObject.getString("category");
        MovieList ml = new MovieList(category);
        addMovies(ml, jsonObject);
        return ml;
    }

    // MODIFIES: ml
    // EFFECTS: parses movies from JSON object and adds them to movie list
    private void addMovies(MovieList ml, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("movies");
        for (Object json : jsonArray) {
            JSONObject nextMovie = (JSONObject) json;
            addMovie(ml, nextMovie);
        }
        EventLog.getInstance().logEvent(new Event("Data loaded"));
    }

    // MODIFIES: ml
    // EFFECTS: parses movie from JSON object and adds it to movie list
    private void addMovie(MovieList ml, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String category = jsonObject.getString("category");
        int likes = jsonObject.getInt("likes");
        int dislikes = jsonObject.getInt("dislikes");
        Movie movie = new Movie(name, category);
        while (likes != 0) {
            movie.addLikesForLoad();
            likes--;
        }
        while (dislikes != 0) {
            movie.addDislikesForLoad();
            dislikes--;
        }
        ml.addWithoutRecord(movie);
    }
}