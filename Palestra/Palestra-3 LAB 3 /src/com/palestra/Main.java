package com.palestra;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main extends Application {
    final double SPACING = 10.0;
    
    enum FilterMode {TUTTI, STUDENTI, ATLETI}
    enum SortMode {PER_NOME, PER_ETA}

    FilterMode filterMode = FilterMode.TUTTI;
    SortMode sortMode = SortMode.PER_NOME;

    List<Persona> abbonati = new ArrayList<>();

    Button tutti = new Button("Tutti");
    Button studenti = new Button("Studenti");
    Button atleti = new Button("Atleti");
    Button nome = new Button("per nome");
    Button eta = new Button("per eta");
    Text text = new Text();

    private void grayButtons() {
        tutti.setDisable(false);
        studenti.setDisable(false);
        atleti.setDisable(false);
        nome.setDisable(false);
        eta.setDisable(false);
        switch (filterMode) {
            case TUTTI: tutti.setDisable(true); break;
            case STUDENTI: studenti.setDisable(true); break;
            case ATLETI: atleti.setDisable(true); break;
        }
        switch (sortMode) {
            case PER_NOME: nome.setDisable(true); break;
            case PER_ETA: eta.setDisable(true); break;
        }
    }

    private List<Persona> filter(List<Persona> l) {
        List<Persona> res = new ArrayList<>();
        for (Persona p : l) {
            switch (filterMode) {
                case TUTTI:
                    res.add(p);
                    break;
                case STUDENTI:
                    if (p instanceof Studente) res.add(p);
                    break;
                case ATLETI:
                    if (p instanceof IAtleta) res.add(p);
                    break;
            }
        }
        return res;
    }

    private String format(List<Persona> l) {
        String res = "\n";
        for (Persona p : l)
            res += p.toString() + " | tariffa: " + p.getTariffa() + "\n";
        return res;
    }

    @Override
    public void start(Stage primaryStage) {
        Collections.sort(abbonati);
        text.setText(format(abbonati));
        HBox bottoniPersona = new HBox();
        bottoniPersona.setSpacing(SPACING);
        bottoniPersona.getChildren().addAll(tutti, studenti, atleti);

        tutti.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                filterMode = FilterMode.TUTTI;
                grayButtons();
                text.setText(format(filter(abbonati)));
            }
        });

        studenti.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                filterMode = FilterMode.STUDENTI;
                grayButtons();
                text.setText(format(filter(abbonati)));
            }
        });

        atleti.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                filterMode = FilterMode.ATLETI;
                grayButtons();
                text.setText(format(filter(abbonati)));
            }
        });

        HBox bottoniOrdina = new HBox();
        bottoniOrdina.setSpacing(SPACING);
        bottoniOrdina.getChildren().addAll(nome, eta);

        nome.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                sortMode = SortMode.PER_NOME;
                Collections.sort(abbonati);
                grayButtons();
                text.setText(format(filter(abbonati)));
            }
        });

        eta.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                sortMode = SortMode.PER_ETA;
                Collections.sort(abbonati, new ComparatorByYear());
                grayButtons();
                text.setText(format(filter(abbonati)));
            }
        });

        Button exit = new Button("Exit");
        exit.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                System.out.println("Exiting...");
                primaryStage.close();
            }
        });
        grayButtons();
        AnchorPane top = new AnchorPane();
        top.getChildren().addAll(bottoniOrdina, bottoniPersona);
        AnchorPane.setTopAnchor(bottoniPersona, SPACING);
        AnchorPane.setLeftAnchor(bottoniPersona, SPACING);
        AnchorPane.setBottomAnchor(bottoniPersona, SPACING);
        AnchorPane.setTopAnchor(bottoniOrdina, SPACING);
        AnchorPane.setRightAnchor(bottoniOrdina, SPACING);
        AnchorPane.setBottomAnchor(bottoniOrdina, SPACING);
        top.setBackground(new Background(new BackgroundFill(Color.CADETBLUE, CornerRadii.EMPTY, Insets.EMPTY)));
        AnchorPane bottom = new AnchorPane();
        bottom.getChildren().add(exit);
        AnchorPane.setBottomAnchor(exit, SPACING);
        AnchorPane.setRightAnchor(exit, SPACING);
        BorderPane root = new BorderPane();
        root.setTop(top);
        root.setCenter(text);
        root.setBottom(bottom);

        Scene scene = new Scene(root, 500, 250);

        primaryStage.setTitle("Palestra");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Main() {
        abbonati.add(new Persona("Rossi Mario", "1", 1950));
        abbonati.add(new Persona("Rossi Carla", "2", 1990));
        abbonati.add(new Studente("Bianchi Giovanni", "3", 1995, "UNITN", Studente.Laurea.LT));
        abbonati.add(new Studente("Bianchi Anna", "4", 1990, "UNIPD", Studente.Laurea.LM));
        abbonati.add(new Atleta("Verdi Giacomo", "5", 1991, "nuoto", IAtleta.Rilevanza.NAZIONALE));
        abbonati.add(new Atleta("Verdi Alice", "6", 1967, "curling", IAtleta.Rilevanza.INTERNAZIONALE));
        abbonati.add(new StudenteAtleta("Ferrari Alberto", "7", 1993, "UNITN", Studente.Laurea.LM, "atletica", IAtleta.Rilevanza.INTERNAZIONALE));
        abbonati.add(new StudenteAtleta("Ferrari Vincenzo", "8", 1997, "UNIVR", Studente.Laurea.LT, "atletica", IAtleta.Rilevanza.NAZIONALE));
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
