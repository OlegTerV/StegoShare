package com.example.jpegstegoproject;

import javafx.application.Application;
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
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import tools.jackson.databind.ObjectMapper;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;

public class ReedSolo_RP extends Application {

    private static BufferedImage src_image_for_embed = new BufferedImage(512, 512, BufferedImage.TYPE_INT_RGB);

    private static File result_image = new File ("C:/Users/wwwol/Desktop/newImageJPEGSTEGO.png");

    private static BufferedImage image_for_extracting = new BufferedImage(512, 512, BufferedImage.TYPE_INT_RGB);

    public Integer[] simple_nums = new Integer[]{
            257, 263, 269, 271, 277, 281, 283, 293, 307, 311, 313, 317,
            331, 337, 347, 349, 353, 359, 367, 373, 379, 383, 389, 397,
            401, 409, 419, 421, 431, 433, 439, 443, 449, 457, 461, 463,
            467, 479, 487, 491, 499, 503, 509, 521, 523, 541, 547, 557,
            563, 569, 571, 577, 587, 593, 599, 601, 607, 613, 617, 619,
            631, 641, 643, 647, 653, 659, 661, 673, 677, 683, 691, 701,
            709, 719, 727, 733, 739, 743, 751, 757, 761, 769, 773, 787,
            797, 809, 811, 821, 823, 827, 829, 839, 853, 857, 859, 863,
            877, 881, 883, 887, 907, 911, 919, 929, 937, 941, 947, 953,
            967, 971, 977, 983, 991, 997, 1009, 1013, 1019, 1021, 1031,
            1033, 1039, 1049, 1051, 1061, 1063, 1069, 1087, 1091, 1093,
            1097, 1103, 1109, 1117, 1123, 1129, 1151, 1153, 1163, 1171,
            1181, 1187, 1193, 1201, 1213, 1217, 1223, 1229, 1231, 1237,
            1249, 1259, 1277, 1279, 1283, 1289, 1291, 1297, 1301, 1303,
            1307, 1319, 1321, 1327, 1361, 1367, 1373, 1381, 1399, 1409,
            1423, 1427, 1429, 1433, 1439, 1447, 1451, 1453, 1459, 1471,
            1481, 1483, 1487, 1489, 1493, 1499, 1511, 1523, 1531, 1543,
            1549, 1553, 1559, 1567, 1571, 1579, 1583, 1597, 1601, 1607,
            1609, 1613, 1619, 1621, 1627, 1637, 1657, 1663, 1667, 1669,
            1693, 1697, 1699, 1709, 1721, 1723, 1733, 1741, 1747, 1753,
            1759, 1777, 1783, 1787, 1789, 1801, 1811, 1823, 1831, 1847,
            1861, 1867, 1871, 1873, 1877, 1879, 1889, 1901, 1907, 1913,
            1931, 1933, 1949, 1951, 1973, 1979, 1987, 1993, 1997, 1999,
            2003, 2011, 2017, 2027, 2029, 2039, 2053, 2063, 2069, 2081,
            2083, 2087, 2089, 2099, 2111, 2113, 2129, 2131, 2137, 2141,
            2143, 2153, 2161, 2179, 2203, 2207, 2213, 2221, 2237, 2239,
            2243, 2251, 2267, 2269, 2273, 2281, 2287, 2293, 2297, 2309,
            2311, 2333, 2339, 2341, 2347, 2351, 2357, 2371, 2377, 2381,
            2383, 2389, 2393, 2399, 2411, 2417, 2423, 2437, 2441, 2447,
            2459, 2467, 2473, 2477, 2503, 2521, 2531, 2539, 2543, 2549,
            2551, 2557, 2579, 2591, 2593, 2609, 2617, 2621, 2633, 2647,
            2657, 2659, 2663, 2671, 2677, 2683, 2687, 2689, 2693, 2699,
            2707, 2711, 2713, 2719, 2729, 2731, 2741, 2749, 2753, 2767,
            2777, 2789, 2791, 2797, 2801, 2803, 2819, 2833, 2837, 2843,
            2851, 2857, 2861, 2879, 2887, 2897, 2903, 2909, 2917, 2927,
            2939, 2953, 2957, 2963, 2969, 2971, 2999, 3001, 3011, 3019,
            3023, 3037, 3041, 3049, 3061, 3067, 3079, 3083, 3089, 3109,
            3119, 3121, 3137, 3163, 3167, 3169, 3181, 3187, 3191, 3203,
            3209, 3217, 3221, 3229, 3251, 3253, 3257, 3259, 3271, 3299,
            3301, 3307, 3313, 3319, 3323, 3329, 3331, 3343, 3347, 3359,
            3361, 3371, 3373, 3389, 3391, 3407, 3413, 3433, 3449, 3457,
            3461, 3463, 3467, 3469, 3491, 3499, 3511, 3517, 3527, 3529,
            3533, 3539, 3541, 3547, 3557, 3559, 3571

    };

    @Override
    public void start(Stage stage) throws IOException {

    }

    public static void start_app(Stage stage, String stego_method) throws IOException {
        VBox root = new VBox(15.0);
        root.setPadding(new Insets(20, 0, 0, 0));
        root.setAlignment(Pos.CENTER);
        AtomicReference<String> fileExtension = new AtomicReference<>();

        Button open_embed_wind = new Button("Встроить секрет");
        open_embed_wind.setFont(new Font(25));
        Button open_wind_extracting_parts = new Button("Извлечь секрет");
        open_wind_extracting_parts.setFont(new Font(25));
        /*Button open_wind_restore_secret = new Button("Восстановить секрет");
        open_wind_restore_secret.setFont(new Font(25));*/
        Button open_embed_wind_100_images = new Button("Встроить секрет в пакет изображений");
        open_embed_wind_100_images.setFont(new Font(25));
        Button open_wind_extracting_parts_100_images = new Button("Извлечь доли из пакета изображений");
        open_wind_extracting_parts_100_images.setFont(new Font(25));

        open_embed_wind.setOnAction((final ActionEvent e) -> {
            embed_wind(stego_method);
        });

        open_wind_extracting_parts.setOnAction((final ActionEvent e) -> {
            wind_extracting_parts(stego_method);
        });
/*
        open_wind_restore_secret.setOnAction((final ActionEvent e) -> {
            wind_restore_secret();
        });*/

        File folder_embedding_parts = new File("D:/data/lighthouse/n30/");
        //File folder_embedding_parts = new File("C:/Users/wwwol/Desktop/Peppers_original 100/");
        Random files_emb_input = new Random(333);
        File[] listOfFiles_embedding_parts = Arrays.copyOfRange(Objects.requireNonNull(folder_embedding_parts.listFiles()), 0, 700);
        mixFiles(listOfFiles_embedding_parts, files_emb_input);
        //Integer[] n_parametres = new Integer[95];
        //Integer[] k_parametres = new Integer[listOfFiles_embedding_parts.length];
        //Integer[] p_parametres = new Integer[listOfFiles_embedding_parts.length];
        Map<String, Integer> statistics = new TreeMap<String, Integer>();
        Random seed = new Random (12345);
        String secret_for_100 = "Mi06m17orBJC3312PB70ks_-)dSSS12G_1Gp1s&JC3heBGB6irG10ks_-)dSSSeG31et-rBJC3312PB7012m((GpGpB70ks_-)dSSSeks_re*/P*)21MPs&I_-hGpGp19pI12m((GpGpB70ks_-)dSSSeG31GoCP33-!&?P*GB6irG31IGBGB6irG10ks_-)dSSSeG31G2G(BBo1GoCP33-!&?P*GB10ks_-)dSSSeG316irG31IdSS_1Gp170ksCSSe33-!&?PG2G(BBo1GoCP33-!&?P*GpGC3p3Gp3131pC33p1Gp1hGpG9170ksC3312PB6irG3G31GoCP33-!&?P*1G31G2G_1Gp1Gp1hGpG9170ksC3312PB_-)dSJ19spM31IGBo_1Gp19spM31IGBo_1GppGC331pC33p1Gp1hG12GS12G_peP*)21MPsPB70hGp3Gp31IpG9170ksC3312PB_-)dSJ3312pGC31pC33p1Gp1hGpG9170ksC3312PB_-)d331p19p*C3312PB_-)dBJC331212PB_-)i06JG31IGC3333170ksC3312PB_-)dBJC331212PB_-)dI_12m((SJ19spM31IGBo_1GppGC331pe*/P*)21MPs&I_-hGpGpGC33331219p*ispM31IGBop*ispM_1GppG06JG31IGC33312PB70hGp3Gp31IGBo_I_-hGpGp19p_1GppGC331pC33((GpGpB70ks_-)dSSSeJ19spMi06peP*331219p*i06JG3I*-)dSJ19spMi06pei06JG3IC331212P12m((GpGpB70ksC331212P12m((GpGpB70ks_-)dSSSeJ19spMi06peP*)21MPs&I_-hGt-G31GoCP1Gp1hGppB70ks_-)dSSpGpB70kSeJ19spMi06peP*)pMi06p21MPs&I_-hGG9spMi06p19spm1MrBJC3312PB70ks_-)dSSS12G_1GetGpGp1-m17orBJC3312rPGod06pSSSeBIBodG9spMi06pSSSeBI12GS12_-)dSSS12G_1Gp1s&JC3heBGG_1Gp1s&BJC3312PI_17orBI12m((BBodG9spMi06pSSSeBI12GSSeBI12G_1Gp1s&I_1I12m((GpGpB70ks_7orBI12m((BBodG_1Gp17SJC3heBGB6irG10ks_-)dSSSe0ksC3312PB_-)dSJ19spMi06pGBGB6irG10ks_-)dSSSeG31eP*)21MPs&I_-hGt-re*/P*)21MPs&I_12m((GpB6irG10ks_-)dSSSeGG-hGs_re*/P*)21MPs_1Gp170ksCS&I_-hGpGpGp31IGBo_I_-70k";
        String localSecret = secret_for_100.substring(0, 150);
        //|M| = 1370
        open_embed_wind_100_images.setOnAction((final ActionEvent e) -> {
            int counter = 0;
            File current_file = null;
            for (int par_n = 1; par_n < 11; par_n++) {
                for (int redundancy = 32; redundancy < 225; redundancy+=32) {
                    for (int num = 0; num < 10; num++) {
                        //n_parametres[counter] = par_n;
                        try {
                            assert listOfFiles_embedding_parts != null;
                            current_file = listOfFiles_embedding_parts[counter];
                            src_image_for_embed = convertRGBAtoRGB(ImageIO.read(current_file));
                            fileExtension.set(current_file.getName().substring(current_file.getName().lastIndexOf('.') + 1));
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }

                        try (FileWriter writer = new FileWriter("LOGS.txt", true)) {
                            // запись всей строки
                            String text = "Image №:" + (counter);
                            writer.write(text);
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }

                        //String par_p = embed_secret(localSecret, n_parametres[counter], k_parametres[counter], src_image_for_embed);
                        //p_parametres[counter] = Integer.parseInt(par_p);
                        try {
                            embed_secret(localSecret, par_n, src_image_for_embed, redundancy, stego_method, 16, 0.2);
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        } catch (InterruptedException ex) {
                            throw new RuntimeException(ex);
                        }

                        String baseName = current_file.getName().substring(0, current_file.getName().lastIndexOf('.'));
                        //String newPath = "D:/Магистерская научная работа/tests fix S, P/RS_RP/orig/" + baseName + ".png";
                        String newPath = "D:/Магистерская научная работа/tests fix S, P/RS_RP/orig/" + baseName + "." + fileExtension;
                        File result_image_for_test = new File(newPath);
                        try {
                            ImageIO.write(src_image_for_embed, String.valueOf(fileExtension), result_image_for_test);
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                        counter++;
                    }
                }
            }

/*
            for (File file : listOfFiles_embedding_parts) {
                try {
                    src_image_for_embed = convertRGBAtoRGB(ImageIO.read(file));
                    int image_height = src_image_for_embed.getHeight();
                    int image_width = src_image_for_embed.getWidth();
                    n_parametres[counter] = seed.nextInt(image_width / 10 + 1 - 12) + 12;
                    //k_parametres[counter] = seed.nextInt(n_parametres[counter] + 1 - 1) + 1;
                    String size = Integer.toString(image_width) + "x" + Integer.toString(image_height);
                    int val_count = statistics.getOrDefault(size, 0) + 1;
                    statistics.put(size, val_count);

                } catch (IOException ex) {
                    System.out.println(ex.getMessage());
                }
                counter++;
            }

            for (Map.Entry entry: statistics.entrySet()) {
                System.out.println(entry);
            }

            counter = 0;
            int image_size = 0;
            String localSecret = "";
            for (File file : listOfFiles_embedding_parts) {
                try {
                    src_image_for_embed = convertRGBAtoRGB(ImageIO.read(file));
                    image_size = src_image_for_embed.getHeight() * src_image_for_embed.getWidth();
                    if (image_size<=40000) {
                        localSecret = secret_for_100.substring(0, 300);
                    } else if (image_size<=160000) {
                        localSecret = secret_for_100.substring(0, 400);
                    } else if (image_size<=640000) {
                        localSecret = secret_for_100.substring(0, 500);
                    } else if (image_size<=1000000) {
                        localSecret = secret_for_100.substring(0, 600);
                    } else if (image_size<=1440000) {
                        localSecret = secret_for_100.substring(0, 700);
                    } else {
                        localSecret = secret_for_100;
                    }

                    try(FileWriter writer = new FileWriter("LOGS.txt", true))
                    {
                        // запись всей строки
                        String text = "Image №:"+(counter);
                        writer.write(text);
                    }

                    embed_secret(localSecret, n_parametres[counter], src_image_for_embed);
                    //p_parametres[counter] = Integer.parseInt(par_p);

                    String newPath = "C:/Users/wwwol/Desktop/results_images/"+file.getName();
                    File result_image_for_test = new File (newPath);
                    try {
                        ImageIO.write(src_image_for_embed, "png", result_image_for_test);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }

                } catch (IOException ex) {
                    try(FileWriter writer = new FileWriter("LOGS.txt", true))
                    {
                        // запись всей строки
                        String text = "Image №:"+(counter) + " Status: Error: " + ex.getMessage() + "\n";
                        text += "-------------------------------\n";
                        writer.write(text);
                    }
                    catch(IOException ex1){
                        System.out.println(ex1.getMessage());
                    }
                }
                counter++;
            }*/
        });

        //-----------------------------------------------------------------------------------------//
        open_wind_extracting_parts_100_images.setOnAction((final ActionEvent e) -> {
            File folder_extracting_parts = new File("D:/Магистерская научная работа/tests fix S, P/RS_RP/watermark");
            Random files_ext_input = new Random(333);
            File[] listOfFiles_extracting_parts = folder_extracting_parts.listFiles();
            assert listOfFiles_extracting_parts != null;
            mixFiles(listOfFiles_extracting_parts, files_ext_input);
            int counter = 0;
            for (int par_n = 1; par_n < 11; par_n++) {
                for (int redundancy = 32; redundancy < 225; redundancy+=32) {
                    for (int num = 0; num < 10; num++) {
                        try {
                            File current_file = listOfFiles_extracting_parts[counter];
                            image_for_extracting = convertRGBAtoRGB(ImageIO.read(current_file));
                            String text = "Image №:" + (counter);
                            try (OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream("LOGS_EXTRACTION.txt", true), "windows-1251");) {
                                writer.write(text);
                            } catch (IOException ex) {
                                System.out.println(ex.getMessage());
                            }

                            String extracted_parts = "";
                            try {
                                extracted_parts = extraction_of_shares(image_for_extracting, par_n, redundancy, stego_method, 16, 3);
                            } catch (IOException ex) {
                                extracted_parts ="";
                            } catch (InterruptedException ex) {
                                extracted_parts ="";
                            }

                            Double percentage_of_similarity = 0.0;
                            if (localSecret.length() >= extracted_parts.length()) {
                                for (int i = 0; i < extracted_parts.length(); i++) {
                                    if (localSecret.charAt(i) == extracted_parts.charAt(i)) {
                                        percentage_of_similarity++;
                                    }
                                }
                            } else {
                                for (int i = 0; i < localSecret.length(); i++) {
                                    if (localSecret.charAt(i) == extracted_parts.charAt(i)) {
                                        percentage_of_similarity++;
                                    }
                                }
                            }

                            percentage_of_similarity /= localSecret.length();
                            percentage_of_similarity *= 100;
                            try (OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream("LOGS_EXTRACTION.txt", true), "windows-1251");) {
                                writer.write("percentage_of_similarity: " + percentage_of_similarity.toString() + "\n" + "------------------------------------\n");
                            } catch (IOException ex) {
                                System.out.println(ex.getMessage());
                            }

                        } catch (IOException ex) {
                            System.out.println(ex.getMessage());
                        }
                        counter++;
                    }
                }
            }
        });
        //Image image1 = new Image(new FileInputStream("C:\\Users\\user\\Desktop\\x.jpg"));
        root.getChildren().addAll(open_embed_wind, open_wind_extracting_parts, open_embed_wind_100_images, open_wind_extracting_parts_100_images);
        Scene scene = new Scene(root, 370, 400);
        stage.setTitle("JPEG STEGO");
        stage.setScene(scene);
        stage.show();
    }

    public static void embed_wind(String stego_method) {
        Stage embed_new_wind = new Stage();
        AtomicReference<String> fileExtension = new AtomicReference<>();

        VBox root = new VBox(15.0);
        root.setPadding(new Insets(20, 0, 0, 0));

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
        Label n_label = new Label("Количество встраиваний секрета: ");
        n_label.setFont(new Font(25));
        TextField parameter_n = new TextField();
        parameter_n.setFont(new Font(25));
        parameter_n.setPrefColumnCount(7);
        n_box.getChildren().addAll(n_label, parameter_n);

        HBox redundancy_box = new HBox(15.0);
        redundancy_box.setAlignment(Pos.CENTER);
        Label redundancy_label = new Label("Кол-во избыточных байт: ");
        redundancy_label.setFont(new Font(25));
        TextField redundancy_TextField = new TextField();
        redundancy_TextField.setFont(new Font(25));
        redundancy_box.getChildren().addAll(redundancy_label, redundancy_TextField);

        //parametres_box.getChildren().addAll(n_box, k_box);
        parametres_box.getChildren().addAll(n_box, redundancy_box);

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

        HBox count_emb_box = new HBox(15.0);
        count_emb_box.setAlignment(Pos.CENTER);
        Label count_emb_label = new Label("Количество встраиваний одного бита: ");
        count_emb_label.setFont(new Font(25));
        TextField count_emb_textField = new TextField();
        count_emb_textField.setFont(new Font(25));
        count_emb_box.getChildren().addAll(count_emb_label, count_emb_textField);

        HBox par_q_box = new HBox(15.0);
        par_q_box.setAlignment(Pos.CENTER);
        Label par_q_label = new Label("Сила встраивания");
        par_q_label.setFont(new Font(25));
        TextField par_q_textField = new TextField();
        par_q_textField.setFont(new Font(25));
        par_q_box.getChildren().addAll(par_q_label, par_q_textField);

        HBox chooseImage = new HBox(15.0);
        chooseImage.setAlignment(Pos.CENTER);
        Button button_file_choose = new Button("Выбрать изображение");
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

     /*   HBox num_P = new HBox(15.0);
        num_P.setAlignment(Pos.CENTER);
        Label number_P = new Label("Число P:");
        number_P.setFont(new Font(25));
        Label generate_p = new Label("");
        generate_p.setFont(new Font(25));
        num_P.getChildren().addAll(number_P, generate_p);*/

        HBox status_box = new HBox(15.0);
        status_box.setAlignment(Pos.CENTER);
        Label status_header = new Label("Статус: ");
        status_header.setFont(new Font(25));
        Label status_text = new Label("=запустите процесс встраивания данных=");
        status_text.setFont(new Font(25));
        status_box.getChildren().addAll(status_header, status_text);

        HBox saveImage = new HBox(15.0);
        saveImage.setAlignment(Pos.CENTER);
        Button saveImageButton = new Button("Сохранить измененное изображение");
        saveImageButton.setFont(new Font(25));
        Label savingStatus = new Label("");
        savingStatus.setFont(new Font(25));
        saveImage.getChildren().addAll(saveImageButton, savingStatus);

        FileChooser fileChooser = new FileChooser();
        button_file_choose.setOnAction((final ActionEvent e) -> {
            File file = fileChooser.showOpenDialog(embed_new_wind);
            if (file != null) {
                try {
                    src_image_for_embed = convertRGBAtoRGB(ImageIO.read(file));
                    fileExtension.set(file.getName().substring(file.getName().lastIndexOf('.') + 1));
                    //System.out.println("src_image_for_embed.getType()");
                    //System.out.println(src_image_for_embed.getType());
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                pathLabel.setText(file.toURI().toString());
            }
        });
        embedSecretButton.setOnAction((final ActionEvent e) -> {
            String secret = textFieldSecret.getText();
            Integer par_n =  Integer.parseInt(parameter_n.getText());
            Integer redundancy_param = Integer.parseInt(redundancy_TextField.getText());
            Integer count_emb = 0;
            double par_q = 0;
            if (stego_method.equals("KJB")) {
                count_emb = Integer.parseInt(count_emb_textField.getText());
                par_q = Double.parseDouble(par_q_textField.getText());
            }
            //Integer par_r = Integer.parseInt(par_r_textfield.getText());

            try {
                String embedding_status = embed_secret(secret, par_n, src_image_for_embed, redundancy_param, stego_method, count_emb, par_q);
                status_text.setText(embedding_status);
                if (embedding_status.equals("OK"))
                    saveImageButton.setDisable(false);
                else
                    saveImageButton.setDisable(true);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            } catch (InterruptedException ex) {
                throw new RuntimeException(ex);
            }
            //generate_p.setText(par_p);
        });
        saveImageButton.setOnAction((final ActionEvent e) -> {
            result_image = new File("C:/Users/wwwol/Desktop/stego_container." + fileExtension);

            try {
                ImageIO.write(src_image_for_embed, String.valueOf(fileExtension), result_image);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            System.out.println();
            System.out.println("Изображение сохранено");
        });

        if (stego_method.equals("LSB"))
            root.getChildren().addAll(secret_box, parametres_box, chooseImage, embedSecret, status_box, saveImage);
        else
            root.getChildren().addAll(secret_box, parametres_box, count_emb_box, par_q_box, chooseImage, embedSecret, status_box, saveImage);
        Scene scene = new Scene(root, 570, 410);
        embed_new_wind.setTitle("JPEG STEGO");
        embed_new_wind.setScene(scene);
        embed_new_wind.show();
    }

    public static void wind_extracting_parts(String stego_method){
        Stage extracting_parts_new_wind = new Stage();
        VBox root = new VBox(15.0);
        root.setPadding(new Insets(20, 0, 0, 0));

        HBox total_number_of_participants = new HBox(15.0);
        total_number_of_participants.setAlignment(Pos.CENTER);
        Label count_participants_label = new Label("Количество встраиваний секрета: ");
        count_participants_label.setFont(new Font(25));
        TextField count_participants_textfield = new TextField();
        count_participants_textfield.setFont(new Font(25));
        total_number_of_participants.getChildren().addAll(count_participants_label, count_participants_textfield);

        HBox redundancy_box = new HBox(15.0);
        redundancy_box.setAlignment(Pos.CENTER);
        Label redundancy_label = new Label("Кол-во избыточных байт: ");
        redundancy_label.setFont(new Font(25));
        TextField redundancy_TextField = new TextField();
        redundancy_TextField.setFont(new Font(25));
        redundancy_box.getChildren().addAll(redundancy_label, redundancy_TextField);

        HBox count_emb_box = new HBox(15.0);
        count_emb_box.setAlignment(Pos.CENTER);
        Label count_emb_label = new Label("Количество встраиваний одного бита: ");
        count_emb_label.setFont(new Font(25));
        TextField count_emb_textField = new TextField();
        count_emb_textField.setFont(new Font(25));
        count_emb_box.getChildren().addAll(count_emb_label, count_emb_textField);

        HBox par_cross_box = new HBox(15.0);
        par_cross_box.setAlignment(Pos.CENTER);
        Label par_cross_label = new Label("Размер креста");
        par_cross_label.setFont(new Font(25));
        TextField par_cross_textField = new TextField();
        par_cross_textField.setFont(new Font(25));
        par_cross_box.getChildren().addAll(par_cross_label, par_cross_textField);

        /*
        HBox par_r_box_extracting_parts = new HBox(15.0);
        par_r_box_extracting_parts.setAlignment(Pos.CENTER);
        Label par_r_label_extracting_parts = new Label("Количество встраиваний одного бита: ");
        par_r_label_extracting_parts.setFont(new Font(25));
        TextField par_r_textfield_extracting_parts = new TextField();
        par_r_textfield_extracting_parts.setFont(new Font(25));
        par_r_textfield_extracting_parts.setPrefColumnCount(7);
        par_r_box_extracting_parts.getChildren().addAll(par_r_label_extracting_parts, par_r_textfield_extracting_parts);

        HBox cross_box = new HBox(15.0);
        cross_box.setAlignment(Pos.CENTER);
        Label cross_label = new Label("Размер креста: ");
        cross_label.setFont(new Font(25));
        TextField cross_textfield = new TextField();
        cross_textfield.setFont(new Font(25));
        cross_textfield.setPrefColumnCount(7);
        cross_box.getChildren().addAll(cross_label, cross_textfield);
        */
/*
        HBox par_p_box = new HBox(15.0);
        par_p_box.setAlignment(Pos.CENTER);
        Label par_p_label = new Label("Число P: ");
        par_p_label.setFont(new Font(25));
        TextField par_p_textfield = new TextField();
        par_p_textfield.setFont(new Font(25));
        par_p_textfield.setPrefColumnCount(7);
        par_p_box.getChildren().addAll(par_p_label, par_p_textfield);*/

        HBox chooseImage = new HBox(15.0);
        chooseImage.setAlignment(Pos.CENTER);
        Button button_file_choose = new Button("Выбрать изображение");
        button_file_choose.setFont(new Font(25));
        Label pathLabel = new Label("");
        pathLabel.setFont(new Font(25));
        chooseImage.getChildren().addAll(button_file_choose, pathLabel);

        HBox extract_parts = new HBox(15.0);
        extract_parts.setAlignment(Pos.CENTER);
        Button button_extract_parts = new Button("Извлечь секрет");
        button_extract_parts.setFont(new Font(25));
        extract_parts.getChildren().add(button_extract_parts);

        VBox parts = new VBox(15.0);
        parts.setAlignment(Pos.CENTER);
        Label parts_label = new Label("Секрет");
        parts_label.setFont(new Font(25));
        TextArea part_textarea = new TextArea();
        part_textarea.setFont(new Font(20));
        parts.getChildren().addAll(parts_label, part_textarea);

        FileChooser fileChooser = new FileChooser();
        button_file_choose.setOnAction((final ActionEvent e) -> {
            File file = fileChooser.showOpenDialog(extracting_parts_new_wind);
            if (file != null) {
                try {
                    image_for_extracting = convertRGBAtoRGB(ImageIO.read(file));
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                pathLabel.setText(file.toURI().toString());
            }
        });

        button_extract_parts.setOnAction((final ActionEvent e) -> {
            Integer par_n =  Integer.parseInt(count_participants_textfield.getText());
            Integer redundancy_param = Integer.parseInt(redundancy_TextField.getText());
            //Integer par_r =  Integer.parseInt(par_r_textfield_extracting_parts.getText());
            //Integer par_cr =  Integer.parseInt(cross_textfield.getText());
            //Integer par_p =  Integer.parseInt(par_p_textfield.getText());
            Integer par_p =  255;
            Integer par_cross = 0;
            Integer par_count_emb = 0;
            if (stego_method.equals("KJB")) {
                par_count_emb = Integer.parseInt(count_emb_textField.getText());
                par_cross = Integer.parseInt(par_cross_textField.getText());
            }

            String extracted_parts = null;
            try {
                extracted_parts = extraction_of_shares(image_for_extracting, par_n, redundancy_param, stego_method, par_count_emb, par_cross);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            } catch (InterruptedException ex) {
                throw new RuntimeException(ex);
            }
            part_textarea.setText(extracted_parts);
        });

        if (stego_method.equals("LSB"))
            root.getChildren().addAll(total_number_of_participants, redundancy_box, chooseImage, extract_parts, parts);
        else
            root.getChildren().addAll(total_number_of_participants, redundancy_box, count_emb_box, par_cross_box, chooseImage, extract_parts, parts);

        Scene scene = new Scene(root, 570, 460);
        extracting_parts_new_wind.setTitle("JPEG STEGO");
        extracting_parts_new_wind.setScene(scene);
        extracting_parts_new_wind.show();
    }

    public static void wind_restore_secret(String stego_method){
        Stage restore_secret_new_wind = new Stage();
        VBox root = new VBox(15.0);
        root.setPadding(new Insets(20, 0, 0, 0));

        HBox num_p = new HBox(15.0);
        num_p.setAlignment(Pos.CENTER);
        Label num_p_label = new Label("Введите число P: ");
        num_p_label.setFont(new Font(25));
        TextField nump_p_textfield = new TextField();
        nump_p_textfield.setFont(new Font(25));
        num_p.getChildren().addAll(num_p_label, nump_p_textfield);

        VBox input_parts = new VBox(15.0);
        input_parts.setAlignment(Pos.CENTER);
        Label input_parts_label = new Label("Введите доли: ");
        input_parts_label.setFont(new Font(25));
        TextArea input_parts_textarea = new TextArea();
        input_parts_textarea.setFont(new Font(20));
        input_parts_textarea.setPrefRowCount(5);
        input_parts.getChildren().addAll(input_parts_label, input_parts_textarea);

        HBox restore_secret = new HBox(15.0);
        restore_secret.setAlignment(Pos.CENTER);
        Button button_restore_secret = new Button("Восстановить секрет");
        button_restore_secret.setFont(new Font(25));
        restore_secret.getChildren().add(button_restore_secret);

        HBox restoring_secret = new HBox(15.0);
        restoring_secret.setAlignment(Pos.CENTER);
        Label restoring_secret_label = new Label("Восстановленный секрет: ");
        restoring_secret_label.setFont(new Font(25));
        TextField restoring_secret_textfield = new TextField();
        restoring_secret_textfield.setFont(new Font(25));
        restoring_secret.getChildren().addAll(restoring_secret_label, restoring_secret_textfield);

        button_restore_secret.setOnAction((final ActionEvent e) -> {
            Integer val_p =  Integer.parseInt(nump_p_textfield.getText());
            String parts = input_parts_textarea.getText();

            String recovered_secret = restore_secret_Shamir(parts, val_p);
            restoring_secret_textfield.setText(recovered_secret);
        });

        root.getChildren().addAll(num_p, input_parts, restore_secret, restoring_secret);
        Scene scene = new Scene(root, 570, 530);
        restore_secret_new_wind.setTitle("JPEG STEGO");
        restore_secret_new_wind.setScene(scene);
        restore_secret_new_wind.show();
    }

    Random seed_for_par_p = new Random (12345);

    public static String embed_secret(String secret, Integer par_n, BufferedImage img, Integer redundancy, String stego_method, Integer count_emb, double embedding_force) throws IOException, InterruptedException {
        //System.out.println("secret: "+ secret);
        //System.out.println("n: "+ par_n);
        //System.out.println("k: "+ par_k);
        //System.out.println("r: "+ par_r);
        //System.out.println("img: "+ img);
        Integer count_mod_pix = 0;
        //Random random_index_simple_num = new Random();
        //Integer par_p = simple_nums[seed_for_par_p.nextInt(simple_nums.length)];
        //System.out.println("par_p: "+ par_p);
        //Integer length_of_par_p = par_p.toString().length();
        //System.out.println(System.getProperty("file.encoding"));
        Charset windows_1251 = Charset.forName("Windows-1251");
        byte[] buffer = secret.getBytes(windows_1251);
        Integer[] buffer_int_array = byteToIntArr(buffer);

        Integer[] win_1251_chars = new Integer[buffer.length];

        Integer[][] parts = new Integer[par_n][buffer.length]; //столбец - один байт. Строка - одна доля
        Integer[] parts_of_a_single_fragment;

        /*
        for (int i=0; i<buffer.length; i++){
            win_1251_chars[i] = (buffer[i] & 0xFF);
            parts_of_a_single_fragment = ShamirShare(par_n, par_k, par_p, (buffer[i] & 0xFF));

            for (int j=0; j<par_n; j++){
                parts[j][i] = parts_of_a_single_fragment[j];
            }
        }*/

        /*фрагмент кода ниже (2 вложенных цикла) отвечает за встраивание долей в изображение*/
        StringBuilder one_part_binary = new StringBuilder();
        ArrayList<String> pixels_in_the_stripe = new ArrayList<>();
        Random seed = new Random(12345);
        String status_embedding = "OK";
        boolean embedding_flag = true;
        if (((redundancy * 8 + buffer_int_array.length * 8 + 16) > (img.getWidth() / par_n * img.getHeight())) & (stego_method.equals("LSB"))) {
            status_embedding = "Ошибка, переполнение";
            embedding_flag = false;
        }
        if (((redundancy * 8 + buffer_int_array.length * 8 + 16) * count_emb > (img.getWidth() / par_n * img.getHeight())) & (stego_method.equals("KJB"))) {
            status_embedding = "Ошибка, переполнение";
            embedding_flag = false;
        }
        if (embedding_flag) {
            //TODO(кидаем зарос на кодирвонаие и принимаем закодированный массив байтов)
            Integer[] result_of_coding = encodeAndDecodeBytes(redundancy, buffer_int_array, "coding");
            for (int j = 0; j < result_of_coding.length; j++) {
                //System.out.printf("binary_form(parts[i][j], par_p): %s \n", binary_form(parts[i][j], par_p));
                //one_part_binary.append(binary_form(i+1, par_p)); //!!!!!!!
                one_part_binary.append(binary_form(result_of_coding[j], 255)); //получаю гигантскую долю без CRC (элементы i-й строки из матрицы parts в двоичном виде, записанные друг за другом)
            }

            for (int i = 0; i < par_n; i++) {
                pixels_in_the_stripe = make_array(img, par_n, i, seed);
                //System.out.printf("buffer.length: %s \n", buffer.length);
                //System.out.printf("one_part_binary without crc_code: %s \n", one_part_binary);

                // String crc_part = crc_code(one_part_binary).toString();
                //System.out.printf("crc_part: %s \n", crc_part);

                //one_part_binary.append(crc_part); //добавили CRC-код в конец доли (8 бит)
                //one_part_binary.delete(one_part_binary.length()-16,one_part_binary.length()-8); //костыль
                //System.out.printf("one_part_binary: %s \n", one_part_binary);

                int length_of_the_part = one_part_binary.length();
                //System.out.printf("length_of_the_part: %s \n", length_of_the_part);

                StringBuilder length_of_the_part_binary = new StringBuilder(binary_form(length_of_the_part, 65535));
                //System.out.printf("length_of_the_part_binary: %s \n", length_of_the_part_binary);

                //if ((length_of_the_part_binary.length() + one_part_binary.length()) > pixels_in_the_stripe.size()) {
                //    status_embedding = "Ошибка, переполнение\n";
                //    break;
                //}

                if (stego_method.equals("LSB")) {
                    for (int bit = 0; bit < length_of_the_part_binary.length(); bit++) {
                        //for (int count_par_r=0; count_par_r<par_r; count_par_r++) {
                        int rand_pixel = seed.nextInt(pixels_in_the_stripe.size());
                        String coord_rand_pixel = pixels_in_the_stripe.get(rand_pixel);
                        pixels_in_the_stripe.remove(rand_pixel);

                        String[] x_y_cord_rand_pix = coord_rand_pixel.split(",");
                        int p = img.getRGB(Integer.parseInt(x_y_cord_rand_pix[0]), Integer.parseInt(x_y_cord_rand_pix[1]));
                        Color color = new Color(p);

                        int r = color.getRed();
                        int g = color.getGreen();
                        int b = color.getBlue();

                        int new_b = b;
                        if (Character.getNumericValue(length_of_the_part_binary.charAt(bit)) != (b % 2)) {
                            if (b % 2 == 0) {
                                new_b = b + 1;
                            } else {
                                new_b = b - 1;
                            }
                        }
                        Color new_color = new Color(r, g, new_b);

                        img.setRGB(Integer.parseInt(x_y_cord_rand_pix[0]), Integer.parseInt(x_y_cord_rand_pix[1]), new_color.getRGB());
                        count_mod_pix++;
                        //}
                    }
                } else {
                    for (int bit = 0; bit < length_of_the_part_binary.length(); bit++) {
                        for (int count_par_r = 0; count_par_r < count_emb; count_par_r++) {
                            int rand_pixel = seed.nextInt(pixels_in_the_stripe.size());
                            String coord_rand_pixel = pixels_in_the_stripe.get(rand_pixel);
                            pixels_in_the_stripe.remove(rand_pixel);

                            String[] x_y_cord_rand_pix = coord_rand_pixel.split(",");
                            int p = img.getRGB(Integer.parseInt(x_y_cord_rand_pix[0]), Integer.parseInt(x_y_cord_rand_pix[1]));
                            Color color = new Color(p);

                            int r = color.getRed();
                            int g = color.getGreen();
                            int b = color.getBlue();

                            double new_b = 0.0;
                            double l = 0.299 * r + 0.587 * g + 0.114 * b;
                            double q_const = embedding_force; //0.5

                            if (length_of_the_part_binary.charAt(bit) == '0') {
                                new_b = b + q_const * l;
                            } else new_b = b - q_const * l;

                            if (new_b > 255) {
                                new_b = 255;
                            } else if (new_b < 0) {
                                new_b = 0;
                            }
                            Color new_color = new Color(r, g, (int) new_b);

                            img.setRGB(Integer.parseInt(x_y_cord_rand_pix[0]), Integer.parseInt(x_y_cord_rand_pix[1]), new_color.getRGB());
                            count_mod_pix++;
                        }
                    }
                }

                /*блок встраивания бит в полосы изображения*/
                if (stego_method.equals("LSB")) {
                    for (int bit = 0; bit < one_part_binary.length(); bit++) {
                        //for (int count_par_r=0; count_par_r<par_r; count_par_r++) {
                        int rand_pixel = seed.nextInt(pixels_in_the_stripe.size());
                        String coord_rand_pixel = pixels_in_the_stripe.get(rand_pixel);
                        pixels_in_the_stripe.remove(rand_pixel);

                        String[] x_y_cord_rand_pix = coord_rand_pixel.split(",");
                        int p = img.getRGB(Integer.parseInt(x_y_cord_rand_pix[0]), Integer.parseInt(x_y_cord_rand_pix[1]));
                        Color color = new Color(p);

                        int r = color.getRed();
                        int g = color.getGreen();
                        int b = color.getBlue();

                        int new_b = b;
                        if (Character.getNumericValue(one_part_binary.charAt(bit)) != (b % 2)) {
                            if (b % 2 == 0) {
                                new_b = b + 1;
                            } else {
                                new_b = b - 1;
                            }
                        }

                        Color new_color = new Color(r, g, new_b);

                        img.setRGB(Integer.parseInt(x_y_cord_rand_pix[0]), Integer.parseInt(x_y_cord_rand_pix[1]), new_color.getRGB());
                        count_mod_pix++;
                        //System.out.printf("x_y_cord_rand_pix: %s \n", x_y_cord_rand_pix[0]);
                        //System.out.printf("x_y_cord_rand_pix: %s \n", x_y_cord_rand_pix[1]);
                        //System.out.printf("b: %s \n", b);
                        //System.out.printf("new_b: %s \n", new_b);
                        //}
                    }
                } else {
                    for (int bit = 0; bit < one_part_binary.length(); bit++) {
                        for (int count_par_r = 0; count_par_r < count_emb; count_par_r++) {
                            int rand_pixel = seed.nextInt(pixels_in_the_stripe.size());
                            String coord_rand_pixel = pixels_in_the_stripe.get(rand_pixel);
                            pixels_in_the_stripe.remove(rand_pixel);

                            String[] x_y_cord_rand_pix = coord_rand_pixel.split(",");
                            int p = img.getRGB(Integer.parseInt(x_y_cord_rand_pix[0]), Integer.parseInt(x_y_cord_rand_pix[1]));
                            Color color = new Color(p);

                            int r = color.getRed();
                            int g = color.getGreen();
                            int b = color.getBlue();

                            double new_b = 0.0;
                            double l = 0.299 * r + 0.587 * g + 0.114 * b;
                            double q_const = embedding_force; //0.5

                            if (one_part_binary.charAt(bit) == '0') {
                                new_b = b + q_const * l;
                            } else new_b = b - q_const * l;

                            if (new_b > 255) {
                                new_b = 255;
                            } else if (new_b < 0) {
                                new_b = 0;
                            }

                            Color new_color = new Color(r, g, (int) new_b);

                            img.setRGB(Integer.parseInt(x_y_cord_rand_pix[0]), Integer.parseInt(x_y_cord_rand_pix[1]), new_color.getRGB());
                            count_mod_pix++;
                        }
                        //System.out.printf("x_y_cord_rand_pix: %s \n", x_y_cord_rand_pix[0]);
                        //System.out.printf("x_y_cord_rand_pix: %s \n", x_y_cord_rand_pix[1]);
                        //System.out.printf("b: %s \n", b);
                        //System.out.printf("new_b: %s \n", new_b);
                        //}
                    }
                }
                /*конец блока встраивания бит в полосы изображения*/
            }
        }
        //System.out.println("Пиксели изменены");
        System.out.printf("Количество модифицированных пикселей: %s", count_mod_pix);
        Double percent = (double) (count_mod_pix*100/(img.getHeight() * img.getWidth()));
        Double percentage_of_redundancy = (double) (redundancy * 100 / secret.length());
        Double number_of_excess_bytes = (double) (count_mod_pix/8) / secret.length() * 100;

        Double rawMessageRatio = (double) (secret.length()*8*100/(img.getHeight() * img.getWidth()));
        try(FileWriter writer = new FileWriter("LOGS.txt", true))
        {
            String text = ", status: " + status_embedding + "; size: " + img.getWidth() + "x" + img.getHeight() + "; " + "n: " + par_n + ", k: ---" + ", p: ---, " + "размер секрета: " + secret.length() + "\n";
            // запись всей строки
            if (status_embedding == "OK") {
                text += "Percentage of redundancy RS: " + percentage_of_redundancy + " l" + secret.length() + " r" + percent + " rawMessageRatio" + rawMessageRatio + "\n";
                text += "number_of_excess_bytes:" + number_of_excess_bytes+ "\n";
                text += "Процент измененных пикселей: " + percent + "\n" + "-------------------------------\n";
            }
            else {
                text += "Percentage of redundancy RS: 0.0" + " l0" + " r0" + " rawMessageRatio0" + "\n";
                text += "number_of_excess_bytes:0.0\n";
            }
            writer.write(text);
            //writer.flush();
        }
        catch(IOException ex){

            System.out.println(ex.getMessage());
        }
        return status_embedding;
    }

    public static ArrayList<String> make_array(BufferedImage img, Integer par_n, Integer current_stripe, Random seed){
        ArrayList<String> pixels_in_the_strip = new ArrayList<>();
        int lower_bound = current_stripe * (img.getWidth() / par_n);
        int upper_bound = (current_stripe + 1) * (img.getWidth() / par_n);
        StringBuilder current = new StringBuilder();
        for (int i=0; i<img.getHeight(); i++) {
            for (int j=lower_bound; j<upper_bound; j++) {
                current.append(j);
                current.append(",");
                current.append(i);

                pixels_in_the_strip.add(current.toString());

                current = new StringBuilder();
            }
        }

        for (int i=pixels_in_the_strip.size()-1; i>0; i--){
            int rand_index = seed.nextInt(i+1);
            Collections.swap(pixels_in_the_strip, i, rand_index);
        }

        return pixels_in_the_strip;
    }

    public Integer[] ShamirShare(Integer par_n, Integer par_k, Integer par_p, Integer secret_symbol) {
        Integer[] parts = new Integer[par_n];
        Integer[] rand_coefficients = new Integer[par_k-1];

        Random random = new Random();
        for (int i=1; i<par_k-1; i++) {
            rand_coefficients[i] = random.nextInt(par_p);
            //System.out.println("rand_coefficients[i]: " + rand_coefficients[i]);
        }
        //System.out.println("---------------------------");
        int pow_x = 0;

        for (int i=0; i<par_n; i++) {
            parts[i] = secret_symbol;
            for (int j=1; j<par_k-1; j++){
                /*pow_x = 1;
                for (int h = 0 ; h <j + 1 ; h++) {
                    pow_x *= i+1;
                }
                pow_x%=par_p;*/
                parts[i] =  ((parts[i] + ((rand_coefficients[j] * ((int)Math.pow(i+1, j) % par_p)) % par_p)) % par_p);
            }
        }

        return parts;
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

        while (part_binary_form.length() != count_symb_par_p_binary_form){
            part_binary_form.append("0");
        }
        part_binary_form.reverse();

        return part_binary_form;
    }

    public static String extraction_of_shares(BufferedImage img, Integer par_n, Integer redundancy, String stego_method, Integer count_emb, Integer cross) throws IOException, InterruptedException {
        String result = "";
        ArrayList<StringBuilder> parts = new ArrayList<>();
        ArrayList<StringBuilder> lengths_of_parts = new ArrayList<>();
        Integer par_p = 255;
        Random seed = new Random (12345);
        ArrayList<String> pixels_in_the_stripe = new ArrayList<>();


        Integer par_p_copy = par_p-1;
        String par_p_string = Integer.toString(par_p-1);
        Integer count_bits = 0;
        while (par_p_copy != 0) {
            par_p_copy /= 2;
            count_bits++;
        }
        //pixels_in_the_stripe = make_array(img, 1, 0, seed);
        Integer count_true_crc = 0;
        for (int i=0; i<par_n; i++) {
            pixels_in_the_stripe = make_array(img, par_n, i, seed);

            if ((16 > (img.getWidth() / par_n * img.getHeight() - 1)) && (stego_method.equals("LSB"))) {
                result += "break part";
                result += "\n";
                continue;
            }

            if ((16 * count_emb > (img.getWidth() / par_n * img.getHeight() - 1)) && (stego_method.equals("KJB"))) {
                result += "break part";
                result += "\n";
                continue;
            }

            StringBuilder length_of_the_part_binary = new StringBuilder();
            if (stego_method.equals("LSB")) {
                for (int j = 0; j < 16; j++) {
                /*double sum = 0;
                for (int h=0; h<par_r; h++) {
                    int rand_pixel = seed.nextInt(pixels_in_the_stripe.size());
                    String coord_rand_pixel = pixels_in_the_stripe.get(rand_pixel);
                    pixels_in_the_stripe.remove(rand_pixel);

                    String[] x_y_cord_rand_pix = coord_rand_pixel.split(",");
                    sum += getB(img, Integer.parseInt(x_y_cord_rand_pix[0]), Integer.parseInt(x_y_cord_rand_pix[1]), par_cr);
                }
                if (sum/par_r > 0) {
                    length_of_the_part_binary.append(0);
                }
                else length_of_the_part_binary.append(1);*/
                    int rand_pixel = seed.nextInt(pixels_in_the_stripe.size());
                    String coord_rand_pixel = pixels_in_the_stripe.get(rand_pixel);
                    pixels_in_the_stripe.remove(rand_pixel);

                    String[] x_y_cord_rand_pix = coord_rand_pixel.split(",");

                    int pixel_b = img.getRGB(Integer.parseInt(x_y_cord_rand_pix[0]), Integer.parseInt(x_y_cord_rand_pix[1]));
                    Color pixel_color = new Color(pixel_b, true);
                    int pixel_color_b = pixel_color.getBlue();
                    if (pixel_color_b % 2 == 0) {
                        length_of_the_part_binary.append(0);
                    } else {
                        length_of_the_part_binary.append(1);
                    }
                }
            } else {
                for (int j = 0; j < 16; j++) {
                /*double sum = 0;
                for (int h=0; h<par_r; h++) {
                    int rand_pixel = seed.nextInt(pixels_in_the_stripe.size());
                    String coord_rand_pixel = pixels_in_the_stripe.get(rand_pixel);
                    pixels_in_the_stripe.remove(rand_pixel);

                    String[] x_y_cord_rand_pix = coord_rand_pixel.split(",");
                    sum += getB(img, Integer.parseInt(x_y_cord_rand_pix[0]), Integer.parseInt(x_y_cord_rand_pix[1]), par_cr);
                }
                if (sum/par_r > 0) {
                    length_of_the_part_binary.append(0);
                }
                else length_of_the_part_binary.append(1);*/
                    double sum = 0.0;
                    for (int h = 0; h < count_emb; h++) {
                        int rand_pixel = seed.nextInt(pixels_in_the_stripe.size());
                        String coord_rand_pixel = pixels_in_the_stripe.get(rand_pixel);
                        pixels_in_the_stripe.remove(rand_pixel);

                        String[] x_y_cord_rand_pix = coord_rand_pixel.split(",");
                        sum += getB(img, Integer.parseInt(x_y_cord_rand_pix[0]), Integer.parseInt(x_y_cord_rand_pix[1]), cross);
                    }
                    if (sum / count_emb > 0) {
                        length_of_the_part_binary.append(0);
                    } else length_of_the_part_binary.append(1);
                }
            }
            Integer length_of_the_part = 0;
            //System.out.printf("extract: length_of_the_part BINARY: %s \n", length_of_the_part_binary.toString());

            length_of_the_part = two_to_dec(length_of_the_part_binary.toString());
            lengths_of_parts.add(length_of_the_part_binary);

            //System.out.printf("extract: length_of_the_part: %s \n", length_of_the_part);
            if (((length_of_the_part + 16) > (img.getWidth() / par_n * img.getHeight() - 1)) && (stego_method.equals("LSB"))) {
                result += "break part";
                result += "\n";
                continue;
            }

            if (((length_of_the_part + 16) * count_emb > (img.getWidth() / par_n * img.getHeight() - 1)) && (stego_method.equals("KJB"))) {
                result += "break part";
                result += "\n";
                continue;
            }

            StringBuilder part_binary = new StringBuilder();
            if (stego_method.equals("LSB")) {
                for (int j = 0; j < length_of_the_part; j++) {
                /*double sum = 0;
                for (int h=0; h<par_r; h++) {
                    int rand_pixel = seed.nextInt(pixels_in_the_stripe.size());
                    String coord_rand_pixel = pixels_in_the_stripe.get(rand_pixel);
                    pixels_in_the_stripe.remove(rand_pixel);

                    String[] x_y_cord_rand_pix = coord_rand_pixel.split(",");
                    sum += getB(img, Integer.parseInt(x_y_cord_rand_pix[0]), Integer.parseInt(x_y_cord_rand_pix[1]), par_cr);
                }
                if (sum/par_r > 0) {
                    part_binary.append(0);
                }
                else part_binary.append(1);*/
                    int rand_pixel = seed.nextInt(pixels_in_the_stripe.size());
                    String coord_rand_pixel = pixels_in_the_stripe.get(rand_pixel);
                    pixels_in_the_stripe.remove(rand_pixel);

                    String[] x_y_cord_rand_pix = coord_rand_pixel.split(",");

                    int pixel_b = img.getRGB(Integer.parseInt(x_y_cord_rand_pix[0]), Integer.parseInt(x_y_cord_rand_pix[1]));
                    Color pixel_color = new Color(pixel_b, true);
                    int pixel_color_b = pixel_color.getBlue();
                    if (pixel_color_b % 2 == 0) {
                        part_binary.append(0);
                    } else {
                        part_binary.append(1);
                    }
                }
            } else {
                for (int j = 0; j < length_of_the_part; j++) {
                /*double sum = 0;
                for (int h=0; h<par_r; h++) {
                    int rand_pixel = seed.nextInt(pixels_in_the_stripe.size());
                    String coord_rand_pixel = pixels_in_the_stripe.get(rand_pixel);
                    pixels_in_the_stripe.remove(rand_pixel);

                    String[] x_y_cord_rand_pix = coord_rand_pixel.split(",");
                    sum += getB(img, Integer.parseInt(x_y_cord_rand_pix[0]), Integer.parseInt(x_y_cord_rand_pix[1]), par_cr);
                }
                if (sum/par_r > 0) {
                    part_binary.append(0);
                }
                else part_binary.append(1);*/
                    double sum = 0.0;
                    for (int h = 0; h < count_emb; h++) {
                        int rand_pixel = seed.nextInt(pixels_in_the_stripe.size());
                        String coord_rand_pixel = pixels_in_the_stripe.get(rand_pixel);
                        pixels_in_the_stripe.remove(rand_pixel);

                        String[] x_y_cord_rand_pix = coord_rand_pixel.split(",");
                        sum += getB(img, Integer.parseInt(x_y_cord_rand_pix[0]), Integer.parseInt(x_y_cord_rand_pix[1]), cross);
                    }
                    if (sum / count_emb > 0) {
                        part_binary.append(0);
                    } else part_binary.append(1);
                }
            }
            //System.out.printf("part_binary with CRC: %s \n", part_binary);

            /*
            if (part_binary.length() < 8) {
                continue;
            }*/
            if (part_binary.length() % count_bits != 0 ) {
                continue;
            }
/*
            String read_crc_code = part_binary.substring(part_binary.length() - 8);
            part_binary = new StringBuilder(part_binary.substring(0, part_binary.length() - 8));
            String new_crc_code = crc_code(part_binary).toString();
            part_binary = new StringBuilder(part_binary.substring(0, part_binary.length() - 8));

            Boolean flag_crc = false;
            if (Objects.equals(read_crc_code, new_crc_code)) {
                flag_crc = true;
                count_true_crc++;
            }*/

            parts.add(part_binary);


            //StringBuilder current_part = new StringBuilder(String.valueOf(two_to_dec(String.valueOf(part_binary))));
            //String part_of_the_share_binary = "";
            //String part_of_the_share = "";
            //Integer count_sym_of_the_secret=part_binary.length();
            //System.out.printf("part_binary.length(): %s \n", part_binary.length());
            //System.out.printf("part_binary: %s \n", part_binary);
            //System.out.printf("count_bits: %s \n", count_bits);
            //System.out.printf("count_sym_of_the_secret: %s \n", count_sym_of_the_secret);

/*
            for (int j=0; j<count_sym_of_the_secret; j+=count_bits) {
                //System.out.printf("part_binary.length(): %s \n", part_binary.length());
                //System.out.printf("part_binary: %s \n", part_binary);

                part_of_the_share_binary = part_binary.substring(0, count_bits);
                part_binary = new StringBuilder(part_binary.substring(count_bits));

                part_of_the_share = two_to_dec(part_of_the_share_binary).toString();

                while (part_of_the_share.length() < par_p_string.length()) {
                    part_of_the_share = "0" + part_of_the_share;
                }
                current_part.append(part_of_the_share);*/
                /*
                if (part_of_the_share.length() == 3) {
                    current_part.append(part_of_the_share);
                }
                else if (part_of_the_share.length() == 2) {
                    current_part.append("0");
                    current_part.append(part_of_the_share);
                }
                else {
                    current_part.append("00");
                    current_part.append(part_of_the_share);
                }
                */
            //  System.out.printf("j: %s \n", j);

            //}
            //current_part.append(" // ");
            //current_part.append(flag_crc);
            //parts.add(current_part);
        }

        String flag_extraction_of_shares = "OK";
        String text = "";
        if (parts.isEmpty()) {
            result += "Не удалось извлечь копии. Невозможно восстановить секрет.";
            result += "\n";

            flag_extraction_of_shares="Error";
            text ="; size: " + img.getWidth() + "x" + img.getHeight() + "; " + "n: " + par_n + "\n";
            //text += "h0 n^0\n";
            try(OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream("LOGS_EXTRACTION.txt", true), "windows-1251");)
            {
                //text += "h" + count_true_crc + " n^" + par_n + "\n";
                //text += "-------------------------------\n";
                writer.write(text);
                //writer.flush();
            }
            catch(IOException ex){
                System.out.println(ex.getMessage());
            }

            return result;
        }
        /*
        StringBuilder calculated_length_binary = new StringBuilder();
        for (int i=0; i<16; i++) {
            int count_ones = 0;
            int count_zeros = 0;
            for  (int j=0; j<lengths_of_parts.size(); j++) {
                if (lengths_of_parts.get(j).charAt(i) == '0') {
                    count_zeros++;
                }
                else {
                    count_ones++;
                }
            }
            if (count_zeros >= count_ones) {
                calculated_length_binary.append("0");
            }
            else {
                calculated_length_binary.append("1");
            }
        }
        Integer calculated_length = two_to_dec(calculated_length_binary.toString()) - 8;
        //System.out.printf("!!!!!!!!!!!!AAAAAAAAAAAAAAAA!!!!!!!!!!!!!: %s \n", calculated_length);
        */

        ///БЛОК ДЕКОДИРОВАНИЯ КОПИЙ СЕКРЕТА
        ArrayList<StringBuilder> decoding_parts = new ArrayList<>();

        for (int i=0; i<parts.size(); i++) {
            StringBuilder part_dec = new StringBuilder();
            StringBuilder current_part = parts.get(i);
            String current_part_substring = "";
            Integer current_part_lentgh = current_part.length();

            for (int j=0; j<current_part_lentgh; j+=8) {
                current_part_substring = current_part.substring(0, 8);
                current_part = new StringBuilder(current_part.substring(8));

                String current_part_substring_dec = two_to_dec(current_part_substring).toString();

                while (current_part_substring_dec.length() < 3) {
                    current_part_substring_dec = "0" + current_part_substring_dec;
                }
                part_dec.append(current_part_substring_dec);
            }

            Integer part_dec_length = part_dec.length();
            ArrayList<Integer> part_buffer = new ArrayList<>();
            for (int j=0; j<part_dec_length; j+=3) {
                Integer symb = Integer.parseInt(part_dec.substring(0, 3));
                part_dec = new StringBuilder(part_dec.substring(3));
                part_buffer.add(symb);
            }
            Integer[] part_buffer_array = new Integer[part_buffer.size()];
            part_buffer_array = part_buffer.toArray(part_buffer_array);

            Integer[] decoding_current_part_without_coding_bytes = encodeAndDecodeBytes(redundancy, part_buffer_array, "decoding");

            /*
            ///НАЧАЛО БЛОКА КОДА, ПОЗВОЛЯЮЩЕО РЕАЛИЗОВАТЬ 3 ВАРИНАТ ДЕКОДИРОВАНИЯ
            Integer[] decoding_current_part = new Integer[part_buffer_array.length];
            for (int j = 0; j < part_buffer_array.length; j++) {
                if (j < decoding_current_part_without_coding_bytes.length) {
                    decoding_current_part[j] = decoding_current_part_without_coding_bytes[j];
                    continue;
                }
                decoding_current_part[j] = part_buffer_array[j];
            }
            ///КОНЕЦ БЛОКА КОДА, ПОЗВОЛЯЮЩЕО РЕАЛИЗОВАТЬ 3 ВАРИНАТ ДЕКОДИРОВАНИЯ
            */

            StringBuilder decoding_current_part_binary_string = new StringBuilder();
            for (int j=0; j<decoding_current_part_without_coding_bytes.length; j++){
                decoding_current_part_binary_string.append(binary_form(decoding_current_part_without_coding_bytes[j], 255)); //получаю гигантскую долю без CRC (элементы i-й строки из матрицы parts в двоичном виде, записанные друг за другом)
            }

            decoding_parts.add(decoding_current_part_binary_string);
        }

        ///КОНЕЦ БЛОКА ДЕКОДИРОВАНИЯ КОПИЙ СЕКРЕТА

        StringBuilder final_secret = new StringBuilder();
        /*поиск самой длинной копии
        StringBuilder max_var = decoding_parts.getFirst();
        for (int i=0; i<decoding_parts.size(); i++) {
            if (decoding_parts.get(i).length() > max_var.length()){
                max_var = decoding_parts.get(i);
            }
        }*/
        HashMap<Integer, Integer> all_lengths = new HashMap<>();
        for (int i=0; i<decoding_parts.size(); i++) {
            if (all_lengths.get(decoding_parts.get(i).length()) != null)
                all_lengths.put(decoding_parts.get(i).length(), all_lengths.get(decoding_parts.get(i).length()) + 1);
            else
                all_lengths.put(decoding_parts.get(i).length(), 1);
        }
        Integer common_length = Collections.max(all_lengths.entrySet(), Map.Entry.comparingByValue()).getKey();

        for (int i=0; i<common_length; i++) {
            int count_ones = 0;
            int count_zeros = 0;

            for (int j=0; j<decoding_parts.size(); j++) {
                if (decoding_parts.get(j).length() > i) {
                    if (decoding_parts.get(j).charAt(i) == '0') {
                        count_zeros++;
                    } else {
                        count_ones++;
                    }
                }
            }

            if (count_ones > count_zeros){
                final_secret.append("1");
            } else if (count_ones < count_zeros) {
                final_secret.append("0");
            } else {
                final_secret.append(get0or1());
            }
        }
        /*
        if (final_secret.length()<8) {
            result += "break LSB";
            result += "\n----------------------------------------\n";
            return result;
        }*/
        StringBuilder final_secret_copy = new StringBuilder();
        //final_secret_copy.append(final_secret, 0, calculated_length);
        final_secret_copy.append(final_secret);
        String final_secret_copy_substring = "";
        StringBuilder symbols_codes = new StringBuilder();

        for (int j=0; j<final_secret.length(); j+=8) {
            final_secret_copy_substring = final_secret_copy.substring(0, 8);
            final_secret_copy = new StringBuilder(final_secret_copy.substring(8));

            String final_secret_copy_substring_dec = two_to_dec(final_secret_copy_substring).toString();

            while (final_secret_copy_substring_dec.length() < 3) {
                final_secret_copy_substring_dec = "0" + final_secret_copy_substring_dec;
            }
            symbols_codes.append(final_secret_copy_substring_dec);
            //current_part.append(part_of_the_share);*/
                /*
                if (part_of_the_share.length() == 3) {
                    current_part.append(part_of_the_share);
                }
                else if (part_of_the_share.length() == 2) {
                    current_part.append("0");
                    current_part.append(part_of_the_share);
                }
                else {
                    current_part.append("00");
                    current_part.append(part_of_the_share);
                }
                */
            //  System.out.printf("j: %s \n", j);

        }

        Charset windows_1251 = Charset.forName("Windows-1251");
        ByteBuffer buffer = ByteBuffer.allocate(symbols_codes.length()/3);
        Integer count_symb = symbols_codes.length();

        for (int i=0; i<count_symb; i+=3) {
            Integer symb = Integer.parseInt(symbols_codes.substring(0, 3));
            symbols_codes = new StringBuilder(symbols_codes.substring(3));
            buffer.put(symb.byteValue());
        }

        buffer.flip();
/*
        byte[] bufferArray = new byte[buffer.remaining()];
        buffer.get(bufferArray);

        Integer[] bufferIntegerArray = byteToIntArr(bufferArray);
        Integer[] integer_buffer_decoding = encodeAndDecodeBytes(redundancy, bufferIntegerArray, "decoding");
        ByteBuffer buffer_decoding = intToByteBufferArr(integer_buffer_decoding);
        buffer_decoding.flip();*/

        CharBuffer symbols = windows_1251.decode(buffer);
        String final_result = symbols.toString();


        /*
        if (parts.isEmpty()) {
            flag_extraction_of_shares="Error";
            text = ", status: " + flag_extraction_of_shares + "; size: " + img.getWidth() + "x" + img.getHeight() + "; " + "n: " + par_n + "; Кол-во секретов, восстановленных на 100%: " + count_true_crc + "\n";
            //text += "h0 n^0\n";
            try(OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream("LOGS_EXTRACTION.txt", true), "windows-1251");)
            {
                text += "h" + count_true_crc + " n^" + par_n + "\n";
                text += "-------------------------------\n";
                writer.write(text);
                //writer.flush();
            }
            catch(IOException ex){

                System.out.println(ex.getMessage());
            }
            return "Не удалось извлечь доли";
        }*/
/*
        for (int i = 0; i < parts.size()-1; i++) {
            result += parts.get(i).toString();
            result += "\n";
        }
        result += parts.getLast().toString();*/
        result += final_result;

        text = "; size: " + img.getWidth() + "x" + img.getHeight() + "; " + "n: " + par_n + "; \n";
        try(OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream("LOGS_EXTRACTION.txt", true), "windows-1251");)
        {
            //text += "h" + count_true_crc + " n^" + par_n + "\n";
            //text += "Извлеченные доли:\n" + result + "\n" + "-------------------------------\n";
            writer.write(text);
            //writer.flush();
        }
        catch(IOException ex){
            System.out.println(ex.getMessage());
        }

        return result;
    }

    public static double getB(BufferedImage img, Integer coordx, Integer coordy, Integer par_cr) {
        double result = 0.0;

        int pixel_b = img.getRGB(coordx, coordy);
        Color pixel_color = new Color(pixel_b, true);
        int pixel_color_b = pixel_color.getBlue();

        for (int i = coordx; i <= (coordx + par_cr); i++) {
            if (i<img.getWidth()) {
                int p = img.getRGB(i, coordy);
                Color color = new Color(p, true);
                int b = color.getBlue();

                result += b;
            }
        }

        for (int i = coordx; i >= (coordx - par_cr); i--) {
            if (i>=0) {
                int p = img.getRGB(i, coordy);
                Color color = new Color(p, true);
                int b = color.getBlue();

                result += b;
            }
        }

        for (int i = coordy; i <= (coordy + par_cr); i++) {
            if (i<img.getHeight()) {
                int p = img.getRGB(coordx, i);
                Color color = new Color(p, true);
                int b = color.getBlue();

                result += b;
            }
        }

        for (int i = coordy; i >= (coordy - par_cr); i--) {
            if (i>=0) {
                int p = img.getRGB(coordx, i);
                Color color = new Color(p, true);
                int b = color.getBlue();

                result += b;
            }
        }

        result -= (4 * pixel_color_b);
        result /= (4 * par_cr);

        result = pixel_color_b - result;

        return result;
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

    public static String restore_secret_Shamir(String parts, Integer par_p) {
        StringBuilder result = new StringBuilder();
        String[] extracted_parts = parts.split("\n");
        String par_p_string = Integer.toString(par_p-1);
        Integer length_of_the_secret = extracted_parts[0].length() / (par_p_string.length() * 2);

        /*проверка корректности параметров метода
        for (int i = 0; i < extracted_parts.length; i++) {
            System.out.printf("%s ", extracted_parts[i]);
        }*/

        Integer[][] extracted_parts_matrix = new Integer[extracted_parts.length][length_of_the_secret]; //столбец - один байт. Строка - одна доля
        Integer[][] extracted_parts_matrix_x = new Integer[extracted_parts.length][length_of_the_secret]; //столбец - один байт. Строка - одна доля

        for (int i = 0; i < extracted_parts.length; i++) {
            String current_part = extracted_parts[i];
            for (int j = 0; j < length_of_the_secret; j++) {
                Integer current_mini_part = Integer.parseInt(current_part.substring(0,  (par_p_string.length() * 2)));
                current_part = current_part.substring(par_p_string.length() * 2);

                extracted_parts_matrix_x[i][j] = current_mini_part / (int)Math.pow(10,par_p_string.length());
                extracted_parts_matrix[i][j] = current_mini_part % (int)Math.pow(10,par_p_string.length());
            }
        }

        //System.out.printf("Игрики");
        /*проверка корректности поддолей
        for (int i=0; i<extracted_parts.length; i++){
            for (int j=0; j<length_of_the_secret; j++){
                System.out.printf("%s ", extracted_parts_matrix[i][j]);
            }
            System.out.printf("\n");
        }*/

        //System.out.printf("Иксы");
        /*проверка корректности поддолей
        for (int i=0; i<extracted_parts.length; i++){
            for (int j=0; j<length_of_the_secret; j++){
                System.out.printf("%s ", extracted_parts_matrix_x[i][j]);
            }
            System.out.printf("\n");
        }*/
        //System.out.printf("\n");
        //System.out.printf("\n");
        Integer product = 1;
        Integer sum = 0;
        Integer difference = 0;
        Integer quotient = 0;
        StringBuilder secret_codes = new StringBuilder();
        for (int i = 0; i < length_of_the_secret; i++ ) {
            for (int j = 0; j < extracted_parts.length; j++) {
                for (int h = 0; h < j; h++ ) {
                    //System.out.printf("h: %s", h);
                    //System.out.printf("   i: %s", i);
                    //System.out.printf("   j: %s", j);
                    //System.out.printf("\n");

                    difference = difference_GF(extracted_parts_matrix_x[h][i], extracted_parts_matrix_x[j][i], par_p);
                    quotient = quotient_GF(extracted_parts_matrix_x[h][i], difference, par_p);
                    product = product * quotient % par_p;
                }
                for (int h = j + 1; h < extracted_parts.length; h++ ) {
                    //System.out.printf("h: %s", h);
                    //System.out.printf("   i: %s", i);
                    //System.out.printf("   j: %s", j);

                    //System.out.printf("\n");
                    difference = difference_GF(extracted_parts_matrix_x[h][i], extracted_parts_matrix_x[j][i], par_p);
                    quotient = quotient_GF(extracted_parts_matrix_x[h][i], difference, par_p);
                    product = product * quotient % par_p;
                }
                product = product * extracted_parts_matrix[j][i] % par_p;
                sum = (sum + product) % par_p;
                product = 1;
            }
            if (sum < 10) {
                secret_codes.append("00");
            }
            else if (sum < 100) {
                secret_codes.append("0");
            }
            secret_codes.append(Integer.toString(sum));
            sum = 0;
        }

        //System.out.println("secret_codes: ");
        //System.out.println(secret_codes);

        Charset windows_1251 = Charset.forName("Windows-1251");
        ByteBuffer buffer = ByteBuffer.allocate(secret_codes.length()/3);
        Integer count_symb = secret_codes.length();

        for (int i=0; i<count_symb; i+=3) {
            Integer symb = Integer.parseInt(secret_codes.substring(0, 3));
            secret_codes = new StringBuilder(secret_codes.substring(3));
            buffer.put(symb.byteValue());
        }

        buffer.flip();
        CharBuffer symbols = windows_1251.decode(buffer);

        return symbols.toString();
    }

    public static Integer difference_GF(Integer a, Integer b, Integer par_p) {
        Integer result = 0;
        result = (a + (par_p - b)) % par_p;
        return result;
    }

    public static Integer quotient_GF(Integer a, Integer b, Integer par_p) {
        Integer result = 0;

        Integer reverse_b = 0;
        Integer b_mult_revb = 0;
        while (b_mult_revb != 1) {
            reverse_b++;
            b_mult_revb = (b * reverse_b) % par_p;
        }
        result = (a * reverse_b) % par_p;

        return result;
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

    public static Integer[] encodeAndDecodeBytes(int redundancy, Integer[] buffer, String operationType) throws IOException, InterruptedException {
        Request_ReedSolo_DTO requestData = new Request_ReedSolo_DTO(redundancy, buffer);
        StringWriter writer = new StringWriter();
        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(writer, requestData);
        String JSONdata = writer.toString();
        Integer[] clear_array = new Integer[0];
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .build();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://127.0.0.1:8000/" + operationType))
                .headers("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(JSONdata))
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        //System.out.println(response.body());
        StringReader reader = new StringReader(response.body());
        if (response.statusCode() != 200) {
            return clear_array;
        }
        Request_ReedSolo_DTO requestObject = mapper.readValue(reader, Request_ReedSolo_DTO.class);
        return requestObject.getData();
    }

    public static Integer[] byteToIntArr(byte[] data) {
        Integer[] data_int = new Integer[data.length];
        for (int i = 0; i < data.length; i++) {
            data_int[i] = data[i] & 0xFF;
        }

        return data_int;
    }

    public static ByteBuffer intToByteBufferArr(Integer[] data) {
        ByteBuffer data_byte = ByteBuffer.allocate(data.length);
        for (int i = 0; i < data.length; i++) {
            data_byte.put((byte) (data[i] & 0xFF));
        }
        return data_byte;
    }

    static String[] zeroAndOne = new String[]{"0" , "1"};
    public static String get0or1() {
        Random rand = new Random();
        return zeroAndOne[rand.nextInt(2)];
    }

    public static void mixFiles(File[] files, Random rnd){
        File temp;
        for (int i = files.length - 1; i>0; i--) {
            int rand_coeff = rnd.nextInt(i+1);

            temp = files[i];
            files[i] = files[rand_coeff];
            files[rand_coeff] = temp;
        }
    }

    public static void main() {
        launch();
    }
}