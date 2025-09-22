package giannoulis.demo1;

import giannoulis.demo1.EnumsPackage.MovieSerieGenre;
import javafx.collections.ObservableList;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class LoadMovies {

    public static void addMovies(ObservableList<movie> movies, String movieCsvFile){

        FileReader reader = null;
        movie aMovie = null;

        try{
            reader = new FileReader(movieCsvFile);
            BufferedReader bfrReader = new BufferedReader(reader);
            String basicLine;
            String usersRatingsLine;
            //String userRatingLast;
            int id = 1;
            while ((basicLine = bfrReader.readLine()) != null) {
                String[] movieInfo = basicLine.split(";");
                String movieName = movieInfo[0];
                int movieYear = Integer.parseInt(movieInfo[1].trim());
                MovieSerieGenre movieGenre = MovieSerieGenre.valueOf(movieInfo[2].trim());
                int movieLength = Integer.parseInt(movieInfo[3].trim());
                String movieDirector = movieInfo[4];
                double movieRating = Double.parseDouble(movieInfo[5].trim());
                String movieMainActor = movieInfo[6];

                usersRatingsLine = movieInfo[7].trim();
                Map<Integer, Integer> movieUserRating = new HashMap<>();
                for(String token : usersRatingsLine.split("\\|")){
                    if(token == null || token.isEmpty()) continue;

                    String[] parts = token.split(":",2);
                    if(parts.length != 2) continue;

                    int user = Integer.parseInt(parts[0].trim());
                    int rating = Integer.parseInt(parts[1].trim());
                    movieUserRating.put(user, rating);

                }

                aMovie = new movie(movieName,movieYear,movieGenre,movieLength,movieDirector,movieMainActor,movieRating,movieUserRating);
                movies.add(aMovie);

            }


        }catch(Exception e){
            e.printStackTrace();
        }


    }




}
