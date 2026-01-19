package com.example.addressbookfx;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class OtherLabsController {

    @FXML
    private Label infoLabel;

    @FXML
    private ImageView imageView;

    @FXML
    private Button changeBtn;

    private Image secondImage;

    @FXML
    public void initialize() {
        secondImage = new Image(
                getClass().getResource("/com/example/addressbookfx/imag2.jpg").toExternalForm()
        );
    }

    @FXML
    private void onChangeImage() {
        imageView.setImage(secondImage);
        infoLabel.setText("Зображення успішно змінено!");
        changeBtn.setDisable(true);
    }

    @FXML
    private void onOpenLab6() {
        openWindow("lab6.fxml", "Lab 6", 900, 340);
    }

    @FXML
    private void onOpenLab7() {
        openWindow("lab7.fxml", "Lab 7", 980, 560);
    }

    private void openWindow(String fxml, String title, int w, int h) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(fxml));
            Scene scene = new Scene(loader.load(), w, h);

            Stage stage = new Stage();
            stage.setTitle(title);
            stage.initOwner(imageView.getScene().getWindow());
            stage.initModality(Modality.WINDOW_MODAL);
            stage.setScene(scene);
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
