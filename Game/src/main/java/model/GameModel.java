package model;

import java.util.List;
import java.util.Stack;

public class GameModel {
    private Board board;
    private Player player;
    private List<Box> boxes;
    private int moveCount;
    private int pushCount;
    private Stack<GameState> history;

    public GameModel(Board board, Player player, List<Box> boxes) {
        this.board = board;
        this.player = player;
        this.boxes = boxes;
        this.moveCount = 0;
        this.pushCount = 0;
        this.history = new Stack<>();
    }

    public boolean move(Direction direction) {
        return false;
    }

    public void undo() {
    }

    public boolean isVictory() {
        return false;
    }

    public Board getBoard() {
        return board;
    }

    public Player getPlayer() {
        return player;
    }

    public List<Box> getBoxes() {
        return boxes;
    }

    public int getMoveCount() {
        return moveCount;
    }

    public int getPushCount() {
        return pushCount;
    }
}