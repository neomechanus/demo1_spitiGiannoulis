package giannoulis.demo1;

import giannoulis.demo1.EnumsPackage.MovieSerieGenre;
import java.util.*;

public class movie {
    private String name;
    private int year;
    private MovieSerieGenre genre;
    private int length;
    private String director;
    private double ratingIMDB;
    private String mainActor;
    private Map<Integer, Integer> ratingsMap = new HashMap<>();

    public movie(String name,int year,MovieSerieGenre genre,int length,String director,String mainActor, double ratingIMDB, Map<Integer, Integer> ratingsMap){
        this.name = name;
        this.year = year;
        this.genre = genre;
        this.length = length;
        this.director = director;
        this.mainActor = mainActor;
        this.ratingsMap = ratingsMap;
        this.ratingIMDB = ratingIMDB;
    }

    public void userRatingAddition(int userID, int movieRating){ ratingsMap.put(userID, movieRating); }

    public float calculateAverageUserRatingMovie() {
        if (ratingsMap == null || ratingsMap.isEmpty()) return 0f;
        float sum = 0;
        for (int r : ratingsMap.values()) sum += r;
        return sum / ratingsMap.size();
    }

    public static movie addMovie(String name,int year,MovieSerieGenre genre,int length,String director,String mainActor, double ratingIMDB, Map<Integer, Integer> ratingsMap){
        return new movie(name,year,genre,length,director,mainActor,ratingIMDB,ratingsMap);
    }


    // === Getters/Setters που θα “διαβάζει” ο TableView ===
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public MovieSerieGenre getGenre() { return genre; }
    public void setGenre(MovieSerieGenre genre) { this.genre = genre; }

    public int getLength() { return length; }                  // FIX: ήταν getLenght()
    public void setLength(int length) { this.length = length; } // FIX: ήταν setMainActor(int)

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }

    public String getMainActor() { return mainActor; }
    public void setMainActor(String mainActor) { this.mainActor = mainActor; }

    public double getRatingIMDB() { return ratingIMDB; }
    public void setRatingIMDB(double rating) { this.ratingIMDB = rating; }

    public Map<Integer, Integer> getRatings() { return ratingsMap; }

    // helper για τη στήλη userRating (μέσος όρος)
    public double getUserRating() { return calculateAverageUserRatingMovie(); }
}
