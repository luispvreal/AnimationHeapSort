package org.example;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.Random;

public class Principal extends Application
{
    private AnchorPane pane;
    private Button botao_inicio;
    private Button[] vetBotoes;
    private int[] valores;
    private final int tl = 7;
    private Label vetValores;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage)
    {
        stage.setTitle("Trabalho de Pesquisa e Ordenacao - Heap Sort");
        pane = new AnchorPane();

        botao_inicio = new Button("Iniciar");
        botao_inicio.setLayoutX(372);
        botao_inicio.setLayoutY(320);
        botao_inicio.setMinWidth(50);
        botao_inicio.setMinHeight(25);
        botao_inicio.setFont(new Font(14));
        botao_inicio.setOnAction(e -> iniciarHeapSort());
        pane.getChildren().add(botao_inicio);

        vetValores = new Label();
        vetValores.setLayoutX(500);
        vetValores.setLayoutY(50);
        vetValores.setFont(new Font(16));
        pane.getChildren().add(vetValores);

        valores = new int[tl];
        vetBotoes = new Button[tl];

        double xInicial = 100;
        double yInicial = 200;
        double larguraBotao = 60;
        double alturaBotao = 60;
        double espacamento = 30;

        for (int i = 0; i < tl; i++)
        {
            valores[i] = (int) (Math.random() * (50 - 1 + 1)) + 1;
            Button b = new Button(String.valueOf(valores[i]));
            b.setLayoutX(xInicial + i * (larguraBotao + espacamento));
            b.setLayoutY(yInicial);
            b.setMinWidth(larguraBotao);
            b.setMinHeight(alturaBotao);
            b.setFont(new Font(18));
            b.setStyle(" -fx-border-color: black;");
            vetBotoes[i] = b;
            pane.getChildren().add(b);
        }
        Scene scene = new Scene(pane, 800, 600);
        stage.setScene(scene);
        stage.show();
        atualizarVetor();
    }

    private void atualizarVetor()
    {
        StringBuilder sb = new StringBuilder("Vet: ");
        for (int i = 0; i < valores.length; i++)
        {
            sb.append("[").append(valores[i]).append("] ");
            if (i < valores.length - 1)
                sb.append(" ");
        }
        Platform.runLater(() -> vetValores.setText(sb.toString()));
    }

    private void animarPermutacao(int i, int j) throws InterruptedException
    {
        Button bi = vetBotoes[i], bj = vetBotoes[j];
        double distX = bj.getLayoutX() - bi.getLayoutX(), stepX = 3;
        long sleepMs = 30, delayMs = 500;
        int passos = (int) (distX / stepX);

        if (i > j)
        {
            int tmp = i;
            i = j;
            j = tmp;
        }

        for (int k = 0; k < passos; k++)
        {
            Button finalBi = bi;
            Button finalBj = bj;
            Platform.runLater(() -> finalBi.setLayoutX(finalBi.getLayoutX() + stepX));
            Platform.runLater(() -> finalBj.setLayoutX(finalBj.getLayoutX() - stepX));
            Thread.sleep(sleepMs);
        }
        Thread.sleep(delayMs);
    }

    private void trocarComAnimacao(int i, int j) throws InterruptedException
    {
        int auxV;

        Platform.runLater(() -> {
            vetBotoes[i].setStyle("-fx-background-color: #FFD700; -fx-border-color: black;");
            vetBotoes[j].setStyle("-fx-background-color: #FFD700; -fx-border-color: black;");
        });

        Thread.sleep(50);
        animarPermutacao(i, j);
        auxV = valores[i];
        valores[i] = valores[j];
        valores[j] = auxV;

        Button auxB = vetBotoes[i];
        vetBotoes[i] = vetBotoes[j];
        vetBotoes[j] = auxB;
        atualizarVetor();
        Thread.sleep(800);
    }

    private void heap_sort() {
        int tl2 = tl, pai, f2, f1, maiorf;
        try
        {
            while (tl2 > 1)
            {
                for (pai = tl2 / 2 - 1; pai >= 0; pai--)
                {
                    f1 = pai * 2 + 1;
                    f2 = f1 + 1;
                    maiorf = f1;

                    if (f2 < tl2 && valores[f2] > valores[f1])
                        maiorf = f2;

                    if (valores[maiorf] > valores[pai])
                        trocarComAnimacao(pai, maiorf);
                }
                tl2--;
                int pos = tl2;
                trocarComAnimacao(0, tl2);
                Platform.runLater(() -> vetBotoes[pos].setStyle("-fx-background-color: limegreen; -fx-border-color: black;"));
                atualizarVetor();
            }
        }
        catch (InterruptedException e)
        {
            e.printStackTrace();
        }
    }

    private void iniciarHeapSort()
    {
        botao_inicio.setDisable(true);
        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call()
            {
                heap_sort();
                Platform.runLater(() -> {
                    for (Button b : vetBotoes) {
                        b.setStyle("-fx-background-color: limegreen; -fx-border-color: black;");
                    }
                });
                return null;
            }
        };
        Thread th = new Thread(task);
        th.setDaemon(true);
        th.start();
    }
}

