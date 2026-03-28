package model;

import java.util.ArrayList;
import java.util.List;

public class GameState {
    private Position playerPosition;
    private List<Position> boxPositions;
    private int moveCount;
    private int pushCount;

    public GameState(Position playerPosition, List<Position> boxPositions, int moveCount, int pushCount) {
        this.playerPosition = playerPosition;
        this.boxPositions = boxPositions;
        this.moveCount = moveCount;
        this.pushCount = pushCount;
    }

    public Position getPlayerPosition() {
        return playerPosition;
    }

    public List<Position> getBoxPositions() {
        return boxPositions;
    }

    public int getMoveCount() {
        return moveCount;
    }

    public int getPushCount() {
        return pushCount;
    }

    public static List<Position> copyPositions(List<Box> boxes) {
        List<Position> copy = new ArrayList<>();
        for (Box box : boxes) {
            copy.add(box.getPosition().copy());
        }
        return copy;
    }
}