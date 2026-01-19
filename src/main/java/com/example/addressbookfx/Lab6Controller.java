package com.example.addressbookfx;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.ContextMenuEvent;
import javafx.stage.Stage;

public class Lab6Controller {

    @FXML private CheckBox cbAgree;
    @FXML private CheckBox cbFriendly;
    @FXML private CheckBox cbFlex;
    @FXML private CheckBox cbHard;

    @FXML private ChoiceBox<String> choiceBox;
    @FXML private ComboBox<String> comboBox;

    @FXML private RadioButton rbProperties;
    @FXML private RadioButton rbLayout;
    @FXML private RadioButton rbCode;
    @FXML private RadioButton rbControls;

    @FXML private Label resultLabel;
    @FXML private Label scoreLabel;

    private ToggleGroup group;

    @FXML
    public void initialize() {
        choiceBox.getItems().addAll("Правильно", "Неправильно");
        choiceBox.getSelectionModel().selectFirst();

        comboBox.getItems().addAll("2", "3", "4", "5", "6");
        comboBox.getSelectionModel().select("5");

        group = new ToggleGroup();
        rbProperties.setToggleGroup(group);
        rbLayout.setToggleGroup(group);
        rbCode.setToggleGroup(group);
        rbControls.setToggleGroup(group);

        rbProperties.setSelected(true);

        ContextMenu cm = new ContextMenu();
        MenuItem miCheck = new MenuItem("Перевірити все");
        MenuItem miReset = new MenuItem("Очистити");
        MenuItem miExit = new MenuItem("Вихід");

        miCheck.setOnAction(e -> onCheckAll());
        miReset.setOnAction(e -> onReset());
        miExit.setOnAction(e -> onExit());

        cm.getItems().addAll(miCheck, miReset, new SeparatorMenuItem(), miExit);

        resultLabel.setOnContextMenuRequested((ContextMenuEvent e) ->
                cm.show(resultLabel, e.getScreenX(), e.getScreenY())
        );
    }

    @FXML
    private void onCheckChoice() {
        boolean ok = "Неправильно".equals(choiceBox.getValue());
        resultLabel.setText(ok ? "Вітаємо! Ваша відповідь правильна!" : "Подумайте ще раз!");
        updateScore();
    }

    @FXML
    private void onCheckCombo() {
        boolean ok = "5".equals(comboBox.getValue());
        resultLabel.setText(ok ? "Вітаємо! Ваша відповідь правильна!" : "Подумайте ще раз!");
        updateScore();
    }

    @FXML
    private void onCheckAll() {
        boolean okCb = isCheckBoxCorrect();
        boolean okChoice = "Неправильно".equals(choiceBox.getValue());
        boolean okCombo = "5".equals(comboBox.getValue());
        boolean okRadio = rbProperties.isSelected();

        int score = 0;
        if (okCb) score++;
        if (okChoice) score++;
        if (okCombo) score++;
        if (okRadio) score++;

        scoreLabel.setText("Правильних відповідей: " + score + "/4");
        resultLabel.setText(score == 4 ? "Вітаємо! Ваша відповідь правильна!" : "Подумайте ще раз!");
    }

    private void updateScore() {
        boolean okCb = isCheckBoxCorrect();
        boolean okChoice = "Неправильно".equals(choiceBox.getValue());
        boolean okCombo = "5".equals(comboBox.getValue());
        boolean okRadio = rbProperties.isSelected();

        int score = 0;
        if (okCb) score++;
        if (okChoice) score++;
        if (okCombo) score++;
        if (okRadio) score++;

        scoreLabel.setText("Правильних відповідей: " + score + "/4");
    }

    private boolean isCheckBoxCorrect() {
        return cbAgree.isSelected()
                && cbFriendly.isSelected()
                && cbFlex.isSelected()
                && !cbHard.isSelected();
    }

    @FXML
    private void onReset() {
        cbAgree.setSelected(false);
        cbFriendly.setSelected(false);
        cbFlex.setSelected(false);
        cbHard.setSelected(false);

        choiceBox.getSelectionModel().selectFirst();
        comboBox.getSelectionModel().select("5");
        rbProperties.setSelected(true);

        resultLabel.setText("");
        scoreLabel.setText("Правильних відповідей: 0/4");
    }

    @FXML
    private void onExit() {
        Stage stage = (Stage) resultLabel.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void onAbout() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Про програму");
        alert.setHeaderText("Lab 6");
        alert.setContentText("Елементи: CheckBox, ChoiceBox, ComboBox, RadioButton.\nПеревірка відповідей та підрахунок результату.\nКонтекстне меню та MenuBar.");
        alert.showAndWait();
    }
}
