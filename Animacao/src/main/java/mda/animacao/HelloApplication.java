package mda.animacao;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        stage.setTitle("Pesquisa e Ordenacao - Animacao");

        Label titulo = new Label("Animacao de Metodos de Ordenacao");
        titulo.setFont(Font.font("Consolas", 18));
        titulo.setTextFill(Color.web("#cdd6f4"));

        Button btnShell = new Button("Shell Sort");
        btnShell.setFont(Font.font("Consolas", 18));
        btnShell.setMinWidth(220);
        btnShell.setMinHeight(55);
        btnShell.setStyle("-fx-background-color: #89b4fa; -fx-text-fill: #1e1e2e; -fx-background-radius: 10; -fx-font-weight: bold; -fx-cursor: hand;");
        btnShell.setOnAction(e -> {
            ShellSortAnimacao shell = new ShellSortAnimacao();
            shell.start(new Stage());
        });

        Button btnHeap = new Button("Heap Sort");
        btnHeap.setFont(Font.font("Consolas", 18));
        btnHeap.setMinWidth(220);
        btnHeap.setMinHeight(55);
        btnHeap.setStyle("-fx-background-color: #cba6f7; -fx-text-fill: #1e1e2e; -fx-background-radius: 10; -fx-font-weight: bold; -fx-cursor: hand;");
        btnHeap.setOnAction(e -> {
            HeapSortAnimacao heap = new HeapSortAnimacao();
            heap.start(new Stage());
        });

        VBox root = new VBox(25, titulo, btnShell, btnHeap);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));
        root.setStyle("-fx-background-color: #1e1e2e;");

        Scene scene = new Scene(root, 450, 350);
        stage.setScene(scene);
        stage.show();
    }
}
