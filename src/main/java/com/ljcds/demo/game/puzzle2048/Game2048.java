package com.ljcds.demo.game.puzzle2048;

import java.util.Scanner;

public class Game2048 {
    public static void main(String[] args) {
        Board board = new Board();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to 2048!");
        System.out.println("Use W (Up), A (Left), S (Down), D (Right) to move. Press Q to quit.");

        while (true) {
            printBoard(board);
            if (board.hasWon()) {
                System.out.println("Congratulations! You've reached 2048!");
                // Continue playing? For now, we'll just stop or allow continuing.
                // Let's just print a message and continue until they can't move or Q.
            }
            if (board.isGameOver()) {
                System.out.println("Game Over! No more moves possible.");
                break;
            }

            System.out.print("Enter move: ");
            String input = scanner.hasNextLine() ? scanner.nextLine().trim().toUpperCase() : "Q";
            
            if (input.isEmpty()) continue;
            if (input.equals("Q")) {
                System.out.println("Thanks for playing!");
                break;
            }

            boolean moved = false;
            switch (input) {
                case "W": moved = board.moveUp(); break;
                case "A": moved = board.moveLeft(); break;
                case "S": moved = board.moveDown(); break;
                case "D": moved = board.moveRight(); break;
                default:
                    System.out.println("Invalid input! Use W, A, S, or D.");
                    continue;
            }

            if (moved) {
                board.addRandomTile();
            } else {
                System.out.println("Can't move in that direction!");
            }
        }
        scanner.close();
    }

    private static void printBoard(Board board) {
        System.out.println("-------------------------");
        System.out.println("Score: " + board.getScore());
        int[][] grid = board.getGrid();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                int tile = grid[i][j];
                if (tile == 0) {
                    System.out.print("|     ");
                } else {
                    System.out.printf("| %-4d", tile);
                }
            }
            System.out.println("|");
        }
        System.out.println("-------------------------");
    }
}
