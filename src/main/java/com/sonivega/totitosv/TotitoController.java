package com.sonivega.totitosv;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;
import org.kordamp.bootstrapfx.scene.layout.Panel;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TotitoController {
    @FXML
    private Pane panel00, panel01, panel02;
    @FXML
    private Pane panel10, panel11, panel12;
    @FXML
    private Pane panel20, panel21, panel22;

    @FXML
    private Line lineaCruzada1, lineaCruzada2;

    @FXML
    private Line lineaAncho1, lineaAncho2, lineaAncho3;

    @FXML
    private Line lineaAlto1, lineaAlto2, lineaAlto3;
    @FXML
    private Label lbwin;

    @FXML
    private Button btnReset;

    private boolean turnoIa = false;
    private char human = 'X';
    private char ai = 'O';

    private char playerWin = ' ';
    private boolean ganador = false;

    char[] board = {
            ' ', ' ', ' ',
            ' ', ' ', ' ',
            ' ', ' ', ' '
    };
    private Map<String, Integer> memoryBadMoves = new HashMap<>();
    private List<String> currentGameStates = new ArrayList<>();


    @FXML
    public void initialize() throws IOException {
        lbwin.setText("");
        loadMemoryFromFile();

        for (int i = 0; i < 9; i++) {
           Pane p = getPaneByIndex(i);
           actionClickData(p, i);
        }

        empiezaJugar(turnoIa);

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
            empiezaJugar(turnoIa);
            lbwin.setText("");
        });

    }


    private void actionClickData(Pane pane, int pos) {
        pane.setOnMouseClicked(event -> {

            if (!pane.getChildren().isEmpty() || ganador) return;
            // HUMANO JUEGA
            pane.getChildren().add(loadEquis());
            board[pos] = human;

            if (checkWinnerLogic(board, human)) {
                ganador = true;
                playerWin = human;
                learnFromLoss();

                lbwin.setText("Ganaste!!!");
                System.out.println("Ganaste!!!");
                return;
            }

            empiezaJugar(true);

        });
    }

    private void empiezaJugar(boolean ia) {
        if (ia) {
            if (isFull(board)) return;

            // IA JUEGA
            int aiMove = bestMove();
            board[aiMove] = ai;

            getPaneByIndex(aiMove).getChildren().add(loadCirculo());

            if (checkWinnerLogic(board, ai)) {
                ganador = true;
                playerWin = ai;
                System.out.println("IA ganó");
                lbwin.setText("Perdiste !!");
            }
        }
    }

    private boolean isFull(char[] board) {
        for (char c : board) {
            if (c == ' ') return false;
        }
        return true;
    }

    private Pane getPaneByIndex(int index) {
        return switch (index) {
            case 0 -> panel00;
            case 1 -> panel01;
            case 2 -> panel02;
            case 3 -> panel10;
            case 4 -> panel11;
            case 5 -> panel12;
            case 6 -> panel20;
            case 7 -> panel21;
            case 8 -> panel22;
            default -> null;
        };
    }


    private Parent loadEquis() {
        try {
            FXMLLoader loader = new FXMLLoader(TotitoController.class.getResource("equisItem.fxml"));
            return loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private Parent loadCirculo() {
        try {
            FXMLLoader loader = new FXMLLoader(TotitoController.class.getResource("circuloItem.fxml"));
            return loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void clearLineWinner() {
        lineaCruzada1.setVisible(false);
        lineaCruzada2.setVisible(false);

        lineaAncho1.setVisible(false);
        lineaAncho2.setVisible(false);
        lineaAncho3.setVisible(false);

        lineaAlto1.setVisible(false);
        lineaAlto2.setVisible(false);
        lineaAlto3.setVisible(false);
    }

    private void clearPanels() {
        for (int i = 0; i < 9; i++) {
            getPaneByIndex(i).getChildren().retainAll();
        }
    }

    public void lineWinnner(int pos) {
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

    public boolean checkWinnerLogic(char[] board, char player) {
        int[][] winPositions = {
                {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
                {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
                {0, 4, 8}, {2, 4, 6}
        };
        int cont = -1;
        for (int[] pos : winPositions) {
            cont++;
            if (board[pos[0]] == player &&
                    board[pos[1]] == player &&
                    board[pos[2]] == player) {
                lineWinnner(cont);
                return true;
            }
        }
        return false;
    }

    private boolean checkWinner(char[] board, char player) {
        int[][] winPositions = {
                {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
                {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
                {0, 4, 8}, {2, 4, 6}
        };

        for (int[] pos : winPositions) {
            if (board[pos[0]] == player &&
                    board[pos[1]] == player &&
                    board[pos[2]] == player) {
                return true;
            }
        }
        return false;
    }


    // ia aprendiz
    private String boardToString() {
        return new String(board);
    }

    private int bestMove() {

        String stateBeforeMove = boardToString();

        int bestScore = Integer.MIN_VALUE;
        int move = -1;

        for (int i = 0; i < 9; i++) {
            if (board[i] == ' ') {

                if (memoryBadMoves.containsKey(stateBeforeMove)
                        && memoryBadMoves.get(stateBeforeMove) == i) {
                    continue;
                }

                board[i] = ai;
                int score = minimax(0, false);
                board[i] = ' ';

                if (score > bestScore) {
                    bestScore = score;
                    move = i;
                } else if (score == bestScore) {
                    if (Math.random() < 0.3) {
                        move = i;
                    }
                }

            }
        }

        currentGameStates.add(stateBeforeMove + "|" + move);

        return move;
    }

    private int minimax(int depth, boolean isMaximizing) {

        if (checkWinner(board, ai)) return 10 - depth;
        if (checkWinner(board, human)) return depth - 10;
        if (isFull(board)) return 0;

        if (depth == 2) return 0;

        if (isMaximizing) {

            int bestScore = Integer.MIN_VALUE;

            for (int i = 0; i < 9; i++) {
                if (board[i] == ' ') {
                    board[i] = ai;
                    int score = minimax(depth + 1, false);
                    board[i] = ' ';
                    bestScore = Math.max(score, bestScore);
                }
            }

            return bestScore;

        } else {

            int bestScore = Integer.MAX_VALUE;

            for (int i = 0; i < 9; i++) {
                if (board[i] == ' ') {
                    board[i] = human;
                    int score = minimax(depth + 1, true);
                    board[i] = ' ';
                    bestScore = Math.min(score, bestScore);
                }
            }

            return bestScore;
        }
    }

    private void learnFromLoss() {

        if (currentGameStates.isEmpty()) return;

        String lastStateMove = currentGameStates.get(currentGameStates.size() - 1);

        String[] parts = lastStateMove.split("\\|");
        String state = parts[0];
        int move = Integer.parseInt(parts[1]);

        memoryBadMoves.put(state, move);

        saveMemoryToFile();
        currentGameStates.clear();
    }


    private void saveMemoryToFile() {
        try {
            FileWriter writer = new FileWriter("memory.txt");

            for (Map.Entry<String, Integer> entry : memoryBadMoves.entrySet()) {
                writer.write(entry.getKey() + "," + entry.getValue() + "\n");
            }

            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadMemoryFromFile() {

        try {
            File file = new File("memory.txt");
            if (!file.exists()) return;

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                memoryBadMoves.put(parts[0], Integer.parseInt(parts[1]));
            }

            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
