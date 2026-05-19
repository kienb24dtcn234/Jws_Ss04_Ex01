package re.jws_ss04_ex01.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    static class Movie {
        private String movieId;
        private String title;
        private String genre;
        private double rating;

        public Movie(String movieId, String title, String genre, double rating) {
            this.movieId = movieId;
            this.title = title;
            this.genre = genre;
            this.rating = rating;
        }

        public String getMovieId() {
            return movieId;
        }

        public void setMovieId(String movieId) {
            this.movieId = movieId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getGenre() {
            return genre;
        }

        public void setGenre(String genre) {
            this.genre = genre;
        }

        public double getRating() {
            return rating;
        }

        public void setRating(double rating) {
            this.rating = rating;
        }
    }

    @GetMapping
    public List<Movie> getMovies() {

        // Phần 1 - Giải thích lỗi:
        // Trước đây code trả về movies.toString() (kiểu String) nên Spring chỉ gửi chuỗi đó cho client,
        // không dùng Jackson để convert List<Movie> sang JSON.
        // Lớp Movie không override toString(), nên mặc định là dạng Movie@hashCode (vd: Movie@3a1b2c3d).
        // Vì vậy client nhìn thấy ["Movie@3a1b2c3d", "Movie@4f2e1a0b"] thay vì JSON hợp lệ.

        List<Movie> movies = new ArrayList<>();
        movies.add(new Movie("M001", "Inception", "Sci-Fi", 8.8));
        movies.add(new Movie("M002", "Parasite", "Drama", 8.6));

        // Phần 2 - Sửa đúng: trả về List<Movie> để Spring/Jackson tự sinh JSON hợp lệ
        return movies;
    }
}

