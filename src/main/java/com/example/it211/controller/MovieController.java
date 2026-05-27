package com.example.it211.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    // Dummy data for demonstration
    private List<Movie> movies = Arrays.asList(
            new Movie("M001", "Inception", "Sci-Fi", 2010),
            new Movie("M002", "The Matrix", "Sci-Fi", 1999),
            new Movie("M003", "Interstellar", "Sci-Fi", 2014),
            new Movie("M004", "Pulp Fiction", "Crime", 1994),
            new Movie("M005", "Forrest Gump", "Drama", 1994)
    );

    /**
     * Tình huống A: Xem chi tiết một bộ phim theo ID cụ thể.
     * Sử dụng @PathVariable vì movieId là một phần của đường dẫn, định danh tài nguyên cụ thể.
     *
     * Client gửi request: GET /api/v1/movies/M001
     * Kết quả mong đợi: Thông tin chi tiết của bộ phim có movieId = M001.
     */
    @GetMapping("/{movieId}")
    public Movie getMovieById(@PathVariable String movieId) {
        System.out.println("Request received for movie ID: " + movieId);
        return movies.stream()
                .filter(movie -> movie.getMovieId().equals(movieId))
                .findFirst()
                .orElse(null); // Trả về null nếu không tìm thấy
    }

    /**
     * Tình huống B: Lọc danh sách phim theo thể loại (genre).
     * Sử dụng @RequestParam vì genre là một tham số tùy chọn để lọc danh sách.
     *
     * Client gửi request: GET /api/v1/movies?genre=Sci-Fi
     * Kết quả mong đợi: Danh sách tất cả phim thuộc thể loại Sci-Fi.
     */
    @GetMapping
    public List<Movie> getMoviesByGenre(@RequestParam(required = false) String genre) {
        System.out.println("Request received for genre: " + genre);
        if (genre == null || genre.isEmpty()) {
            return movies; // Trả về tất cả phim nếu không có tham số genre
        }
        return movies.stream()
                .filter(movie -> movie.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }

    // Inner class for Movie model (for demonstration purposes)
    private static class Movie {
        private String movieId;
        private String title;
        private String genre;
        private int year;

        public Movie(String movieId, String title, String genre, int year) {
            this.movieId = movieId;
            this.title = title;
            this.genre = genre;
            this.year = year;
        }

        // Getters
        public String getMovieId() {
            return movieId;
        }

        public String getTitle() {
            return title;
        }

        public String getGenre() {
            return genre;
        }

        public int getYear() {
            return year;
        }

        // You might want to add setters, equals(), hashCode(), toString() for a real application
    }
}
