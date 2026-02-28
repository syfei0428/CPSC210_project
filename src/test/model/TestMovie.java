package model;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestMovie {
    Movie testMovie;
    
    @BeforeEach
    void runBefore() {
        testMovie = new Movie("And Then There Were None", "mystery");
    }

    @Test
    void testConstructor() {
        assertEquals("And Then There Were None", testMovie.getName());
        assertEquals("mystery", testMovie.getCategory());
        assertEquals(0, testMovie.getLikes());
        assertEquals(0, testMovie.getDislikes());
    }

    @Test
    void testGetName() {
        assertEquals("And Then There Were None", testMovie.getName());
    }

    @Test
    void testGetCategory() {
        assertEquals("mystery", testMovie.getCategory());
        testMovie.classify("action");
        assertEquals("action", testMovie.getCategory());
    }

    @Test
    void testGetLikes() {
        assertEquals(0, testMovie.getLikes());
        testMovie.addLikes();
        assertEquals(1, testMovie.getLikes());
    }

    @Test
    void testGetDislikes() {
        assertEquals(0, testMovie.getDislikes());
        testMovie.addDislikes();
        assertEquals(1, testMovie.getDislikes());
    }

    @Test
    void testGetReview() {
        assertEquals(0, testMovie.getReview());
        testMovie.addLikes();
        assertEquals(1, testMovie.getReview());
        testMovie.addDislikes();
        assertEquals(0, testMovie.getReview());
    }

    @Test
    void testAddLikes() {
        testMovie.addLikes();
        assertEquals(1, testMovie.getLikes());
    }

    @Test
    void testMultipleAddLikes() {
        testMovie.addLikes();
        testMovie.addLikes();
        assertEquals(2, testMovie.getLikes());
    }

    @Test
    void testAddDislikes() {
        testMovie.addDislikes();
        assertEquals(1, testMovie.getDislikes());
    }

    @Test
    void testMultipleAddDislikes() {
        testMovie.addDislikes();
        testMovie.addDislikes();
        assertEquals(2, testMovie.getDislikes());
    }

    @Test
    void testClassify() {
        assertEquals("mystery", testMovie.getCategory());
        testMovie.classify("romance");
        assertEquals("romance", testMovie.getCategory());
        testMovie.classify("mystery");
        assertEquals("mystery", testMovie.getCategory());
    }

    @Test
    void testGetInfo() {
        assertTrue(testMovie.getInfo().contains("name: And Then There Were None, category: mystery, review: 0"));
    }

}
