package com.example.jpegstegoproject;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.*;

public class StartWindow extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        VBox root = new VBox(15.0);
        root.setPadding(new Insets(0, 0, 0, 0));
        root.setAlignment(Pos.CENTER);
        HBox selector_scheme = new HBox(15.0);
        selector_scheme.setAlignment(Pos.CENTER);
        Label scheme_text = new Label("Способ формирования встраиваемых данных ");
        scheme_text.setFont(new Font(25));
        ObservableList<String> secret_sharing_scheme = FXCollections.observableArrayList("Схема Шамира", "Повтор", "Кодирование Рида-Соломона");
        ComboBox<String> secret_sharing_scheme_ComboBox = new ComboBox<String>(secret_sharing_scheme);
        secret_sharing_scheme_ComboBox.setValue("Схема Шамира");
        secret_sharing_scheme_ComboBox.setStyle("-fx-font: 25px \"\";");
        selector_scheme.getChildren().addAll(scheme_text, secret_sharing_scheme_ComboBox);

        HBox stego_method_box = new HBox(15.0);
        stego_method_box.setAlignment(Pos.CENTER);
        Label stego_method_text = new Label("Стеганографический алгоритм");
        stego_method_text.setFont(new Font(25));
        ObservableList<String> stego_method_list = FXCollections.observableArrayList("LSB", "KJB", "Гладкие блоки");
        ComboBox<String> stego_method_ComboBox = new ComboBox<String>(stego_method_list);
        stego_method_ComboBox.setValue("LSB");
        stego_method_ComboBox.setStyle("-fx-font: 25px \"\";");
        stego_method_box.getChildren().addAll(stego_method_text, stego_method_ComboBox);

        HBox selector_embedding_method = new HBox(15.0);
        selector_embedding_method.setAlignment(Pos.CENTER);
        Label embedding_method_text = new Label("Метод встраивания данных ");
        embedding_method_text.setFont(new Font(25));
        ObservableList<String> secret_embedding_method = FXCollections.observableArrayList("Случайные пиксели", "Случайные области");
        ComboBox<String> secret_embedding_method_ComboBox = new ComboBox<String>(secret_embedding_method);
        secret_embedding_method_ComboBox.setValue("Случайные пиксели");
        secret_embedding_method_ComboBox.setStyle("-fx-font: 25px \"\";");
        selector_embedding_method.getChildren().addAll(embedding_method_text, secret_embedding_method_ComboBox);

        Button next_stage = new Button("Далее");
        next_stage.setFont(new Font(25));
        Stage megaStego = new Stage();
        stego_method_ComboBox.setOnAction((final ActionEvent e) -> {
            if (Objects.equals(stego_method_ComboBox.getValue(), "KJB")) {
                secret_embedding_method_ComboBox.setValue("Случайные пиксели");
                secret_embedding_method_ComboBox.setDisable(true);
                secret_sharing_scheme_ComboBox.setDisable(false);

            } else if (Objects.equals(stego_method_ComboBox.getValue(), "Гладкие блоки")){
                secret_embedding_method_ComboBox.setDisable(true);
                secret_embedding_method_ComboBox.setValue("---");

                secret_sharing_scheme_ComboBox.setDisable(true);
                secret_sharing_scheme_ComboBox.setValue("Схема Шамира");
            } else {
                secret_embedding_method_ComboBox.setDisable(false);
                secret_sharing_scheme_ComboBox.setDisable(false);
                secret_embedding_method_ComboBox.setValue("Случайные пиксели");
            }
        });

        next_stage.setOnAction((final ActionEvent e) -> {
            String sharing_scheme_name = secret_sharing_scheme_ComboBox.getValue();
            String embedding_method = secret_embedding_method_ComboBox.getValue();
            String stego_method = stego_method_ComboBox.getValue();

            if (stego_method.equals("Гладкие блоки")) {
                try {
                    AMBTC_Stego.start_app(megaStego);
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }

            if (Objects.equals(sharing_scheme_name, "Схема Шамира")) {
                if (Objects.equals(embedding_method, "Случайные пиксели")) {
                    try {
                        Shamir_RP.start_app(megaStego, stego_method);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                } else if (Objects.equals(embedding_method, "Случайные области")) {
                    try {
                        Shamir_RA.start_app(megaStego);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                }
            } else if (Objects.equals(sharing_scheme_name, "Повтор")) {
                if (Objects.equals(embedding_method, "Случайные пиксели")) {
                    try {
                        Repeat_RP.start_app(megaStego, stego_method);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                } else if (Objects.equals(embedding_method, "Случайные области")) {
                    try {
                        Repeat_RA.start_app(megaStego);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                }
            } else if (Objects.equals(sharing_scheme_name, "Кодирование Рида-Соломона")) {
                if (Objects.equals(embedding_method, "Случайные пиксели")) {
                    try {
                        ReedSolo_RP.start_app(megaStego, stego_method);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                } else if (Objects.equals(embedding_method, "Случайные области")) {
                    try {
                        ReedSolo_RA.start_app(megaStego);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                }
            }
        });

        root.getChildren().addAll(selector_scheme, stego_method_box, selector_embedding_method, next_stage);
        Scene scene = new Scene(root, 900, 300);
        stage.setTitle("JPEG STEGO");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}