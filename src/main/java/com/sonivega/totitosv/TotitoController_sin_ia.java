package com.sonivega.totitosv;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;

import java.io.IOException;

public class TotitoController_sin_ia {
    @FXML
    private Pane panel00,panel01, panel02;
    @FXML
    private Pane panel10,panel11, panel12;
    @FXML
    private Pane panel20,panel21, panel22;

    @FXML
    private Line lineaCruzada1,lineaCruzada2;

    @FXML
    private Line lineaAncho1,lineaAncho2,lineaAncho3;

    @FXML
    private Line lineaAlto1,lineaAlto2,lineaAlto3;

    @FXML
    private Button btnReset;

    private boolean turnoPlayer = false;
    private char player1 = 'X';
    private char player2 = 'O';

    private char playerWin = ' ';
    private boolean ganador = false;

    char[] board = {
            ' ', ' ', ' ',
            ' ', ' ', ' ',
            ' ', ' ', ' '
    };


    @FXML
    public void initialize() throws IOException {

        actionClickData(panel00,0);
        actionClickData(panel01,1);
        actionClickData(panel02,2);

        actionClickData(panel10,3);
        actionClickData(panel11,4);
        actionClickData(panel12,5);

        actionClickData(panel20,6);
        actionClickData(panel21,7);
        actionClickData(panel22,8);

        btnReset.setOnMouseClicked(mouseEvent -> {
            board = new char[]{
                    ' ', ' ', ' ',
                    ' ', ' ', ' ',
                    ' ', ' ', ' '
            };
            ganador = false;
            playerWin = ' ';
            clearLineWinner();
            clearPanels();
        });

    }

    private void actionClickData(Pane pane,int pos){
        pane.setOnMouseClicked(event -> {
            if (pane.getChildren().isEmpty() && !ganador) {
                pane.getChildren().add(turnoPlayer ? loadEquis() : loadCirculo());

                char player = turnoPlayer ? player1 : player2;
                board[pos] = player;

                boolean win = checkWinner(board,player);
                if (win){
                    playerWin = player;
                    ganador = win;
                    System.out.println("Player:"+player+ "Gano");
                }

                turnoPlayer = !turnoPlayer;
            }
        });
    }

    private Parent loadEquis() {
        try {
            FXMLLoader loader = new FXMLLoader(TotitoController_sin_ia.class.getResource("equisItem.fxml"));
            return loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private Parent loadCirculo() {
        try {
            FXMLLoader loader = new FXMLLoader(TotitoController_sin_ia.class.getResource("circuloItem.fxml"));
            return loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void clearLineWinner(){
        lineaCruzada1.setVisible(false);
        lineaCruzada2.setVisible(false);

        lineaAncho1.setVisible(false);
        lineaAncho2.setVisible(false);
        lineaAncho3.setVisible(false);

        lineaAlto1.setVisible(false);
        lineaAlto2.setVisible(false);
        lineaAlto3.setVisible(false);
    }

    private void clearPanels(){
        panel00.getChildren().retainAll();
        panel01.getChildren().retainAll();
        panel02.getChildren().retainAll();
        panel10.getChildren().retainAll();
        panel11.getChildren().retainAll();
        panel12.getChildren().retainAll();

        panel20.getChildren().retainAll();
        panel21.getChildren().retainAll();
        panel22.getChildren().retainAll();

    }

    public void lineWinnner(int pos){
        Line line =
                pos == 0 ? lineaAncho1 :
                pos == 1 ? lineaAncho2 :
                pos == 2 ? lineaAncho3 :
                pos == 3 ? lineaAlto1 :
                pos == 4 ? lineaAlto2 :
                pos == 5 ? lineaAlto3 :
                pos == 6 ? lineaCruzada1 :
                pos == 7 ? lineaCruzada2 : null;

        if (line != null) {
            line.setVisible(true);
        }
    }

    public boolean checkWinner(char[] board, char player) {
        int[][] winPositions = {
                {0,1,2}, {3,4,5}, {6,7,8},
                {0,3,6}, {1,4,7}, {2,5,8},
                {0,4,8}, {2,4,6}
        };
        int cont = -1;
        for (int[] pos : winPositions) {
            cont ++;
            if (board[pos[0]] == player &&
                    board[pos[1]] == player &&
                    board[pos[2]] == player) {
                lineWinnner(cont);
                return true;
            }
        }
        return false;
    }

}
