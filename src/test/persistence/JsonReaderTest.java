// Reference: I get these code from JsonSerializationDemo
// Here's the repository: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git

package persistence;

import model.Movie;
import model.MovieList;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyMovieList() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyMovieList.json");
        try {
            MovieList ml = reader.read();
            assertEquals("movies", ml.getCategory());
            assertEquals(0, ml.getList().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralMovieList() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralMovieList.json");
        try {
            MovieList ml = reader.read();
            assertEquals("movies", ml.getCategory());
            List<Movie> movies = ml.getList();
            assertEquals(2, movies.size());
            checkMovie("action movie", "action", movies.get(0));
            checkMovie("mystery movie", "mystery", movies.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}