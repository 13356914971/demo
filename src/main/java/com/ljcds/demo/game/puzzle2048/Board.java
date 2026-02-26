package com.ljcds.demo.game.puzzle2048;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Board {
    private final int size = 4;
    private int[][] grid;
    private final Random random = new Random();
    private int score = 0;

    public Board() {
        grid = new int[size][size];
        addRandomTile();
        addRandomTile();
    }

    public int[][] getGrid() {
        return grid;
    }

    public int getScore() {
        return score;
    }

    public void addRandomTile() {
        List<int[]> emptyTiles = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (grid[i][j] == 0) {
                    emptyTiles.add(new int[]{i, j});
                }
            }
        }
        if (!emptyTiles.isEmpty()) {
            int[] tile = emptyTiles.get(random.nextInt(emptyTiles.size()));
            grid[tile[0]][tile[1]] = random.nextInt(10) == 0 ? 4 : 2;
        }
    }

    public boolean moveLeft() {
        boolean moved = false;
        for (int i = 0; i < size; i++) {
            int[] row = grid[i];
            int[] newRow = slideAndMerge(row);
            if (!Arrays.equals(row, newRow)) {
                grid[i] = newRow;
                moved = true;
            }
        }
        return moved;
    }

    public boolean moveRight() {
        reverseRows();
        boolean moved = moveLeft();
        reverseRows();
        return moved;
    }

    public boolean moveUp() {
        transpose();
        boolean moved = moveLeft();
        transpose();
        return moved;
    }

    public boolean moveDown() {
        transpose();
        boolean moved = moveRight();
        transpose();
        return moved;
    }

    private int[] slideAndMerge(int[] row) {
        int[] result = new int[size];
        int target = 0;
        for (int i = 0; i < size; i++) {
            if (row[i] != 0) {
                if (result[target] == 0) {
                    result[target] = row[i];
                } else if (result[target] == row[i]) {
                    result[target] *= 2;
                    score += result[target];
                    target++;
                } else {
                    target++;
                    result[target] = row[i];
                }
            }
        }
        return result;
    }

    private void reverseRows() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size / 2; j++) {
                int temp = grid[i][j];
                grid[i][j] = grid[i][size - 1 - j];
                grid[i][size - 1 - j] = temp;
            }
        }
    }

    private void transpose() {
        int[][] newGrid = new int[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                newGrid[j][i] = grid[i][j];
            }
        }
        grid = newGrid;
    }

    public boolean isGameOver() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (grid[i][j] == 0) return false;
                if (i < size - 1 && grid[i][j] == grid[i + 1][j]) return false;
                if (j < size - 1 && grid[i][j] == grid[i][j + 1]) return false;
            }
        }
        return true;
    }

    public boolean hasWon() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (grid[i][j] >= 2048) return true;
            }
        }
        return false;
    }

    // For testing
    public void setGrid(int[][] grid) {
        this.grid = grid;
    }
}
