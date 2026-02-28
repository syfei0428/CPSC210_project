package model;

import java.util.*;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class TestMovieList {
    MovieList testMovieList;
    Movie m1;
    Movie m2;
    Movie m3;
    Movie m4;
    Movie m5;

    @BeforeEach
    void runBefore() {
        testMovieList = new MovieList("action");
        m1 = new Movie("action1", "action");
        m2 = new Movie("action2", "action");
        m3 = new Movie("action3", "action");
        m4 = new Movie("action4", "action");
        m5 = new Movie("romance1", "romance");
    }

    @Test
     void testConstructor() {
        assertEquals(0, testMovieList.getList().size());
        assertEquals("action", testMovieList.getCategory());
    }

    @Test
    void testGetCategory() {
        assertEquals("action", testMovieList.getCategory());
    }

    @Test
    void testGetList() {
        assertEquals(0, testMovieList.getList().size());
        testMovieList.addToList(m1);
        testMovieList.addToList(m2);
        testMovieList.addToList(m3);
        testMovieList.addToList(m4);
        List<Movie> list = testMovieList.getList();
        assertEquals(4, list.size());
        assertEquals(m1, list.get(0));
        assertEquals(m2, list.get(1));
        assertEquals(m3, list.get(2));
        assertEquals(m4, list.get(3));
    }

    @Test
    void testAddToList() {
        testMovieList.addToList(m1);
        assertEquals(1, testMovieList.getList().size());
        List<Movie> list1 = testMovieList.getList();
        assertEquals(1, list1.size());
        assertEquals(m1, list1.get(0));
        testMovieList.addToList(m2);
        testMovieList.addToList(m3);
        assertEquals(3, testMovieList.getList().size());
        List<Movie> list2 = testMovieList.getList();
        assertEquals(3, list2.size());
        assertEquals(m1, list2.get(0));
        assertEquals(m2, list2.get(1));
        assertEquals(m3, list2.get(2));
    }

    @Test
    void testInTheList() {
        assertFalse(testMovieList.inTheList("action1"));
        testMovieList.addToList(m1);
        testMovieList.addToList(m2);
        assertTrue(testMovieList.inTheList("action1"));
        assertTrue(testMovieList.inTheList("action2"));
        assertFalse(testMovieList.inTheList("a"));
    }

    @Test
    void testGetMoviesInCategory() {
        MovieList ml1 = testMovieList.getMoviesInCategory("mystery");
        assertEquals("mystery", ml1.getCategory());
        assertEquals(0, ml1.getList().size());
        testMovieList.addToList(m1);
        testMovieList.addToList(m2);
        testMovieList.addToList(m5);
        MovieList ml2 = testMovieList.getMoviesInCategory("action");
        assertEquals("action", ml2.getCategory());
        assertEquals(2, ml2.getList().size());
        assertEquals(m1, ml2.getList().get(0));
        assertEquals(m2, ml2.getList().get(1));
    }

    @Test
    void testViewTop3() {
        m1.addDislikes();
        m2.addLikes();
        m3.addLikes();
        m3.addLikes();
        testMovieList.addToList(m1);
        testMovieList.addToList(m2);
        testMovieList.addToList(m3);
        testMovieList.addToList(m4);
        List<Movie> list = testMovieList.viewTop3();
        assertEquals(3, list.size());
        assertEquals(m3, list.get(0));
        assertEquals(m2, list.get(1));
        assertEquals(m4, list.get(2));
    }

    @Test
    void testGetMovie() {
        assertNull(testMovieList.getMovie("a"));
        testMovieList.addToList(m1);
        testMovieList.addToList(m2);
        testMovieList.addToList(m3);
        testMovieList.addToList(m4);
        assertEquals(m1, testMovieList.getMovie("action1"));
        assertEquals(m2, testMovieList.getMovie("action2"));
        assertEquals(m3, testMovieList.getMovie("action3"));
        assertEquals(m4, testMovieList.getMovie("action4"));
    }

}
