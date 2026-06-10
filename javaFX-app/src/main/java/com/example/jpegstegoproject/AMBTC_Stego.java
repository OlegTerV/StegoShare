package com.example.jpegstegoproject;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import tools.jackson.databind.ObjectMapper;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.*;
import java.util.stream.Collectors;

import static java.lang.Math.sqrt;

public class AMBTC_Stego extends Application {

    @Override
    public void start(Stage stage) throws IOException {

    }

    public static void start_app(Stage stage) throws IOException {
        VBox root = new VBox(15.0);
        root.setPadding(new Insets(30, 30, 30, 30));
        root.setAlignment(Pos.CENTER);

        Button open_embed_wind = new Button("Встроить секрет в контейнеры");
        open_embed_wind.setFont(new Font(25));
        Button open_wind_extracting_secret = new Button("Извлечь секрет");
        open_wind_extracting_secret.setFont(new Font(25));

        open_embed_wind.setOnAction((final ActionEvent e) -> {
            embed_wind();
        });

        open_wind_extracting_secret.setOnAction((final ActionEvent e) -> {
            wind_extracting_secret();
        });

//        // P - захардкожено в методе встраивания по Шамиру!!! 353
//        File folder_embedding_parts = new File("D:/data/lighthouse/n30/");
//        File[] listOfFiles_embedding_parts = folder_embedding_parts.listFiles();
//        //Integer[] n_parametres = new Integer[1045];
//        //Integer[] k_parametres = new Integer[1045];
//        Integer par_p_int = 353;
//        //Integer[] p_parametres = new Integer[1045];
//        Map<String, Integer> statistics = new TreeMap<String, Integer>();
//        Random seed = new Random (12345);
//        String secret_for_100 = "Mi06m17orBJC3312PB70ks_-)dSSS12G_1Gp1s&JC3heBGB6irG10ks_-)dSSSeG31et-rBJC3312PB7012m((GpGpB70ks_-)dSSSeks_re*/P*)21MPs&I_-hGpGp19pI12m((GpGpB70ks_-)dSSSeG31GoCP33-!&?P*GB6irG31IGBGB6irG10ks_-)dSSSeG31G2G(BBo1GoCP33-!&?P*GB10ks_-)dSSSeG316irG31IdSS_1Gp170ksCSSe33-!&?PG2G(BBo1GoCP33-!&?P*GpGC3p3Gp3131pC33p1Gp1hGpG9170ksC3312PB6irG3G31GoCP33-!&?P*1G31G2G_1Gp1Gp1hGpG9170ksC3312PB_-)dSJ19spM31IGBo_1Gp19spM31IGBo_1GppGC331pC33p1Gp1hG12GS12G_peP*)21MPsPB70hGp3Gp31IpG9170ksC3312PB_-)dSJ3312pGC31pC33p1Gp1hGpG9170ksC3312PB_-)d331p19p*C3312PB_-)dBJC331212PB_-)i06JG31IGC3333170ksC3312PB_-)dBJC331212PB_-)dI_12m((SJ19spM31IGBo_1GppGC331pe*/P*)21MPs&I_-hGpGpGC33331219p*ispM31IGBop*ispM_1GppG06JG31IGC33312PB70hGp3Gp31IGBo_I_-hGpGp19p_1GppGC331pC33((GpGpB70ks_-)dSSSeJ19spMi06peP*331219p*i06JG3I*-)dSJ19spMi06pei06JG3IC331212P12m((GpGpB70ksC331212P12m((GpGpB70ks_-)dSSSeJ19spMi06peP*)21MPs&I_-hGt-G31GoCP1Gp1hGppB70ks_-)dSSpGpB70kSeJ19spMi06peP*)pMi06p21MPs&I_-hGG9spMi06p19spm1MrBJC3312PB70ks_-)dSSS12G_1GetGpGp1-m17orBJC3312rPGod06pSSSeBIBodG9spMi06pSSSeBI12GS12_-)dSSS12G_1Gp1s&JC3heBGG_1Gp1s&BJC3312PI_17orBI12m((BBodG9spMi06pSSSeBI12GSSeBI12G_1Gp1s&I_1I12m((GpGpB70ks_7orBI12m((BBodG_1Gp17SJC3heBGB6irG10ks_-)dSSSe0ksC3312PB_-)dSJ19spMi06pGBGB6irG10ks_-)dSSSeG31eP*)21MPs&I_-hGt-re*/P*)21MPs&I_12m((GpB6irG10ks_-)dSSSeGG-hGs_re*/P*)21MPs_1Gp170ksCS&I_-hGpGpGp31IGBo_I_-70k";
//        String localSecret = secret_for_100.substring(0, 150);
//
//        //|M| = 1370
//        open_embed_wind_100_images.setOnAction((final ActionEvent e) -> {
//            int counter = 0;
//            File current_file = null;
//            for (int par_n = 2; par_n < 31; par_n++) {
//                for (int par_k = 1; par_k < par_n+1; par_k++) {
//                    for (int num = 0; num < 5; num++) {
//                        //n_parametres[counter] = par_n;
//                        //k_parametres[counter] = par_k;
//                        try {
//                            assert listOfFiles_embedding_parts != null;
//                            current_file = listOfFiles_embedding_parts[counter];
//                            System.out.println(current_file.getAbsolutePath());
//                            src_image_for_embed = convertRGBAtoRGB(ImageIO.read(current_file));
//                        } catch (IOException ex) {
//                            throw new RuntimeException(ex);
//                        }
//
//                        try (FileWriter writer = new FileWriter("LOGS.txt", true)) {
//                            // запись всей строки
//                            String text = "Image №:" + (counter);
//                            writer.write(text);
//                        } catch (IOException ex) {
//                            throw new RuntimeException(ex);
//                        }
//
//                        String par_p = embed_secret(localSecret, par_n, par_k, src_image_for_embed);
//                        //p_parametres[counter] = Integer.parseInt(par_p);
//
//                        String baseName = current_file.getName().substring(0, current_file.getName().lastIndexOf('.'));
//                        String newPath = "D:/Магистерская научная работа/tests fix S, P/SRP/orig/" + baseName+".png";
//                        File result_image_for_test = new File(newPath);
//                        try {
//                            ImageIO.write(src_image_for_embed, "png", result_image_for_test);
//                        } catch (IOException ex) {
//                            throw new RuntimeException(ex);
//                        }
//                        counter++;
//                    }
//                }
//            }
///*
//            for (File file : listOfFiles_embedding_parts) {
//                try {
//                    src_image_for_embed = convertRGBAtoRGB(ImageIO.read(file));
//                    int image_height = src_image_for_embed.getHeight();
//                    int image_width = src_image_for_embed.getWidth();
//                    n_parametres[counter] = seed.nextInt(image_width / 10 + 1 - 8) + 8;
//                    k_parametres[counter] = seed.nextInt(n_parametres[counter] + 1 - 1) + 1;
//                    String size = Integer.toString(image_width) + "x" + Integer.toString(image_height);
//                    int val_count = statistics.getOrDefault(size, 0) + 1;
//                    statistics.put(size, val_count);
//
//                } catch (IOException ex) {
//                    System.out.println(ex.getMessage());
//                }
//                counter++;
//            }
//
//            for (Map.Entry entry: statistics.entrySet()) {
//                System.out.println(entry);
//            }
//
//            counter = 0;
//            int image_size = 0;
//            String localSecret = "";
//            for (File file : listOfFiles_embedding_parts) {
//                try {
//                    src_image_for_embed = convertRGBAtoRGB(ImageIO.read(file));
//                    image_size = src_image_for_embed.getHeight() * src_image_for_embed.getWidth();
//                    if (image_size<=40000) {
//                        localSecret = secret_for_100.substring(0, 100);
//                    } else if (image_size<=160000) {
//                        localSecret = secret_for_100.substring(0, 125);
//                    } else if (image_size<=640000) {
//                        localSecret = secret_for_100.substring(0, 150);
//                    } else if (image_size<=1000000) {
//                        localSecret = secret_for_100.substring(0, 175);
//                    } else if (image_size<=2250000) {
//                        localSecret = secret_for_100.substring(0, 200);
//                    } else {
//                        localSecret = secret_for_100;
//                    }
//                    try(FileWriter writer = new FileWriter("LOGS.txt", true))
//                    {
//                        // запись всей строки
//                        String text = "Image №:"+(counter);
//                        writer.write(text);
//                    }
//
//                    String par_p = embed_secret(localSecret, n_parametres[counter], k_parametres[counter], src_image_for_embed);
//                    p_parametres[counter] = Integer.parseInt(par_p);
//
//                    String newPath = "C:/Users/wwwol/Desktop/results_images/"+file.getName();
//                    File result_image_for_test = new File (newPath);
//                    try {
//                        ImageIO.write(src_image_for_embed, "png", result_image_for_test);
//                    } catch (IOException ex) {
//                        throw new RuntimeException(ex);
//                    }
//
//                } catch (IOException ex) {
//                    try(FileWriter writer = new FileWriter("LOGS.txt", true))
//                    {
//                        // запись всей строки
//                        String text = "Image №:"+(counter) + " Status: Error: " + ex.getMessage() + "\n";
//                        text += "-------------------------------\n";
//                        writer.write(text);
//                    }
//                    catch(IOException ex1){
//                        System.out.println(ex1.getMessage());
//                    }
//                }
//                counter++;
//            }*/
//        });
//
//        //-----------------------------------------------------------------------------------------//
//        open_wind_extracting_parts_100_images.setOnAction((final ActionEvent e) -> {
//            File folder_extracting_parts = new File("D:/Магистерская научная работа/tests fix S, P/SRP/watermark");
//            File[] listOfFiles_extracting_parts = folder_extracting_parts.listFiles();
//            int counter = 0;
//            for (int par_n = 2; par_n < 31; par_n++) {
//                for (int par_k = 1; par_k < par_n + 1; par_k++) {
//                    for (int num = 0; num < 5; num++) {
//                        try {
//                            assert listOfFiles_extracting_parts != null;
//                            File current_file = listOfFiles_extracting_parts[counter];
//                            image_for_extracting = convertRGBAtoRGB(ImageIO.read(current_file));
//
//                            //image_for_extracting = convertRGBAtoRGB(ImageIO.read(file));
//                            String text = "Image №:" + (counter);
//
//                            try (FileWriter writer = new FileWriter("LOGS_EXTRACTION.txt", true)) {
//                                writer.write(text);
//                            } catch (IOException ex) {
//                                System.out.println(ex.getMessage());
//                            }
//                            String extracted_parts = extraction_of_shares(image_for_extracting, par_n, par_k, localSecret, par_p_int);
//
//
//                        } catch (IOException ex) {
//                            System.out.println(ex.getMessage());
//                        }
//                        counter++;
//                    }
//                }
//            }
//        });
//        //Image image1 = new Image(new FileInputStream("C:\\Users\\user\\Desktop\\x.jpg"));
        //root.getChildren().addAll(open_embed_wind, open_wind_extracting_parts, open_wind_restore_secret, open_embed_wind_100_images, open_wind_extracting_parts_100_images);
        root.getChildren().addAll(open_embed_wind, open_wind_extracting_secret);
        Scene scene = new Scene(root);
        stage.setTitle("AMBTC + Shamir");
        stage.setScene(scene);
        stage.show();
    }

    public static void embed_wind() {
        Stage embed_new_wind = new Stage();
        HashMap<BufferedImage, String> all_containers = new HashMap<>();
        ArrayList<BufferedImage> all_changed_containers = new ArrayList<BufferedImage>();
        ArrayList<String> all_changed_containers_extensions = new ArrayList<String>();

        VBox root = new VBox(15.0);
        root.setPadding(new Insets(10, 10, 10, 10));

        HBox secret_box = new HBox(15.0);
        secret_box.setAlignment(Pos.CENTER);
        Label labelSecret = new Label("Введите секрет: ");
        labelSecret.setFont(new Font(25));
        TextField textFieldSecret = new TextField();
        textFieldSecret.setFont(new Font(25));
        secret_box.getChildren().addAll(labelSecret, textFieldSecret);

        HBox parametres_box = new HBox(15.0);
        parametres_box.setAlignment(Pos.CENTER);

        HBox n_box = new HBox(15.0);
        n_box.setAlignment(Pos.CENTER);
        Label n_label = new Label("n: ");
        n_label.setFont(new Font(25));
        TextField parameter_n = new TextField();
        parameter_n.setFont(new Font(25));
        parameter_n.setPrefColumnCount(7);
        n_box.getChildren().addAll(n_label, parameter_n);

        HBox k_box = new HBox(15.0);
        k_box.setAlignment(Pos.CENTER);
        Label k_label = new Label("k: ");
        k_label.setFont(new Font(25));
        TextField parameter_k = new TextField();
        parameter_k.setFont(new Font(25));
        parameter_k.setPrefColumnCount(7);
        k_box.getChildren().addAll(k_label, parameter_k);

        parametres_box.getChildren().addAll(n_box, k_box);

        /*
        HBox par_r_box = new HBox(15.0);
        par_r_box.setAlignment(Pos.CENTER);
        Label par_r_label = new Label("Количество встраиваний одного бита: ");
        par_r_label.setFont(new Font(25));
        TextField par_r_textfield = new TextField();
        par_r_textfield.setFont(new Font(25));
        par_r_textfield.setPrefColumnCount(7);
        par_r_box.getChildren().addAll(par_r_label, par_r_textfield);
         */

        HBox chooseThreshold = new HBox(15.0);
        chooseThreshold.setAlignment(Pos.CENTER);
        Label thresholdLabel = new Label("Пороговое значение (для гладких блоков)");
        thresholdLabel.setFont(new Font(25));
        TextField parameter_T = new TextField();
        parameter_T.setFont(new Font(25));
        parameter_T.setPrefColumnCount(7);
        chooseThreshold.getChildren().addAll(thresholdLabel, parameter_T);

        HBox chooseImage = new HBox(15.0);
        chooseImage.setAlignment(Pos.CENTER);
        Button button_file_choose = new Button("Выбрать каталог с изображениями");
        button_file_choose.setFont(new Font(25));
        Label pathLabel = new Label("");
        pathLabel.setFont(new Font(25));
        chooseImage.getChildren().addAll(button_file_choose, pathLabel);

        HBox embedSecret = new HBox(15.0);
        embedSecret.setAlignment(Pos.CENTER);
        Button embedSecretButton = new Button("Встроить секрет");
        embedSecretButton.setFont(new Font(25));
        Label embeddingStatus = new Label("");
        embeddingStatus.setFont(new Font(25));
        embedSecret.getChildren().addAll(embedSecretButton, embeddingStatus);

        HBox fieldOrder = new HBox(15.0);
        fieldOrder.setAlignment(Pos.CENTER);
        Label fieldOrderLabel = new Label("");
        fieldOrderLabel.setFont(new Font(25));
        Label fieldOrderTextField = new Label("");
        fieldOrderTextField.setFont(new Font(25));
        fieldOrder.getChildren().addAll(fieldOrderLabel, fieldOrderTextField);

        /*
        HBox num_P = new HBox(15.0);
        num_P.setAlignment(Pos.CENTER);
        Label number_P = new Label("Число P:");
        number_P.setFont(new Font(25));
        Label generate_p = new Label("");
        generate_p.setFont(new Font(25));
        num_P.getChildren().addAll(number_P, generate_p);
        */

        HBox saveImage = new HBox(15.0);
        saveImage.setAlignment(Pos.CENTER);
        Button saveImageButton = new Button("Сохранить измененные изображения");
        saveImageButton.setFont(new Font(25));
        Label savingStatus = new Label("");
        savingStatus.setFont(new Font(25));
        saveImage.getChildren().addAll(saveImageButton, savingStatus);

        FileChooser fileChooser = new FileChooser();
        DirectoryChooser directorychooser = new DirectoryChooser();
        button_file_choose.setOnAction((final ActionEvent e) -> {
            /*
            File file = fileChooser.showOpenDialog(embed_new_wind);
            if (file != null) {
                try {
                    src_image_for_embed = convertRGBAtoRGB(ImageIO.read(file));

                    System.out.println("src_image_for_embed.getType()");
                    System.out.println(src_image_for_embed.getType());
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                pathLabel.setText(file.toURI().toString());
            }*/
            File selectedDirectory = directorychooser.showDialog(embed_new_wind);
            BufferedImage currentImage;
            if (selectedDirectory != null) {
                all_containers.clear();
                for (File currentFile : Objects.requireNonNull(selectedDirectory.listFiles())) {
                    try {
                        currentImage = convertRGBAtoRGB(ImageIO.read(currentFile));
                        shadesOfGrey(currentImage);
                        AMBTC(currentImage);
                        all_containers.put(currentImage, currentFile.getName().substring(currentFile.getName().lastIndexOf('.') + 1));
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                }
                /*
                try {
                    src_image_for_embed = convertRGBAtoRGB(ImageIO.read(file));

                    System.out.println("src_image_for_embed.getType()");
                    System.out.println(src_image_for_embed.getType());
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                */

                pathLabel.setText(selectedDirectory.toURI().toString());
            }
        });

        embedSecretButton.setOnAction((final ActionEvent e) -> {
            embeddingStatus.setText("Данные встраиваются...");
            String secret = textFieldSecret.getText();
            Integer par_n =  Integer.parseInt(parameter_n.getText());
            Integer par_k = Integer.parseInt(parameter_k.getText());
            Integer par_t = Integer.parseInt(parameter_T.getText());
            all_changed_containers.clear();
            all_changed_containers_extensions.clear();
            //Integer par_r = Integer.parseInt(par_r_textfield.getText());
            Task<Void> task = new Task<>() {
                protected Void call() throws Exception {
                    Triple embed_result = embed_secret(secret, par_n, par_k, par_t, all_containers);
                    all_changed_containers.addAll(embed_result.getImages());
                    all_changed_containers_extensions.addAll(embed_result.getExtensions());
                    //generate_p.setText(par_p);
                    Platform.runLater(() -> {
                        if (all_changed_containers.isEmpty()) {
                            embeddingStatus.setText("Не удалось встроить секрет");
                        } else {
                            embeddingStatus.setText("Данные успешно встроены");
                            fieldOrderLabel.setText("Порядок поля");
                            fieldOrderTextField.setText(embed_result.getNum().toString());
                        }
                    });
                    return null;
                }
            };

            new Thread(task).start();
        });

        saveImageButton.setOnAction((final ActionEvent e) -> {
            File selectedDirectory = directorychooser.showDialog(embed_new_wind);
            if (selectedDirectory != null) {
                String catalogName = selectedDirectory.toString().replace('\\', '/');
                File stegocontainer;
                for (int i = 0; i < all_changed_containers.size(); i++) {
                    stegocontainer = new File(catalogName +"/container_" + i + "." + all_changed_containers_extensions.get(i));

                    try {
                        ImageIO.write(all_changed_containers.get(i), all_changed_containers_extensions.get(i), stegocontainer);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }

                }

                System.out.println();
                System.out.println("Изображения сохранены");
            }
        });

        root.getChildren().addAll(secret_box, parametres_box, chooseThreshold, chooseImage, embedSecret, fieldOrder/*, num_P*/, saveImage);
        Scene scene = new Scene(root, 730, 470);
        embed_new_wind.setTitle("Data embedding");
        embed_new_wind.setScene(scene);
        embed_new_wind.show();
    }

    public static void wind_extracting_secret(){
        Stage new_wind_extracting_secret = new Stage();
        VBox root = new VBox(15.0);
        root.setPadding(new Insets(10, 10, 10, 10));
        ArrayList<BufferedImage> all_containers = new ArrayList<BufferedImage>();

        HBox chooseThreshold = new HBox(15.0);
        chooseThreshold.setAlignment(Pos.CENTER);
        Label thresholdLabel = new Label("Пороговое значение (для гладких блоков)");
        thresholdLabel.setFont(new Font(25));
        TextField parameter_T = new TextField();
        parameter_T.setFont(new Font(25));
        parameter_T.setPrefColumnCount(7);
        chooseThreshold.getChildren().addAll(thresholdLabel, parameter_T);

        HBox fieldOrder = new HBox(15.0);
        fieldOrder.setAlignment(Pos.CENTER);
        Label fieldOrderLabel = new Label("Порядок поля");
        fieldOrderLabel.setFont(new Font(25));
        TextField fieldOrderTextField = new TextField();
        fieldOrderTextField.setFont(new Font(25));
        fieldOrderTextField.setPrefColumnCount(7);
        fieldOrder.getChildren().addAll(fieldOrderLabel, fieldOrderTextField);

        HBox chooseDirectory = new HBox(15.0);
        chooseDirectory.setAlignment(Pos.CENTER);
        Button button_file_choose = new Button("Выбрать каталог с изображениями");
        button_file_choose.setFont(new Font(25));
        Label pathLabel = new Label("");
        pathLabel.setFont(new Font(25));
        chooseDirectory.getChildren().addAll(button_file_choose, pathLabel);

        HBox extract_secret = new HBox(15.0);
        extract_secret.setAlignment(Pos.CENTER);
        Button button_extract_secret = new Button("Извлечь секрет");
        button_extract_secret.setFont(new Font(25));
        extract_secret.getChildren().add(button_extract_secret);

        VBox recoveredSecret = new VBox(15.0);
        recoveredSecret.setAlignment(Pos.CENTER);
        Label recoveredSecret_label = new Label("Секрет");
        recoveredSecret_label.setFont(new Font(25));
        TextArea recoveredSecret_textarea = new TextArea();
        recoveredSecret_textarea.setFont(new Font(20));
        recoveredSecret_textarea.setWrapText(true);
        recoveredSecret.getChildren().addAll(recoveredSecret_label, recoveredSecret_textarea);

        DirectoryChooser directorychooser = new DirectoryChooser();
        button_file_choose.setOnAction((final ActionEvent e) -> {
            File selectedDirectory = directorychooser.showDialog(new_wind_extracting_secret);
            BufferedImage currentImage;
            if (selectedDirectory != null) {
                all_containers.clear();
                for (File currentFile : Objects.requireNonNull(selectedDirectory.listFiles())) {
                    try {
                        currentImage = convertRGBAtoRGB(ImageIO.read(currentFile));
                        //shadesOfGray(currentImage);
                        all_containers.add(currentImage);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                }
                pathLabel.setText(selectedDirectory.toURI().toString());
            }
        });

        button_extract_secret.setOnAction((final ActionEvent e) -> {
            Integer par_t = Integer.parseInt(parameter_T.getText());
            Integer par_fieldOrder = Integer.parseInt(fieldOrderTextField.getText());
            recoveredSecret_textarea.setText("Секрет восстанавливается...");
            Task<Void> task = new Task<>() {
                @Override
                protected Void call() throws Exception {
                    String extracted_secret = null;
                    try {
                        extracted_secret = extraction_of_secret(all_containers, par_t, par_fieldOrder);
                    } catch (IOException | InterruptedException ex) {
                        extracted_secret = "Что-то пошло не так";
                    }
                    String final_extracted_secret = extracted_secret;
                    Platform.runLater(() -> {
                        recoveredSecret_textarea.setText(final_extracted_secret);
                    });
                    return null;
                }
            };
            new Thread(task).start();
        });

        root.getChildren().addAll(chooseThreshold, fieldOrder, chooseDirectory, extract_secret, recoveredSecret);
        Scene scene = new Scene(root, 730, 560);
        new_wind_extracting_secret.setTitle("Data extraction");
        new_wind_extracting_secret.setScene(scene);
        new_wind_extracting_secret.show();
    }

    public static Triple embed_secret(String secret, Integer par_n, Integer par_k, Integer par_t, HashMap<BufferedImage, String> all_containers) {
        Triple result;

        String delta_p = GetDeltaP(par_n).toString();
        Integer par_p = FindingTheNearestPrimeInt(Integer.parseInt(delta_p));
        Integer par_p_binay_length = binary_form(par_p, par_p).length();

        Integer penultimate_element_of_the_field_binary_length = binary_form(Integer.parseInt(delta_p), Integer.parseInt(delta_p)).length();
        Random gpsch = new Random (12345);
        ArrayList<String> good_containers_extensions = new ArrayList<>();
        //!!! БЛОК ПОДГОТОВКИ ДАННЫХ !!!
        Charset windows_1251 = Charset.forName("Windows-1251");
        byte[] buffer = secret.getBytes(windows_1251);
        StringBuilder secret_binary = new StringBuilder("");
        for (int i =0; i< buffer.length; i++) { //секрет в бинарном виде
            secret_binary.append(binary_form(buffer[i] & 0xFF, 255));
        }

        while (secret_binary.length() % penultimate_element_of_the_field_binary_length != 0){
            secret_binary.append("0");
        }

        int length_of_secret_binary = secret_binary.length();
        String group_by_n_elements = "";
        StringBuilder secret_group_by_n = new StringBuilder(""); //секрет S = {s0, s1, s2, ...}, 0<=si<=15

        for (int i = 0; i < length_of_secret_binary; i+=penultimate_element_of_the_field_binary_length) {
            group_by_n_elements = secret_binary.substring(0, penultimate_element_of_the_field_binary_length);
            secret_binary = new StringBuilder(secret_binary.substring(penultimate_element_of_the_field_binary_length));
            secret_group_by_n.append(two_to_dec(group_by_n_elements, delta_p));
        }

        String zero_string = "0".repeat(delta_p.length());
        
        while((secret_group_by_n.length() / (delta_p.length())) % par_k != 0) { //чтобы |Si| делилось на k без остатка
            secret_group_by_n.append(zero_string);
        }

        Integer polynoms_count = secret_group_by_n.length() / delta_p.length() / par_k;
        //double data_V = 16 + 4 * 2 * polynoms_count;
        double data_V = 16 + polynoms_count * 2 * par_p_binay_length;
        double count_blocks = Math.ceil(data_V / 16.0);
        ArrayList<BufferedImage> good_containers = new ArrayList<>();
        ArrayList<BufferedImage> stego_containers = new ArrayList<>();
        ArrayList<String> stego_extensions = new ArrayList<>();
        for (Map.Entry<BufferedImage, String> current_image : all_containers.entrySet()) {
            if (getTriplets(current_image.getKey(), par_t).size() >= count_blocks) {
                good_containers.add(current_image.getKey());
                good_containers_extensions.add(current_image.getValue());
            }
        }
        if (good_containers.size() < par_n) {
            //TODO return message
            result = new Triple(0, good_containers, good_containers_extensions);
            return result;
        }

        Integer [][] polynoms = new Integer [polynoms_count][par_k];
        String current_coefficient = "";
        int coeffs_count = secret_group_by_n.length() / delta_p.length();
        for (int i = 0; i < coeffs_count; i += par_k) {
            for (int j = 0; j < par_k; j++) {
                current_coefficient = secret_group_by_n.substring(0, delta_p.length());
                secret_group_by_n = new StringBuilder(secret_group_by_n.substring(delta_p.length()));
                polynoms[i / par_k][j] = Integer.parseInt(current_coefficient) + 1;
            }
        }

        Integer [][] x_all = new Integer [polynoms_count][par_n];
        Integer [][] y_all = new Integer [polynoms_count][par_n];
        Integer[] x_row = new Integer[par_n];
        Integer[] y_row = new Integer[par_n];

        int y_current = 0;
        //boolean flag_y = true;
        //boolean flag_y_2 = false;
        for (int i =0; i < polynoms_count; i++) {
            //flag_y = true;
            //while (flag_y) {
                x_row = getRandomXs(par_n, gpsch, par_p);
                y_row = new Integer[par_n];
                //flag_y_2 = false;
                for (int j = 0; j< x_row.length; j++) {
                    y_current =0;
                    for (int h=par_k-1; h>=0; h--) {
                        y_current = (y_current + (polynoms[i][h] * powGalois(x_row[j], h, par_p)) % par_p) % par_p;
                    }

                    y_row[j] = y_current;
                    //if (y_current == 0) {
                    //    flag_y_2 = true;
                    //    break;
                    //}
                }

                //if (flag_y_2 == false) {
                //   flag_y = false;
                // }
                //(Arrays.toString(y_row));
            //}
            x_all[i] = x_row;
            y_all[i] = y_row;
        }
        //!!! КОНЕЦ БЛОКА ПОДГОТОВКИ ДАННЫХ !!!
        //System.out.println("Данные сформированы");


        //!!! БЛОК ФОРМИРОВАНИЯ ДОЛЕЙ !!!
        ArrayList<StringBuilder> allEmbeddedShares = new ArrayList<>();
        StringBuilder current_part = new StringBuilder();
        for (int col=0; col<par_n; col++) {
            current_part = new StringBuilder();
            for (int row=0; row<polynoms_count; row++) {
                current_part.append(binary_form(x_all[row][col], par_p));
                current_part.append(binary_form(y_all[row][col], par_p));
            }
            allEmbeddedShares.add(current_part);
        }
        //!!! КОНЕЦ БЛОКА ФОРМИРОВАНИЯ ДОЛЕЙ !!!


        //!!! БЛОК ВСТРАИВАНИЯ ДАННЫХ В ИЗОБАРЖЕНИЯ !!!
        BufferedImage current_image = null;
        ArrayList<Triplet> all_smooth_blocks = new ArrayList<>();
        StringBuilder length_data_binary = new StringBuilder();
        StringBuilder currentPart = new StringBuilder();
        Triplet zero_block;
        Triplet current_block;
        Color modifiedPixelColor;
        String debugging = "";
        for (int i =0; i < par_n; i++) {
            currentPart = allEmbeddedShares.get(i);
            current_image = good_containers.get(i);
            all_smooth_blocks = getTriplets(current_image, par_t);
            length_data_binary = binary_form(2 * polynoms_count * par_p_binay_length, 65535);
            zero_block = all_smooth_blocks.getFirst();
            for (int h=0; h<4; h++) { // в нулевой блок встраиваем длину данных в битах
                for (int k=0; k<4; k++) {
                    zero_block.Bin_Mat[h][k] = Character.getNumericValue(length_data_binary.charAt(h*4+k));
                }
            }
            all_smooth_blocks.set(0, zero_block);
            //!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!

            int index_current_block = 1;
            current_block = all_smooth_blocks.get(index_current_block);
            for (int j=0; j<currentPart.length(); j++) {
                current_block.Bin_Mat[(j / 4) % 4][j % 4] = Character.getNumericValue(currentPart.charAt(j));
                if ((j+1) % 16 == 0) {
                    index_current_block++;
                    current_block = all_smooth_blocks.get(index_current_block);
                }
            }

/*
            for (int j=1; j<count_blocks; j++){ //встраиваем все данные в битовые карты гладких блоков
                current_block = all_smooth_blocks.get(j);
                current_block.BM_Binary[0] = StringBuiderToArrayInteger(binary_form(x_all[(j-1) * 2][i] - 1, 15));
                current_block.BM_Binary[1] = StringBuiderToArrayInteger(binary_form(y_all[(j-1) * 2][i] - 1, 15));

                if (x_all.length - 1 >= ((j-1) * 2 + 1)) {
                    current_block.BM_Binary[2] = StringBuiderToArrayInteger(binary_form(x_all[(j-1) * 2 + 1][i] - 1, 15));
                    current_block.BM_Binary[3] = StringBuiderToArrayInteger(binary_form(y_all[(j-1) * 2 + 1][i] - 1, 15));
                }
                all_smooth_blocks.set(j, current_block);
            }*/
            System.out.println("Данные встроены в матрицы гладких блоков для "+i+" контейнера");
            for (int j =0; j < count_blocks; j++) {
                current_block = all_smooth_blocks.get(j);
                debugging = all_smooth_blocks.stream().map(String::valueOf).collect(Collectors.joining("\n"));
                for (int h = current_block.x_start; h< current_block.x_start+4; h++) {
                    for (int w = current_block.y_start; w< current_block.y_start+4; w++) {
                        //currentPixelColor = new Color(current_image.getRGB(w,h));
                        if (current_block.Bin_Mat[h - current_block.x_start][w - current_block.y_start] == 1) {
                            modifiedPixelColor = new Color((int) current_block.H, (int) current_block.H, (int) current_block.H);
                        } else {
                            modifiedPixelColor = new Color((int) current_block.L, (int) current_block.L, (int) current_block.L);
                        }
                        //Color new_color = new Color(current_block.h, g, new_b);
                        current_image.setRGB(w, h, modifiedPixelColor.getRGB());
                    }
                }
            }
            //System.out.println("Данные встроены в "+i+" контейнер");
            good_containers.set(i, current_image);
            stego_containers.add(current_image);
            stego_extensions.add(good_containers_extensions.get(i));
            //good_containers_extensions.add(current_image);
        }
        //!!! КОНЕЦ БЛОКА ВСТРАИВАНИЯ ДАННЫХ В ИЗОБАРЖЕНИЯ !!!
        result = new Triple(par_p, stego_containers, stego_extensions);
        return result;
    }

    public static StringBuilder crc_code(StringBuilder num) {
        num.append("00000000");
        String crc_poly = "100110001";
        while (num.length() >= crc_poly.length()) {
            String a = num.substring(0, 9);
            String reduced_num = num.substring(9);
            StringBuilder c = xor (a, crc_poly);

            num = new StringBuilder(c);
            num.append(reduced_num);
        }

        int count_bits = num.length();
        StringBuilder zeros = new StringBuilder();
        while (count_bits < 8){
            zeros.append("0");
            count_bits++;
        }

        StringBuilder result = new StringBuilder();
        result.append(zeros);
        result.append(num);

        return result;
    }

    public static StringBuilder xor(String a, String crc_poly){
        StringBuilder result = new StringBuilder();
        for (int i=0; i<a.length(); i++) {
            if (a.charAt(i) == crc_poly.charAt(i)){
                result.append("0");
            }
            else{
                result.append("1");
            }
        }

        Integer num_int = Integer.parseInt(result.toString());
        if (num_int != 0) {
            result = new StringBuilder(Integer.toString(num_int));
        }
        else result = new StringBuilder();

        return result;
    }

    public static StringBuilder binary_form(Integer one_part, Integer par_p){
        StringBuilder part_binary_form = new StringBuilder();
        int count_symb_par_p_binary_form = 0;

        while(par_p != 0){
            par_p /= 2;
            count_symb_par_p_binary_form++;
        }

        while (one_part != 0){
            part_binary_form.append(one_part % 2);
            one_part /=2;
        }

        if (part_binary_form.length() >= count_symb_par_p_binary_form) {
            part_binary_form.reverse();
            return part_binary_form;
        }
        while (part_binary_form.length() != count_symb_par_p_binary_form){
            part_binary_form.append("0");
        }
        part_binary_form.reverse();

        return part_binary_form;
    }

    public static String extraction_of_secret(ArrayList<BufferedImage> all_containers, Integer par_t, Integer par_p) throws IOException, InterruptedException {
        String delta_p_b = "1".repeat(binary_form(par_p, par_p).length() - 1);
        Integer par_p_binay_length = binary_form(par_p, par_p).length();
        Integer delta_p = two_to_dec(delta_p_b);
        Integer min_length = Integer.MAX_VALUE;
        StringBuilder min_current_lenth_binary;
        StringBuilder current_length_binary = new StringBuilder();
        ArrayList<Triplet> all_smooth_blocks = new ArrayList<>();
        Triplet zero_block;
        ArrayList<BufferedImage> good_containers = new ArrayList<>();

        for (BufferedImage file : all_containers) {//извлекаем наименьшую длину встроенных данных
            current_length_binary = new StringBuilder();
            all_smooth_blocks = getTriplets(file, par_t);
            if (all_smooth_blocks.size() < 2) {
                continue;
            }
            good_containers.add(file);
            zero_block = all_smooth_blocks.getFirst();

            for (int h=0; h<4; h++) {
                for (int w=0; w<4; w++) {
                    current_length_binary.append(zero_block.Bin_Mat[h][w]);
                }
            }
            if (two_to_dec(current_length_binary.toString()) < min_length) {
                min_length = two_to_dec(current_length_binary.toString());
                min_current_lenth_binary = current_length_binary;
            }
        }
        double polynoms_count = (double) min_length / par_p_binay_length / 2;
        double count_blocks = Math.ceil((double) min_length / 16);
        //if (count_blocks * 2 > polynoms_count) {
        //    polynoms_count++;
        //}
        int par_n = good_containers.size();
        ArrayList<StringBuilder> all_parts = new ArrayList<>();
        StringBuilder current_part;
        Integer [][] x_all = new Integer [(int) polynoms_count][par_n];
        Integer [][] y_all = new Integer [(int) polynoms_count][par_n];
        Integer[] x_row = new Integer[par_n];
        Integer[] y_row = new Integer[par_n];
        for (int file_index=0; file_index<good_containers.size(); file_index++) {
            all_smooth_blocks = getTriplets(good_containers.get(file_index), par_t);
            current_part = new StringBuilder();
            for (int i=0; i<count_blocks; i++) {
                current_part.append(Arrays.stream(all_smooth_blocks.get(i + 1).Bin_Mat[0]).map(String::valueOf).collect(Collectors.joining()));
                current_part.append(Arrays.stream(all_smooth_blocks.get(i + 1).Bin_Mat[1]).map(String::valueOf).collect(Collectors.joining()));
                current_part.append(Arrays.stream(all_smooth_blocks.get(i + 1).Bin_Mat[2]).map(String::valueOf).collect(Collectors.joining()));
                current_part.append(Arrays.stream(all_smooth_blocks.get(i + 1).Bin_Mat[3]).map(String::valueOf).collect(Collectors.joining()));
            }
            all_parts.add(current_part);
        }

        Integer current_part_length = 0;
        String substring;
        for (int col = 0; col < par_n; col++) {
            current_part = all_parts.get(col);
            current_part_length = current_part.length();
            for (int row = 0; row < (int) polynoms_count; row++) {
                substring = current_part.substring(0, binary_form(par_p, par_p).length());
                current_part = new StringBuilder(current_part.substring(binary_form(par_p, par_p).length()));
                x_all[row][col] = Integer.parseInt(two_to_dec(substring, par_p.toString()).toString());

                substring = current_part.substring(0, binary_form(par_p, par_p).length());
                current_part = new StringBuilder(current_part.substring(binary_form(par_p, par_p).length()));
                y_all[row][col] = Integer.parseInt(two_to_dec(substring, par_p.toString()).toString());
            }
        }

        /*
        for (int i = 0; i<(int) polynoms_count; i++) {
            for (int j = 0; j<par_n; j++) {
                x_all[i][j] ++;
                y_all[i][j] ++;
            }
        }*/

        ArrayList<Integer> SiDec = new ArrayList<>();  //получаем список S = {s0, s1, s2, ...}, 1<=si<=16
        for (int i = 0; i< (int) polynoms_count; i++) {
            SiDec.addAll(GetCoeffs(x_all[i], y_all[i], par_p).reversed());
        }

        StringBuilder secret_decoding_binary = new StringBuilder();
        for (int i = 0; i< SiDec.size(); i++) {
            secret_decoding_binary.append(binary_form(SiDec.get(i) - 1, delta_p));
        }

        Integer secret_decoding_binary_Length = secret_decoding_binary.length();
        StringBuilder currentSubstring = new StringBuilder();
        StringBuilder secretBytes = new StringBuilder();
        for (int i = 0; i< secret_decoding_binary_Length - (secret_decoding_binary_Length % 8); i+=8) {//строка секерта в байтах
            currentSubstring = new StringBuilder(secret_decoding_binary.substring(0, 8));
            secret_decoding_binary = new StringBuilder(secret_decoding_binary.substring(8));
            secretBytes.append(two_to_dec(currentSubstring.toString(), "255"));
        }
        Integer count_secret_bytes = secretBytes.length() / 3;
        Integer current_byte = 0;
        ByteBuffer buffer = ByteBuffer.allocate(count_secret_bytes);
        for (int i = 0; i < count_secret_bytes; i++) {
            current_byte = Integer.parseInt(secretBytes.substring(0, 3));
            secretBytes = new StringBuilder(secretBytes.substring(3));
            buffer.put(current_byte.byteValue());
        }
        buffer.flip();
        Charset windows_1251 = Charset.forName("windows-1251");
        CharBuffer secret_chars = windows_1251.decode(buffer);
        String result_secret = secret_chars.toString();

        return result_secret;
    }

    public static Integer two_to_dec(String num) {
        Integer result = 0;
        int power_two = 1;
        for (int i=num.length()-1; i>=0; i--) {
            result += power_two * Character.getNumericValue(num.charAt(i));
            power_two *= 2;
        }

        return result;
    }

    public static StringBuilder two_to_dec(String num, String reference) {
        Integer result = 0;
        int power_two = 1;
        for (int i=num.length()-1; i>=0; i--) {
            result += power_two * Character.getNumericValue(num.charAt(i));
            power_two *= 2;
        }

        StringBuilder result_string = new StringBuilder(result.toString());
        result_string.reverse();

        if (result_string.length() >= reference.length()) {
            result_string.reverse();
            return result_string;
        }
        while (result_string.length() != reference.length()) {
            result_string.append(0);
        }

        result_string.reverse();
        return result_string;
    }

    public static BufferedImage convertRGBAtoRGB(BufferedImage rgbaImage) {
        int width = rgbaImage.getWidth();
        int height = rgbaImage.getHeight();
        BufferedImage rgbImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = rgbImage.createGraphics();

        g.setColor(Color.WHITE);
        g.fillRect(0, 0, width, height);

        // Рисуем исходное изображение поверх фона
        g.drawImage(rgbaImage, 0, 0, null);
        g.dispose();

        return rgbImage;
    }

    public static void shadesOfGrey(BufferedImage img) {
        Color currentPixel;
        double y = 0.0;
        Color newColor;

        for (int h=0; h<img.getHeight(); h++) {
            for (int w=0; w<img.getWidth(); w++) {
                currentPixel = new Color(img.getRGB(w, h));
                y = 0.299 * currentPixel.getRed() + 0.587 * currentPixel.getGreen() + 0.114 * currentPixel.getBlue();
                newColor = new Color((int) y, (int) y, (int) y);
                img.setRGB(w, h, newColor.getRGB());
            }
        }

    }

    public static Integer[] getRandomXs(int count, Random gpsch, int par_p){
        ArrayList<Integer> all_nums = new ArrayList<>();
        for (int i=1; i<par_p; i++) {
            all_nums.add(i);
        }

        Integer[] result = new Integer[count];

        for (int i=all_nums.size()-1; i>0; i--){
            int rand_index = gpsch.nextInt(i+1);

            int temp = all_nums.get(i);
            all_nums.set(i, all_nums.get(rand_index));
            all_nums.set(rand_index, temp);
        }

        for (int i = 0; i < count; i++) {
            result[i] = all_nums.get(i);
        }
        return result;
    }

    public static int powGalois(int num, int pow, int filed){
        int result = 1;
        for (int i=0; i< pow; i ++) {
            result = (result * num) % filed;
        }

        return result;
    }

    public static ArrayList<Triplet> getTriplets(BufferedImage img, Integer par_t){
        ArrayList<Triplet> all_triplets = new ArrayList<Triplet>();
        int sum = 0;
        int color_val = 0;
        int x_start;
        int y_start;
        for (int i=0; i< img.getHeight() - (img.getHeight() % 4); i+=4) {//идет по картинке с шагом 4x4
            for (int j=0; j< img.getWidth() - (img.getWidth() % 4); j+=4) {
                sum = 0;
                color_val = 0;
                x_start = i;
                y_start = j;
                Integer[][] BM_Dec = new Integer [4][4];
                Integer[][] BM_Binary = new Integer [4][4];
                for (int h = i; h < i+4; h++) { //обрабатыает область 4x4
                    for (int w = j; w < j+4; w++) {
                        Color currentPixeColor = new Color(img.getRGB(w, h));
                        color_val = currentPixeColor.getGreen();
                        sum += color_val;
                        BM_Dec[h - i][w - j] = color_val;
                    }
                }
                double average_val = (double) sum / 16;
                int h_count = 0;
                int l_count = 0;
                int h_sum = 0;
                int l_sum = 0;

                for (int h = 0; h < 4; h++) {
                    for (int w = 0; w < 4; w++) {
                        if (BM_Dec[h][w] >= average_val) {
                            BM_Binary[h][w] = 1;
                            h_sum += BM_Dec[h][w];
                            h_count++;
                        }
                        else {
                            BM_Binary[h][w] = 0;
                            l_sum += BM_Dec[h][w];
                            l_count++;
                        }
                    }
                }

                double h_val = (double) h_sum /h_count;
                double l_val = (double) l_sum /l_count;
                Triplet block = new Triplet(h_val, l_val, x_start, y_start, BM_Binary, BM_Dec);
                if (h_val-l_val < par_t) {
                    all_triplets.add(block);
                }
            }
        }

        return all_triplets;
    }

    public static void AMBTC(BufferedImage img){
        ArrayList<Triplet> all_blocks = getTriplets(img, 255000);
        Triplet currentBlock;
        Color newColor;
        for (int i = 0; i<all_blocks.size(); i++) {
            currentBlock = all_blocks.get(i);

            for (int h=currentBlock.x_start; h<currentBlock.x_start+4; h++) {
                for (int w=currentBlock.y_start; w<currentBlock.y_start+4; w++) {
                    if (currentBlock.Bin_Mat[h-currentBlock.x_start][w-currentBlock.y_start] == 1) {
                        newColor = new Color((int)currentBlock.H, (int)currentBlock.H, (int)currentBlock.H);
                    }
                    else {
                        newColor = new Color((int)currentBlock.L, (int)currentBlock.L, (int)currentBlock.L);
                    }
                    img.setRGB(w, h, newColor.getRGB());
                }
            }
        }
    }

    public static Integer[] StringBuiderToArrayInteger(StringBuilder num){
        Integer[] result = new Integer[4];
        for (int i=0; i<num.length(); i++) {
            result[i] = Character.getNumericValue(num.charAt(i));
        }

        return result;
    }

    public static ArrayList<Integer> GetCoeffs(Integer[] x_row, Integer[] y_row, Integer field) throws IOException, InterruptedException {
        ArrayList<Integer> coeffs = new ArrayList<>();
        Request_AMBTC_DTO reqestObject = new Request_AMBTC_DTO(x_row, y_row, coeffs, field);
        StringWriter writer = new StringWriter();
        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(writer, reqestObject);
        String JSONData = writer.toString();
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .build();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://127.0.0.1:8000/lagrange"))
                .headers("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(JSONData))
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            return coeffs;
        }
        StringReader reader = new StringReader(response.body());
        Request_AMBTC_DTO requestObject = mapper.readValue(reader, Request_AMBTC_DTO.class);

        return requestObject.getCoeffs();
    }

    public static Integer FindingTheNearestPrimeInt(Integer val) {
        boolean flag = false;
        Integer result = val +1;
        if ((result==1)||(result==2)) {
            return result;
        }
        while (true) {
            if ((result % 2) == 0) {
                result++;
                continue;
            }
            for (int i=3; i<=sqrt(result); i+=2) {
                if (result % i ==0) {
                    result++;
                    flag = true;
                    break;
                }
            }
            if (flag) {
                flag=false;
                continue;
            }
            return result;
        }
    }

    public static Integer GetDeltaP(Integer val){
        Integer deltaP = two_to_dec("1".repeat(binary_form(val , val).length()));

        return deltaP;
    }

    public static void main(String[] args) {
        launch();
    }
}