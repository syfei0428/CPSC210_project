# Project Movie Enthusiasts Platform

## A Place to Share and Discover Films Based on Popularity

### What Will the Application Do?
This platform is designed to help *movie enthusiasts* discover and share films by organizing movies into categories and allowing users to vote on them. Users can add movies to a relevant category, give a thumbs-up (like) or thumbs-down (dislike), and view the popularity of movies within a category. By fostering a space for film discussions and voting, users can avoid "bad" films and discover hidden gems.

### Who Will Use It?
The platform is intended for *movie lovers* who want to share their film experiences and find out what other users think about different films. It's a space for people who are tired of watching disappointing films and want reliable recommendations from a community of like-minded movie fans.

### Why Is This Project of Interest to You?
As a film enthusiast, I've often struggled to find movies I haven't watched that are worth seeing, and I’ve sometimes been disappointed by films that didn’t live up to expectations. That's why I created this platform—to encourage people to share their film opinions, give valuable recommendations, and ultimately help others find inspiration in their movie-watching journey.

### Advantages:
- **Reliable Recommendations**: By allowing users to vote on films they’ve watched, others can avoid poor choices and focus on what the community genuinely enjoys.
- **Organized Discovery**: Movies are categorized by genre, making it easy to browse and explore based on your preferences.
- **Top Film Highlights**: Users can quickly see the most popular films in any category based on likes and dislikes.

This platform improves the movie-watching experience by saving time and providing reliable recommendations from fellow film enthusiasts.

## User Story

- As a user, I want to be able to add a movie to its corresponding category.
- As a user, I want to be able to give a like or dislike to a movie based on my viewing experience.
- As a user, I want to be able to view all the movies in a specific category.
- As a user, I want to be able to see the popularity of films based on likes and dislikes.
- As a user, I want to see the top three most popular movies in a category based on user votes.


## Phase 4: Task 2

Application is closing. Events logged:
Thu Nov 28 11:44:26 PST 2024
Data loaded
Thu Nov 28 11:44:33 PST 2024
Movie x added
Thu Nov 28 11:44:39 PST 2024
Like added
Thu Nov 28 11:44:45 PST 2024
Like added
Thu Nov 28 11:44:49 PST 2024
Dislike added
Thu Nov 28 11:45:24 PST 2024
Data saved

## Phase 4: Task 3
### Ideas on how to refactor
I plan to refactor the program using the Observer pattern, where the `Movie` and `MovieList` classes will act as `Observable` objects, and the `EventLog` class will serve as the `Observer`. This approach will enhance the program's readability and maintainability.

Additionally, since the program is relatively simple, I can introduce an interface to represent all objects that can be categorized and rated, such as books, movies, flowers, and more. Similarly, I can create an interface for lists. This will allow me to expand the program by adding new classes, such as `Book` and `BookList`, along with their corresponding implementations. With these enhancements, the program will not only handle movies but also any objects that can be classified and rated, making it more versatile and reusable.