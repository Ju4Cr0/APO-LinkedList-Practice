package model;

import java.util.List;
import java.util.Set;

public class Board {
    private int rows;
    private int cols;
    private Set<Position> walls;
    private Set<Position> goals;

    public Board(int rows, int cols, Set<Position> walls, Set<Position> goals) {
        this.rows = rows;
        this.cols = cols;
        this.walls = walls;
        this.goals = goals;
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public Set<Position> getWalls() {
        return walls;
    }

    public Set<Position> getGoals() {
        return goals;
    }

    public boolean isInside(Position position) {
        return false;
    }

    public boolean isWall(Position position) {
        return false;
    }

    public boolean isGoal(Position position) {
        return false;
    }

    public boolean hasBox(Position position, List<Box> boxes) {
        return false;
    }
}