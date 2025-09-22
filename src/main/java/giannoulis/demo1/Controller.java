package giannoulis.demo1;
import giannoulis.demo1.EnumsPackage.MovieSerieGenre;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Paths;
import java.util.Objects;
import java.util.ResourceBundle;

public class Controller implements Initializable {

    @FXML private TextField titleField;        // EnterMovieTitle
    @FXML private TextField yearField;         // EnterYear
    @FXML private TextField durationField;     // EnterDuration (σε λεπτά)
    @FXML private TextField imdbField;         // EnterImdbRating
    @FXML private TextField userRatingField;   // EnterUserRating
    @FXML private ComboBox<String> typeCombo;  // EnterMovieType (genre)
    @FXML private ComboBox<String> directorCombo; // EnterDirector
    @FXML private ComboBox<String> actorCombo;
    @FXML private TextField UserField;

    @FXML private TableView<movie> table;

    @FXML private TableColumn<movie, String>           name;
    @FXML private TableColumn<movie, Integer>          cYear;
    @FXML private TableColumn<movie, MovieSerieGenre>  cGenre;     // <-- επιστρέφει enum
    @FXML private TableColumn<movie, Integer>          cDuration;  // <-- length είναι int
    @FXML private TableColumn<movie, String>           cDirector;
    @FXML private TableColumn<movie, Double>           cImdb;
    @FXML private TableColumn<movie, String>           cMainActor;
    @FXML private TableColumn<movie, Double>           cUserRating;

    private final ObservableList<movie> data = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        name.setCellValueFactory(new PropertyValueFactory<>("name"));            // <-- name
        cYear.setCellValueFactory(new PropertyValueFactory<>("year"));
        cGenre.setCellValueFactory(new PropertyValueFactory<>("genre"));         // enum ok
        cDuration.setCellValueFactory(new PropertyValueFactory<>("length"));     // <-- length
        cDirector.setCellValueFactory(new PropertyValueFactory<>("director"));
        cImdb.setCellValueFactory(new PropertyValueFactory<>("ratingIMDB"));     // <-- ratingIMDB
        cMainActor.setCellValueFactory(new PropertyValueFactory<>("mainActor"));
        cUserRating.setCellValueFactory(new PropertyValueFactory<>("userRating"));// helper getter

        try {
            URL csv = getClass().getResource("/giannoulis/demo1/moviesData.csv");
            if (csv == null) throw new IllegalStateException("moviesData.csv not found on classpath");
            LoadMovies.addMovies(data, Paths.get(csv.toURI()).toString());  // γέμισε ΤΗΝ data
            System.out.println("rows = " + data.size());
        } catch (Exception e) {
            e.printStackTrace();
        }
        SortedList<movie> sorted = new SortedList<>(data);               // χωρίς δικό σου comparator
        sorted.comparatorProperty().bind(table.comparatorProperty());
        table.setItems(sorted);

// default sort: κατά userRating φθίνουσα
        cUserRating.setSortType(TableColumn.SortType.DESCENDING);
        table.getSortOrder().setAll(cUserRating);   // βάλε ΜΟΝΟ αυτή τη στήλη στη σειρά
        table.sort();
    }
    // Getters για τα Textfield,Combobox
    public String getTitleInput() { return safeText(titleField); }
    public Integer getYearInput() { return parseInt(yearField); }
    public String getGenreInput() { return typeCombo.getValue(); }
    public Integer getDurationInput() { return parseInt(durationField); }
    public String getDirectorInput() { return directorCombo.getValue(); }
    public Double getImdbInput() { return Double.valueOf(parseDouble(imdbField)); }
    public String getMainActorInput() { return actorCombo.getValue(); }
    public Double getUserRatingInput() {

        return Double.valueOf(userRatingField == null ? null : parseDouble(userRatingField));
    }
    public Integer getUserInput() { return parseInt(u); }
    // Μεθοδοι για να μην σκαει το προγραμμα αν ο χρηστης βάλει κενό σε Fieldtext ή σε combobox
    private static String safeText(TextField tf) {
        return tf == null || tf.getText() == null ? "" : tf.getText().trim();
    }

    private static Integer parseInt(TextField tf) {
        try {
            return Integer.parseInt(safeText(tf));
        } catch (Exception e) {
            return null;
        }
    }

    private static Integer parseDouble(TextField tf) {
        try {
            return Double.parseDouble(safeText(tf));
        } catch (Exception e) {
            return null;
        }
    }
    @FXML
    //button add
    public void onAdd(ActionEvent e) {
        String title = getTitleInput();
        Integer year = getYearInput();
        MovieSerieGenre genre = MovieSerieGenre.valueOf(getGenreInput());
        Integer duration = getDurationInput();
        String director = getDirectorInput();
        Double imdb = getImdbInput();
        String mainActor = getMainActorInput();
        Double userRating = getUserRatingInput();

        // έλεγχοι
        if (title.isEmpty() || year == null || genre == null || duration == null ||
                director == null || imdb == null || mainActor == null ) {
            showInfo("Συμπλήρωσε όλα τα πεδία.");
            return;
        }
        if ( imdb<0 || imdb>10 ){
            showInfo("Wrong Imdb Rating");
            return;
        }
        if  (userRating<0 || userRating>10){
            showInfo("Wrong User Rating");
            return;
        }
        if (userRating == null) userRating = 0.0; // default

        movie.addMovie(title,year,genre,duration,director,imdb,mainActor,);

        clearForm();
    }
    // clear για όταν ο χρήστης προσθεσει ταινίο
    private void clearForm() {
        if (titleField != null) titleField.clear();
        if (yearField != null) yearField.clear();
        if (durationField != null) durationField.clear();
        if (imdbField != null) imdbField.clear();
        if (userRatingField != null) userRatingField.clear();
        if (typeCombo != null) typeCombo.getSelectionModel().clearSelection();
        if (directorCombo != null) directorCombo.getSelectionModel().clearSelection();
        if (actorCombo != null) actorCombo.getSelectionModel().clearSelection();
    }

    private void showInfo(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK).showAndWait();
    }

    public void ReturntoMain(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(
                Objects.requireNonNull(getClass().getResource("/com/example/ber/CinemaGui.fxml"))
        );
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    public void setmovies(ObservableList<movie> movies) { data.setAll(movies); }
    }




