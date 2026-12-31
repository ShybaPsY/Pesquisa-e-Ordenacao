package mda.animacao;

import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.Random;

public class ShellSortAnimacao {
    AnchorPane pane;
    Button vet[];
    Label lblIndices[];
    Label lblVars, lblStats;
    VBox codigoBox;
    Text linhasCodigo[];
    int valores[];
    int tl = 10;
    volatile int atraso = 60;
    volatile boolean pausado = false;
    Line linhaComp;
    int comp, mov;

    double baseY = 300;
    double baseX = 60;
    double gap = 78;
    double btnW = 62;
    double btnH = 62;

    String[] codigo = {
        "int dist = distancia(tl);",
        "int aux, pos;",
        "while(dist > 0){",
        "    for(int i=dist;i<tl;i++){",
        "        pos = i;",
        "        aux = vet[pos];",
        "        while(pos>=dist && aux < vet[pos-dist]){",
        "            vet[pos] = vet[pos-dist];",
        "            pos = pos-dist;",
        "        }",
        "        vet[pos]=aux;",
        "    }",
        "    dist = dist/3;",
        "}"
    };

    public void start(Stage stage) {
        stage.setTitle("Shell Sort - Animacao");
        pane = new AnchorPane();
        pane.setStyle("-fx-background-color: #1e1e2e;");

        // controles
        Button btnGerar = new Button("Gerar");
        btnGerar.setFont(new Font(14));
        btnGerar.setStyle("-fx-background-color: #89b4fa; -fx-text-fill: #1e1e2e; -fx-background-radius: 6; -fx-font-weight: bold;");

        Button btnMelhor = new Button("Melhor Caso");
        btnMelhor.setFont(new Font(14));
        btnMelhor.setStyle("-fx-background-color: #a6e3a1; -fx-text-fill: #1e1e2e; -fx-background-radius: 6; -fx-font-weight: bold;");

        Button btnPior = new Button("Pior Caso");
        btnPior.setFont(new Font(14));
        btnPior.setStyle("-fx-background-color: #f38ba8; -fx-text-fill: #1e1e2e; -fx-background-radius: 6; -fx-font-weight: bold;");

        Button btnOrdenar = new Button("Ordenar");
        btnOrdenar.setFont(new Font(14));
        btnOrdenar.setDisable(true);
        btnOrdenar.setStyle("-fx-background-color: #94e2d5; -fx-text-fill: #1e1e2e; -fx-background-radius: 6; -fx-font-weight: bold;");

        Button btnPausar = new Button("Pausar");
        btnPausar.setFont(new Font(14));
        btnPausar.setDisable(true);
        btnPausar.setStyle("-fx-background-color: #f9e2af; -fx-text-fill: #1e1e2e; -fx-background-radius: 6; -fx-font-weight: bold;");

        Label lblVel = new Label("Velocidade:");
        lblVel.setFont(new Font(14));
        lblVel.setTextFill(Color.web("#cdd6f4"));

        Slider sliderVel = new Slider(10, 200, 150);
        sliderVel.setMinWidth(120);
        sliderVel.valueProperty().addListener((obs, o, n) -> atraso = 210 - n.intValue());

        HBox controles = new HBox(8, btnGerar, btnMelhor, btnPior, btnOrdenar, btnPausar, lblVel, sliderVel);
        controles.setLayoutX(15);
        controles.setLayoutY(12);
        controles.setAlignment(Pos.CENTER_LEFT);
        pane.getChildren().add(controles);

        btnGerar.setOnAction(e -> {
            geraValores();
            criaBotoes();
            criaIndices();
            comp = 0;
            mov = 0;
            atualizaStats();
            btnOrdenar.setDisable(false);
        });

        btnMelhor.setOnAction(e -> {
            geraMelhorCaso();
            criaBotoes();
            criaIndices();
            comp = 0;
            mov = 0;
            atualizaStats();
            btnOrdenar.setDisable(false);
        });

        btnPior.setOnAction(e -> {
            geraPiorCaso();
            criaBotoes();
            criaIndices();
            comp = 0;
            mov = 0;
            atualizaStats();
            btnOrdenar.setDisable(false);
        });

        btnOrdenar.setOnAction(e -> {
            btnOrdenar.setDisable(true);
            btnGerar.setDisable(true);
            btnMelhor.setDisable(true);
            btnPior.setDisable(true);
            btnPausar.setDisable(false);
            pausado = false;
            comp = 0;
            mov = 0;
            atualizaStats();
            ordenar(() -> {
                Platform.runLater(() -> {
                    btnGerar.setDisable(false);
                    btnMelhor.setDisable(false);
                    btnPior.setDisable(false);
                    btnPausar.setDisable(true);
                });
            });
        });

        btnPausar.setOnAction(e -> {
            pausado = !pausado;
            if (pausado)
                btnPausar.setText("Continuar");
            else
                btnPausar.setText("Pausar");
        });

        // variaveis
        lblVars = new Label("Variaveis: ");
        lblVars.setLayoutX(15);
        lblVars.setLayoutY(60);
        lblVars.setFont(Font.font("Consolas", 18));
        lblVars.setTextFill(Color.web("#f5c2e7"));
        pane.getChildren().add(lblVars);

        // stats
        lblStats = new Label("Comparacoes: 0    Movimentacoes: 0");
        lblStats.setLayoutX(15);
        lblStats.setLayoutY(90);
        lblStats.setFont(Font.font("Consolas", 18));
        lblStats.setTextFill(Color.web("#94e2d5"));
        pane.getChildren().add(lblStats);

        // codigo
        codigoBox = new VBox(1);
        codigoBox.setLayoutX(860);
        codigoBox.setLayoutY(12);
        codigoBox.setPadding(new Insets(12));
        codigoBox.setStyle("-fx-background-color: #313244; -fx-background-radius: 8;");
        linhasCodigo = new Text[codigo.length];
        for (int i = 0; i < codigo.length; i++) {
            linhasCodigo[i] = new Text((i + 1) + "  " + codigo[i] + "\n");
            linhasCodigo[i].setFont(Font.font("Consolas", 15));
            linhasCodigo[i].setFill(Color.web("#6c7086"));
            codigoBox.getChildren().add(linhasCodigo[i]);
        }
        pane.getChildren().add(codigoBox);

        // linha de comparacao
        linhaComp = new Line();
        linhaComp.setStrokeWidth(3);
        linhaComp.setVisible(false);
        pane.getChildren().add(linhaComp);

        Scene scene = new Scene(pane, 1350, 650);
        stage.setScene(scene);
        stage.show();
    }

    private void atualizaStats() {
        Platform.runLater(() -> lblStats.setText("Comparacoes: " + comp + "    Movimentacoes: " + mov));
    }

    private void geraValores() {
        Random rand = new Random();
        valores = new int[tl];
        for (int i = 0; i < tl; i++) {
            valores[i] = rand.nextInt(99) + 1;
        }
    }

    private void geraMelhorCaso() {
        valores = new int[tl];
        for (int i = 0; i < tl; i++) {
            valores[i] = (i + 1) * 10;
        }
    }

    private void geraPiorCaso() {
        valores = new int[tl];
        for (int i = 0; i < tl; i++) {
            valores[i] = (tl - i) * 10;
        }
    }

    private void criaBotoes() {
        if (vet != null) {
            for (Button b : vet) pane.getChildren().remove(b);
        }
        vet = new Button[tl];
        for (int i = 0; i < tl; i++) {
            vet[i] = new Button(String.valueOf(valores[i]));
            vet[i].setLayoutX(baseX + i * gap);
            vet[i].setLayoutY(baseY);
            vet[i].setMinHeight(btnH);
            vet[i].setMinWidth(btnW);
            vet[i].setMaxHeight(btnH);
            vet[i].setMaxWidth(btnW);
            vet[i].setFont(Font.font("Consolas", 18));
            vet[i].setStyle("-fx-background-color: #89b4fa; -fx-text-fill: #1e1e2e; -fx-background-radius: 10; -fx-font-weight: bold;");
            pane.getChildren().add(vet[i]);
        }
    }

    private void criaIndices() {
        if (lblIndices != null) {
            for (Label l : lblIndices) pane.getChildren().remove(l);
        }
        lblIndices = new Label[tl];
        for (int i = 0; i < tl; i++) {
            lblIndices[i] = new Label("[" + i + "]");
            lblIndices[i].setLayoutX(baseX + i * gap + 12);
            lblIndices[i].setLayoutY(baseY + btnH + 5);
            lblIndices[i].setFont(Font.font("Consolas", 13));
            lblIndices[i].setTextFill(Color.web("#6c7086"));
            pane.getChildren().add(lblIndices[i]);
        }
    }

    private void destacaLinha(int idx) {
        Platform.runLater(() -> {
            for (int i = 0; i < linhasCodigo.length; i++) {
                linhasCodigo[i].setFill(Color.web("#6c7086"));
            }
            if (idx >= 0 && idx < linhasCodigo.length) {
                linhasCodigo[idx].setFill(Color.web("#f9e2af"));
            }
        });
    }

    private void atualizaVars(String texto) {
        Platform.runLater(() -> lblVars.setText("Variaveis:  " + texto));
    }

    private void sleep(int ms) {
        try {
            Thread.sleep(ms);
            while (pausado) Thread.sleep(50);
        } catch (InterruptedException e) { e.printStackTrace(); }
    }

    private void pintaBotao(int idx, String cor) {
        Platform.runLater(() -> vet[idx].setStyle("-fx-background-color: " + cor + "; -fx-text-fill: #1e1e2e; -fx-background-radius: 10; -fx-font-weight: bold;"));
    }

    private double centroX(int idx) { return baseX + idx * gap + btnW / 2; }

    private void mostraLinha(int a, int b, Color cor) {
        Platform.runLater(() -> {
            linhaComp.setStartX(centroX(a));
            linhaComp.setStartY(baseY + btnH + 25);
            linhaComp.setEndX(centroX(b));
            linhaComp.setEndY(baseY + btnH + 25);
            linhaComp.setStroke(cor);
            linhaComp.setVisible(true);
        });
    }

    private void escondeLinha() {
        Platform.runLater(() -> linhaComp.setVisible(false));
    }

    private void permuta(int a, int b) {
        pintaBotao(a, "#f38ba8");
        pintaBotao(b, "#f38ba8");
        sleep(atraso);

        for (int k = 0; k < 12; k++) {
            Platform.runLater(() -> {
                vet[a].setLayoutY(vet[a].getLayoutY() + 5);
                vet[b].setLayoutY(vet[b].getLayoutY() - 5);
            });
            sleep(atraso / 5);
        }
        double distX = (b - a) * gap;
        int passos = (int)(Math.abs(distX) / 5);
        if (passos < 1) passos = 1;
        double passoA = distX / passos;
        double passoB = -distX / passos;
        for (int k = 0; k < passos; k++) {
            Platform.runLater(() -> {
                vet[a].setLayoutX(vet[a].getLayoutX() + passoA);
                vet[b].setLayoutX(vet[b].getLayoutX() + passoB);
            });
            sleep(atraso / 5);
        }
        for (int k = 0; k < 12; k++) {
            Platform.runLater(() -> {
                vet[a].setLayoutY(vet[a].getLayoutY() - 5);
                vet[b].setLayoutY(vet[b].getLayoutY() + 5);
            });
            sleep(atraso / 5);
        }

        Platform.runLater(() -> {
            vet[a].setLayoutX(baseX + a * gap);
            vet[a].setLayoutY(baseY);
            vet[b].setLayoutX(baseX + b * gap);
            vet[b].setLayoutY(baseY);
        });

        Button auxBtn = vet[a];
        vet[a] = vet[b];
        vet[b] = auxBtn;
        int auxVal = valores[a];
        valores[a] = valores[b];
        valores[b] = auxVal;
        mov++;
        atualizaStats();

        sleep(atraso / 2);
    }

    private void syncBotoes() {
        final int[] snap = valores.clone();
        Platform.runLater(() -> {
            for (int i = 0; i < tl; i++) {
                vet[i].setText(String.valueOf(snap[i]));
                vet[i].setLayoutX(baseX + i * gap);
                vet[i].setLayoutY(baseY);
            }
        });
        sleep(atraso / 3);
    }

    private int distancia(int tl) {
        int d = 1;
        while (d < tl) d = d * 3 + 1;
        return d / 3;
    }

    private void ordenar(Runnable onFim) {
        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() {
                destacaLinha(0);
                int dist = distancia(tl);
                atualizaVars("tl=" + tl + "  dist=" + dist);
                sleep(atraso * 3);

                destacaLinha(1);
                int aux, pos;
                sleep(atraso * 2);

                destacaLinha(2);
                comp++;
                atualizaStats();
                sleep(atraso);
                while (dist > 0) {
                    atualizaVars("dist=" + dist);

                    destacaLinha(3);
                    comp++;
                    atualizaStats();
                    sleep(atraso);
                    for (int i = dist; i < tl; i++) {
                        destacaLinha(4);
                        pos = i;
                        atualizaVars("dist=" + dist + "  i=" + i + "  pos=" + pos);
                        sleep(atraso);

                        destacaLinha(5);
                        aux = valores[pos];
                        atualizaVars("dist=" + dist + "  i=" + i + "  pos=" + pos + "  aux=" + aux);
                        pintaBotao(pos, "#f9e2af");
                        sleep(atraso * 2);

                        destacaLinha(6);
                        comp++;
                        atualizaStats();
                        sleep(atraso);

                        if (pos >= dist) {
                            pintaBotao(pos - dist, "#cba6f7");
                            mostraLinha(pos - dist, pos, Color.web("#f38ba8"));
                            sleep(atraso * 2);
                        }

                        while (pos >= dist && aux < valores[pos - dist]) {
                            mostraLinha(pos - dist, pos, Color.web("#a6e3a1"));
                            sleep(atraso);

                            destacaLinha(7);

                            permuta(pos - dist, pos);
                            syncBotoes();

                            escondeLinha();

                            destacaLinha(8);
                            pos = pos - dist;
                            atualizaVars("dist=" + dist + "  i=" + i + "  pos=" + pos + "  aux=" + aux);
                            sleep(atraso);

                            for (int c = 0; c < tl; c++) pintaBotao(c, "#89b4fa");
                            if (pos < tl) pintaBotao(pos, "#f9e2af");

                            destacaLinha(6);
                            comp++;
                            atualizaStats();
                            sleep(atraso);

                            if (pos >= dist) {
                                pintaBotao(pos - dist, "#cba6f7");
                                mostraLinha(pos - dist, pos, Color.web("#f38ba8"));
                                sleep(atraso * 2);
                            }
                        }

                        if (pos >= dist) {
                            mostraLinha(pos - dist, pos, Color.web("#f38ba8"));
                            sleep(atraso);
                        }
                        escondeLinha();

                        destacaLinha(10);
                        syncBotoes();
                        sleep(atraso);

                        for (int c = 0; c < tl; c++) pintaBotao(c, "#89b4fa");

                        destacaLinha(3);
                        comp++;
                        atualizaStats();
                        sleep(atraso / 2);
                    }

                    destacaLinha(12);
                    dist = dist / 3;
                    atualizaVars("dist=" + dist);
                    sleep(atraso * 3);

                    destacaLinha(2);
                    comp++;
                    atualizaStats();
                    sleep(atraso);
                }

                destacaLinha(13);
                atualizaVars("Ordenado!");
                for (int c = 0; c < tl; c++) pintaBotao(c, "#a6e3a1");
                onFim.run();
                return null;
            }
        };
        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();
    }
}
