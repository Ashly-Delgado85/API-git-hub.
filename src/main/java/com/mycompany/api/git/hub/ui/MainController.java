package com.mycompany.api.git.hub.ui;

import com.mycompany.api.git.hub.domain.Repo;
import com.mycompany.api.git.hub.domain.User;
import com.mycompany.api.git.hub.service.GitHubApi;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class MainController {

    @FXML private TextField txtUser;
    @FXML private Label lblName;
    @FXML private Label lblBio;
    @FXML private Label lblFollowers;
    @FXML private Label lblLocation;
    @FXML private Label lblBlog;
    @FXML private Label lblCreated;
    @FXML private ImageView imgAvatar;

    @FXML private TableView<Repo> tblRepos;
    @FXML private TableColumn<Repo, String> colName;
    @FXML private TableColumn<Repo, String> colDesc;
    @FXML private TableColumn<Repo, String> colLang;
    @FXML private TableColumn<Repo, Integer> colStars;
    @FXML private TableColumn<Repo, Integer> colForks;
    @FXML private TableColumn<Repo, String> colUpdated;

    @FXML private PieChart chartLanguages;

    private final GitHubApi api = new GitHubApi();

    @FXML
    public void initialize() {
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colDesc.setCellValueFactory(new PropertyValueFactory<>("description"));
        colLang.setCellValueFactory(new PropertyValueFactory<>("language"));
        colStars.setCellValueFactory(new PropertyValueFactory<>("stargazers_count"));
        colForks.setCellValueFactory(new PropertyValueFactory<>("forks_count"));
        colUpdated.setCellValueFactory(new PropertyValueFactory<>("updated_at"));
    }

    @FXML
    private void onSearch() {
        String username = txtUser.getText().trim();

        if (username.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Debe ingresar un nombre de usuario de GitHub.");
            return;
        }

        try {
            User user = api.getUser(username);

            lblName.setText(user.getName() != null ? user.getName() : user.getLogin());
            lblBio.setText(user.getBio() != null ? user.getBio() : "Sin biografía disponible");
            lblFollowers.setText("👥 Seguidores: " + user.getFollowers() + " | Siguiendo: " + user.getFollowing());
            lblLocation.setText("📍 " + (user.getLocation() != null ? user.getLocation() : "Ubicación no disponible"));
            lblBlog.setText("🔗 " + (user.getBlog() != null ? user.getBlog() : "Blog no disponible"));
            lblCreated.setText("📅 Desde: " + (user.getCreated_at() != null ? user.getCreated_at() : "Desconocido"));

            if (user.getAvatar_url() != null && !user.getAvatar_url().isEmpty()) {
                imgAvatar.setImage(new Image(user.getAvatar_url(), true));
            } else {
                imgAvatar.setImage(null);
            }

            List<Repo> repos = api.getRepos(username);
            tblRepos.setItems(FXCollections.observableArrayList(repos));

            updateLanguageChart(repos);

        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, e.getMessage());
            clearUI();
        }
    }

  private void updateLanguageChart(List<Repo> repos) {
    Map<String, Integer> langCount = new HashMap<>();

    for (Repo repo : repos) {
        String lang = repo.getLanguage() != null ? repo.getLanguage() : "Sin especificar";
        langCount.put(lang, langCount.getOrDefault(lang, 0) + 1);
    }

   
    javafx.collections.ObservableList<PieChart.Data> chartData = FXCollections.observableArrayList();

    for (Map.Entry<String, Integer> entry : langCount.entrySet()) {
        chartData.add(new PieChart.Data(entry.getKey(), entry.getValue()));
    }

    chartLanguages.setData(chartData);
}


    private void clearUI() {
        lblName.setText("Error al cargar datos");
        lblBio.setText("");
        lblFollowers.setText("");
        lblLocation.setText("");
        lblBlog.setText("");
        lblCreated.setText("");
        imgAvatar.setImage(null);
        tblRepos.getItems().clear();
        chartLanguages.getData().clear();
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setTitle("GitHub API");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
