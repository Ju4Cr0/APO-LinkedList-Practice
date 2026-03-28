package model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class GameModelTest {

    private Board createEmptyBoard(int rows, int cols) {
        Set<Position> walls = new HashSet<>();
        Set<Position> goals = new HashSet<>();
        return new Board(rows, cols, walls, goals);
    }

    private Board createBoardWithWall(int rows, int cols, Position wall) {
        Set<Position> walls = new HashSet<>();
        walls.add(wall);
        Set<Position> goals = new HashSet<>();
        return new Board(rows, cols, walls, goals);
    }

    private Board createBoardWithGoal(int rows, int cols, Position goal) {
        Set<Position> walls = new HashSet<>();
        Set<Position> goals = new HashSet<>();
        goals.add(goal);
        return new Board(rows, cols, walls, goals);
    }

    @Test
    public void moveRightShouldUpdatePlayerPositionWhenTargetCellIsFree() {
        // Arrange
        Board board = createEmptyBoard(5, 5);
        Player player = new Player(new Position(2, 2));
        List<Box> boxes = new ArrayList<>();
        GameModel gameModel = new GameModel(board, player, boxes);

        // Act
        boolean result = gameModel.move(Direction.RIGHT);

        // Assert
        assertTrue(result);
        assertEquals(2, gameModel.getPlayer().getPosition().getRow());
        assertEquals(3, gameModel.getPlayer().getPosition().getCol());
        assertEquals(1, gameModel.getMoveCount());
        assertEquals(0, gameModel.getPushCount());
    }

    @Test
    public void moveLeftShouldFailWhenThereIsAWall() {
        // Arrange
        Board board = createBoardWithWall(5, 5, new Position(2, 1));
        Player player = new Player(new Position(2, 2));
        List<Box> boxes = new ArrayList<>();
        GameModel gameModel = new GameModel(board, player, boxes);

        // Act
        boolean result = gameModel.move(Direction.LEFT);

        // Assert
        assertFalse(result);
        assertEquals(2, gameModel.getPlayer().getPosition().getRow());
        assertEquals(2, gameModel.getPlayer().getPosition().getCol());
        assertEquals(0, gameModel.getMoveCount());
        assertEquals(0, gameModel.getPushCount());
    }

    @Test
    public void moveUpShouldFailWhenTargetCellIsOutsideBoard() {
        // Arrange
        Board board = createEmptyBoard(5, 5);
        Player player = new Player(new Position(0, 2));
        List<Box> boxes = new ArrayList<>();
        GameModel gameModel = new GameModel(board, player, boxes);

        // Act
        boolean result = gameModel.move(Direction.UP);

        // Assert
        assertFalse(result);
        assertEquals(0, gameModel.getPlayer().getPosition().getRow());
        assertEquals(2, gameModel.getPlayer().getPosition().getCol());
        assertEquals(0, gameModel.getMoveCount());
        assertEquals(0, gameModel.getPushCount());
    }

    @Test
    public void moveRightShouldPushBoxWhenNextCellAfterBoxIsFree() {
        // Arrange
        Board board = createEmptyBoard(5, 5);
        Player player = new Player(new Position(2, 1));
        List<Box> boxes = new ArrayList<>();
        boxes.add(new Box(new Position(2, 2)));
        GameModel gameModel = new GameModel(board, player, boxes);

        // Act
        boolean result = gameModel.move(Direction.RIGHT);

        // Assert
        assertTrue(result);
        assertEquals(2, gameModel.getPlayer().getPosition().getRow());
        assertEquals(2, gameModel.getPlayer().getPosition().getCol());
        assertEquals(2, gameModel.getBoxes().get(0).getPosition().getRow());
        assertEquals(3, gameModel.getBoxes().get(0).getPosition().getCol());
        assertEquals(1, gameModel.getMoveCount());
        assertEquals(1, gameModel.getPushCount());
    }

    @Test
    public void moveRightShouldFailWhenBoxCannotBePushedBecauseOfWall() {
        // Arrange
        Board board = createBoardWithWall(5, 5, new Position(2, 3));
        Player player = new Player(new Position(2, 1));
        List<Box> boxes = new ArrayList<>();
        boxes.add(new Box(new Position(2, 2)));
        GameModel gameModel = new GameModel(board, player, boxes);

        // Act
        boolean result = gameModel.move(Direction.RIGHT);

        // Assert
        assertFalse(result);
        assertEquals(2, gameModel.getPlayer().getPosition().getRow());
        assertEquals(1, gameModel.getPlayer().getPosition().getCol());
        assertEquals(2, gameModel.getBoxes().get(0).getPosition().getRow());
        assertEquals(2, gameModel.getBoxes().get(0).getPosition().getCol());
        assertEquals(0, gameModel.getMoveCount());
        assertEquals(0, gameModel.getPushCount());
    }

    @Test
    public void moveRightShouldFailWhenBoxCannotBePushedBecauseAnotherBoxBlocksTheWay() {
        // Arrange
        Board board = createEmptyBoard(5, 5);
        Player player = new Player(new Position(2, 1));
        List<Box> boxes = new ArrayList<>();
        boxes.add(new Box(new Position(2, 2)));
        boxes.add(new Box(new Position(2, 3)));
        GameModel gameModel = new GameModel(board, player, boxes);

        // Act
        boolean result = gameModel.move(Direction.RIGHT);

        // Assert
        assertFalse(result);
        assertEquals(2, gameModel.getPlayer().getPosition().getRow());
        assertEquals(1, gameModel.getPlayer().getPosition().getCol());
        assertEquals(2, gameModel.getBoxes().get(0).getPosition().getRow());
        assertEquals(2, gameModel.getBoxes().get(0).getPosition().getCol());
        assertEquals(2, gameModel.getBoxes().get(1).getPosition().getRow());
        assertEquals(3, gameModel.getBoxes().get(1).getPosition().getCol());
        assertEquals(0, gameModel.getMoveCount());
        assertEquals(0, gameModel.getPushCount());
    }

    @Test
    public void isVictoryShouldReturnTrueWhenAllBoxesAreOnGoals() {
        // Arrange
        Board board = createBoardWithGoal(5, 5, new Position(2, 2));
        Player player = new Player(new Position(1, 1));
        List<Box> boxes = new ArrayList<>();
        boxes.add(new Box(new Position(2, 2)));
        GameModel gameModel = new GameModel(board, player, boxes);

        // Act
        boolean result = gameModel.isVictory();

        // Assert
        assertTrue(result);
    }

    @Test
    public void isVictoryShouldReturnFalseWhenAtLeastOneBoxIsNotOnGoal() {
        // Arrange
        Board board = createBoardWithGoal(5, 5, new Position(2, 2));
        Player player = new Player(new Position(1, 1));
        List<Box> boxes = new ArrayList<>();
        boxes.add(new Box(new Position(2, 3)));
        GameModel gameModel = new GameModel(board, player, boxes);

        // Act
        boolean result = gameModel.isVictory();

        // Assert
        assertFalse(result);
    }

    @Test
    public void undoShouldRestorePreviousStateAfterValidMove() {
        // Arrange
        Board board = createEmptyBoard(5, 5);
        Player player = new Player(new Position(2, 2));
        List<Box> boxes = new ArrayList<>();
        GameModel gameModel = new GameModel(board, player, boxes);
        gameModel.move(Direction.RIGHT);

        // Act
        gameModel.undo();

        // Assert
        assertEquals(2, gameModel.getPlayer().getPosition().getRow());
        assertEquals(2, gameModel.getPlayer().getPosition().getCol());
        assertEquals(0, gameModel.getMoveCount());
        assertEquals(0, gameModel.getPushCount());
    }

    @Test
    public void undoShouldRestorePreviousStateAfterBoxPush() {
        // Arrange
        Board board = createEmptyBoard(5, 5);
        Player player = new Player(new Position(2, 1));
        List<Box> boxes = new ArrayList<>();
        boxes.add(new Box(new Position(2, 2)));
        GameModel gameModel = new GameModel(board, player, boxes);
        gameModel.move(Direction.RIGHT);

        // Act
        gameModel.undo();

        // Assert
        assertEquals(2, gameModel.getPlayer().getPosition().getRow());
        assertEquals(1, gameModel.getPlayer().getPosition().getCol());
        assertEquals(2, gameModel.getBoxes().get(0).getPosition().getRow());
        assertEquals(2, gameModel.getBoxes().get(0).getPosition().getCol());
        assertEquals(0, gameModel.getMoveCount());
        assertEquals(0, gameModel.getPushCount());
    }

    @Test
    public void undoShouldDoNothingWhenThereIsNoPreviousMove() {
        // Arrange
        Board board = createEmptyBoard(5, 5);
        Player player = new Player(new Position(2, 2));
        List<Box> boxes = new ArrayList<>();
        GameModel gameModel = new GameModel(board, player, boxes);

        // Act
        gameModel.undo();

        // Assert
        assertEquals(2, gameModel.getPlayer().getPosition().getRow());
        assertEquals(2, gameModel.getPlayer().getPosition().getCol());
        assertEquals(0, gameModel.getMoveCount());
        assertEquals(0, gameModel.getPushCount());
    }

    @Test
    public void invalidMoveShouldNotChangePlayerPositionOrCounters() {
        // Arrange
        Board board = createBoardWithWall(5, 5, new Position(2, 3));
        Player player = new Player(new Position(2, 2));
        List<Box> boxes = new ArrayList<>();
        GameModel gameModel = new GameModel(board, player, boxes);

        // Act
        boolean result = gameModel.move(Direction.RIGHT);

        // Assert
        assertFalse(result);
        assertEquals(2, gameModel.getPlayer().getPosition().getRow());
        assertEquals(2, gameModel.getPlayer().getPosition().getCol());
        assertEquals(0, gameModel.getMoveCount());
        assertEquals(0, gameModel.getPushCount());
    }
}
