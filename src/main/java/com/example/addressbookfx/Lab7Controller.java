package com.example.addressbookfx;

import javafx.fxml.FXML;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.time.LocalDate;

public class Lab7Controller {

    @FXML private DatePicker datePicker;
    @FXML private Label dateLabel;

    @FXML private ColorPicker colorPicker;
    @FXML private StackPane colorPane;

    @FXML private Slider sizeSlider;
    @FXML private Label sizeLabel;

    @FXML private Label fileLabel;
    @FXML private Label statusLabel;

    @FXML private MediaView mediaView;
    @FXML private Slider volumeSlider;
    @FXML private Slider progressSlider;

    private MediaPlayer player;
    private boolean isSeeking;

    @FXML
    public void initialize() {
        sizeSlider.valueProperty().addListener((o, oldV, newV) -> {
            int v = newV.intValue();
            sizeLabel.setText("Розмір тексту: " + v);
            dateLabel.setStyle("-fx-font-size: " + v + "px;");
            fileLabel.setStyle("-fx-font-size: " + v + "px;");
            statusLabel.setStyle("-fx-font-size: " + v + "px;");
        });

        volumeSlider.valueProperty().addListener((o, oldV, newV) -> {
            if (player != null) {
                player.setVolume(newV.doubleValue() / 100.0);
            }
        });

        progressSlider.valueChangingProperty().addListener((o, oldV, newV) -> isSeeking = newV);

        progressSlider.valueProperty().addListener((o, oldV, newV) -> {
            if (player == null) return;
            if (isSeeking) {
                Duration total = player.getTotalDuration();
                if (total != null && !total.isUnknown() && total.toMillis() > 0) {
                    double frac = newV.doubleValue() / 100.0;
                    player.seek(total.multiply(frac));
                }
            }
        });
    }

    @FXML
    private void onPickDate() {
        LocalDate d = datePicker.getValue();
        dateLabel.setText(d == null ? "Дата не вибрана" : "Обрана дата: " + d);
    }

    @FXML
    private void onPickColor() {
        Color c = colorPicker.getValue();
        if (c == null) return;

        int r = (int) Math.round(c.getRed() * 255);
        int g = (int) Math.round(c.getGreen() * 255);
        int b = (int) Math.round(c.getBlue() * 255);

        colorPane.setStyle("-fx-background-color: rgb(" + r + "," + g + "," + b + ");");
    }

    @FXML
    private void onChooseMedia() {
        Stage stage = (Stage) mediaView.getScene().getWindow();

        FileChooser fc = new FileChooser();
        fc.setTitle("Оберіть медіа файл");
        fc.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Media", "*.mp4", "*.m4a", "*.mp3", "*.wav", "*.aac"),
                new FileChooser.ExtensionFilter("All files", "*.*")
        );

        File file = fc.showOpenDialog(stage);
        if (file == null) return;

        fileLabel.setText("Файл: " + file.getName());
        loadMedia(file);
    }

    private void loadMedia(File file) {
        try {
            if (player != null) {
                player.stop();
                player.dispose();
            }

            Media media = new Media(file.toURI().toString());
            player = new MediaPlayer(media);
            mediaView.setMediaPlayer(player);

            player.setVolume(volumeSlider.getValue() / 100.0);

            player.setOnReady(() -> {
                statusLabel.setText("Статус: готово до відтворення");
                progressSlider.setValue(0);
            });

            player.currentTimeProperty().addListener((o, oldV, newV) -> {
                if (player == null) return;
                Duration total = player.getTotalDuration();
                if (total == null || total.isUnknown() || total.toMillis() == 0) return;
                if (!isSeeking) {
                    double frac = newV.toMillis() / total.toMillis();
                    progressSlider.setValue(frac * 100.0);
                }
            });

            player.setOnEndOfMedia(() -> statusLabel.setText("Статус: відтворення завершено"));

            statusLabel.setText("Статус: файл завантажено");
        } catch (Exception e) {
            statusLabel.setText("Статус: помилка завантаження медіа");
            e.printStackTrace();
        }
    }

    @FXML
    private void onPlay() {
        if (player == null) {
            statusLabel.setText("Статус: спочатку оберіть файл");
            return;
        }
        player.play();
        statusLabel.setText("Статус: відтворення");
    }

    @FXML
    private void onPause() {
        if (player == null) return;
        player.pause();
        statusLabel.setText("Статус: пауза");
    }

    @FXML
    private void onStop() {
        if (player == null) return;
        player.stop();
        statusLabel.setText("Статус: зупинено");
    }
}
