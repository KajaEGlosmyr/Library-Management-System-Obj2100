package com.example.demo64;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

import static java.lang.Integer.parseInt;

public class Oblig88 extends Application {

    ArrayList<Bok> bok = new ArrayList<>();
    Scene sceneHoved;
    Scene sceneSok;
    Scene sceneNyBok;
    Scene sceneSlett;
    String filnavn = "D:/forfatter.txt";
    @Override
    public void start(Stage primaryStage) {
        // stage hoved 1
        HBox header1 = new HBox(10);
        VBox right1 = new VBox(10);
        TextArea center1 = new TextArea();
        center1.setEditable(false);

        // Buttons
        Button btnSceneSok = new Button("Søk bok");
        btnSceneSok.setOnAction(e -> primaryStage.setScene(sceneSok));
        Button btnSceneNyBok = new Button("add bok");
        btnSceneNyBok.setOnAction(e -> primaryStage.setScene(sceneNyBok));
        Button btnSlettBok = new Button("Fjern bok");
        btnSlettBok.setOnAction(e -> primaryStage.setScene(sceneSlett));

        Button btnScanFil = new Button("Last opp Fil");
        btnScanFil.setOnAction(e -> { progress(right1); scanFil(bok, center1, filnavn);});
        Button btnVisAlle = new Button("Vis alle");
        btnVisAlle.setOnAction(e -> allebok(bok, center1));
        Button btnLagreFil = new Button("Ny Fil");
        btnLagreFil.setOnAction(e -> {lagreFil(bok, center1, filnavn); star(right1);});

        // leg til komponenter
        header1.getChildren().addAll(btnSceneSok, btnSceneNyBok, btnScanFil, btnSlettBok, btnLagreFil, btnVisAlle);

        // Borderpane
        BorderPane borderpaneHoved = new BorderPane();
        borderpaneHoved.setTop(header1);
        borderpaneHoved.setCenter(center1);
        borderpaneHoved.setRight(right1);

        sceneHoved = new Scene(borderpaneHoved, 600, 250);

        // scene søk 2
        HBox header2 = new HBox(10);
        VBox right2 = new VBox(10);
        TextArea center2 = new TextArea();
        center2.setEditable(false);
        // TextFiled og label
        Button btnScene1 = new Button("Tilbake");
        btnScene1.setOnAction(e -> primaryStage.setScene(sceneHoved));
        header2.getChildren().add(btnScene1);

        Label labelTittelSok = new Label("Skriv tittel");
        TextField tittelSok = new TextField();
        Button btnSokTittel = new Button("Søk tittel");
        btnSokTittel.setOnAction(e -> {
            String tittel = tittelSok.getText().trim();
            searchTittel(bok, tittel, center2);
        });

        Label labelForfatterSok = new Label("Skriv forfatter");
        TextField forfatterSok = new TextField();
        Button btnSokForfatter = new Button("Søk forfatter");
        btnSokForfatter.setOnAction(e -> {
            String forfatter = forfatterSok.getText().trim();
            searchForfatter(bok, forfatter, center2);
        });

        Label labelSjangerSok = new Label("Skriv sjanger");
        TextField sjangerSok = new TextField();
        Button btnSokSjanger = new Button("Søk sjanger");
        btnSokSjanger.setOnAction(e -> {
            String sjanger = sjangerSok.getText().trim();
            searchSjanger(bok, sjanger, center2);
        });

        right2.getChildren().addAll(labelTittelSok, tittelSok, btnSokTittel,
                labelForfatterSok, forfatterSok, btnSokForfatter,
                labelSjangerSok, sjangerSok, btnSokSjanger);

        BorderPane borderpaneSok = new BorderPane();
        borderpaneSok.setTop(header2);
        borderpaneSok.setCenter(center2);
        borderpaneSok.setRight(right2);
        sceneSok = new Scene(borderpaneSok, 600, 400);

        // stage Ny bok
        HBox header3 = new HBox(10);
        VBox right3 = new VBox(10);
        TextArea center3 = new TextArea();
        center2.setEditable(false);
        // TextFiled og label
        Button btnScene3 = new Button("Tilbake");
        btnScene3.setOnAction(e -> primaryStage.setScene(sceneHoved));
        header3.getChildren().add(btnScene3);

        Label labelTittelNy = new Label("Skriv tittel");
        TextField tittelNy = new TextField();
        Label labelForfatterNy = new Label("Skriv forfatter");
        TextField forfatterNy = new TextField();
        Label labelSjangerNy = new Label("Skriv sjanger");
        TextField sjangerNy = new TextField();
        Label labelLedigNy = new Label("Skriv ledige bøker");
        TextField ledigrNy = new TextField();
        Label labelSumNy = new Label("Skriv sum bøker");
        TextField sumNy = new TextField();

        Button btnSumit3 = new Button("opprette");
        btnSumit3.setOnAction(e -> {
            String tittel = tittelNy.getText().trim();
            String forfatter = forfatterNy.getText().trim();
            String sjanger = sjangerNy.getText().trim();
            int ledig = Integer.parseInt(ledigrNy.getText().trim());
            int sum = Integer.parseInt(sumNy.getText().trim());
            addNyBok(bok, tittel, forfatter, sjanger, ledig, sum, center3); });

        right3.getChildren().addAll(labelTittelNy, tittelNy, labelForfatterNy, forfatterNy, labelSjangerNy, sjangerNy,
                labelLedigNy, ledigrNy, labelSumNy, sumNy, btnSumit3);

        BorderPane borderpaneNyBok = new BorderPane();
        borderpaneNyBok.setTop(header3);
        borderpaneNyBok.setCenter(center3);
        borderpaneNyBok.setRight(right3);
        sceneNyBok = new Scene(borderpaneNyBok, 600, 400);

        // stage Slett 4
        HBox header4 = new HBox(10);
        VBox right4 = new VBox(10);
        TextArea center4 = new TextArea();
        center4.setEditable(false);

        Button btnScene4 = new Button("Tilbake");
        btnScene4.setOnAction(e -> primaryStage.setScene(sceneHoved));
        header4.getChildren().add(btnScene4);

        Label labelTittelSlett = new Label("Skriv tittel");
        TextField tittelSlett = new TextField();
        Label labelForfatterSlett = new Label("Skriv forfatter");
        TextField forfatterSlett = new TextField();

        Button btnSlettBok4 = new Button("Fjern bok");
        btnSlettBok4.setOnAction(e -> {
            String tittel = tittelSlett.getText().trim();
            String forfatter = forfatterSlett.getText().trim();
            remove(bok, tittel, forfatter, center4);
        });

        right4.getChildren().addAll(labelTittelSlett, tittelSlett, labelForfatterSlett, forfatterSlett, btnSlettBok4);

        BorderPane borderpaneSlett = new BorderPane();
        borderpaneSlett.setTop(header4);
        borderpaneSlett.setCenter(center4);
        borderpaneSlett.setRight(right4);
        sceneSlett = new Scene(borderpaneSlett, 600, 400);


        // til alle scener
        primaryStage.setTitle("Bibliotek");
        primaryStage.setScene(sceneHoved);
        primaryStage.show();
    }

    private static void scanFil(ArrayList<Bok> bok, TextArea center, String filnavn) {
        String nyPerson = "";
        String text = "";
        try {
            Scanner leser = new Scanner(new File(filnavn));
            int i = 1;
            while (leser.hasNextLine()) {
                nyPerson = leser.nextLine();
                String[] datatab = nyPerson.split(",");
                if (datatab.length < 5) {
                    System.out.println("Feil format i linje: " + i);
                    // throw new IllegalArgumentException("Feil format"); kan brukes isteden
                } else {
                    String tittel = datatab[0];
                    String forfatter = datatab[1];
                    String sjanger = datatab[2];
                    int ledig = parseInt(datatab[3]);
                    int sum = parseInt(datatab[4]);
                    bok.add(new Bok(tittel, forfatter, sjanger, ledig, sum));
                    i++;
                }
            }
            leser.close();
        } catch (FileNotFoundException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        if (bok.isEmpty()) {
            text = "Ingen bøker ble lest fra filen. Skjekk fil innhold";
        } else {
            for (Bok boker : bok) {
                text += boker.toString() + "\n";
            }
        }
        center.setText(text);
    }
    private static void lagreFil(ArrayList<Bok> bok, TextArea center, String filnavn) {
        String text = "";
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(filnavn));
            for (int i = 0; i < bok.size(); i++) {
                text += bok.get(i).toStringToFile() + "\n";
            }
            writer.write(text);
            writer.flush();
            Thread.sleep(5000);
            center.setText("Fil overskrevet");
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    private static void remove(ArrayList<Bok> bok, String tittel, String forfatter, TextArea center) {
        int i;
        String text = "";
        for (i = 0; i < bok.size(); i++){
            if (bok.get(i).getTittel().equals(tittel) && bok.get(i).getForfatter().equals(forfatter)) {
                bok.remove(i);
                text = "Slettet";
            }
            else {
                text = "Ikke funnet, skjekk om du har skrevet feil";
            }
        }
        center.setText(text);
    }

    private static void searchTittel(ArrayList<Bok> bok, String tittel, TextArea center) {
        ArrayList<Bok> likBok = new ArrayList<>();
        String text = "";
        for (Bok boker : bok) {
            if (boker.getTittel().equalsIgnoreCase(tittel)) {
                likBok.add(boker);
            }
        }
        for (Bok boker : likBok) {
            text += boker.toString() + "\n";
        }
        center.setText(text);
    }

    private static void searchForfatter(ArrayList<Bok> bok, String forfatter, TextArea center) {
        ArrayList<Bok> likBok = new ArrayList<>();
        String text = "";
        for (Bok boker : bok) {
            if (boker.getForfatter().equalsIgnoreCase(forfatter)) {
                likBok.add(boker);
            }
        }
        for (Bok boker : likBok) {
            text += boker.toString() + "\n";
        }
        center.setText(text);
    }

    private static void searchSjanger(ArrayList<Bok> bok, String sjanger, TextArea center) {
        ArrayList<Bok> likBok = new ArrayList<>();
        String text = "";
        for (Bok boker : bok) {
            if (boker.getSjanger().equalsIgnoreCase(sjanger)) {
                likBok.add(boker);
            }
        }
        for (Bok boker : likBok) {
            text += boker.toString() + "\n";
        }
        center.setText(text);
    }

    private static void addNyBok(ArrayList<Bok> bok, String tittel, String forfatter, String sjanger,
                                 int ledig, int sum, TextArea center) {
        for (Bok boker : bok) {
            if (boker.getSjanger().equalsIgnoreCase(sjanger) &&
                    boker.getForfatter().equalsIgnoreCase(forfatter)) {
                center.setText("Bok eksistere");
                throw new IllegalArgumentException("Bok eksisterer allerede");
            } else {
                center.setText("opprettet ny bok");
                bok.add(new Bok(tittel, forfatter, sjanger, ledig, sum));
            }
        }
    }

    private static void allebok(ArrayList<Bok> bok, TextArea center) {
        String text = "";
        for (Bok boker : bok) {
            text += boker.toString() + "\n";
        }
        center.setText(text);
    }
    private static void progress(VBox right) {
        ProgressIndicator progress = new ProgressIndicator();
        Timeline timeline = new Timeline();

        KeyFrame start = new KeyFrame(Duration.ZERO,
                new KeyValue(progress.progressProperty(), 0));

        KeyFrame end = new KeyFrame(Duration.seconds(2),
                new KeyValue(progress.progressProperty(), 1));

        timeline.getKeyFrames().addAll(start, end);
        timeline.setOnFinished(e -> right.getChildren().remove(progress));
        timeline.play();
        right.getChildren().add(progress);
    }

    private static void star(VBox right) {
        Circle sirkle = new Circle(15, 15, 15, Color.PURPLE);
        sirkle.setCenterX(25); sirkle.setCenterY(25);
        Timeline timeline = new Timeline();

        KeyFrame start = new KeyFrame(Duration.ZERO,
                new KeyValue(sirkle.fillProperty(), Color.PURPLE));

        KeyFrame end = new KeyFrame(Duration.seconds(2),
                new KeyValue(sirkle.fillProperty(), Color.BLUE));

        timeline.getKeyFrames().addAll(start, end);
        timeline.setOnFinished(e -> right.getChildren().remove(sirkle));
        timeline.play();
        right.getChildren().add(sirkle);
    }
}