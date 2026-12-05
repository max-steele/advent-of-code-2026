package day3;

import java.io.*;
import java.util.*;

public class day3 {
  public static void main(String[] args) {
    ArrayList<String> gridLines = readFile("/Users/max/Documents/dev/advent-of-code-2026/day3/input.txt");

    char[][] grid = new char[gridLines.size()][gridLines.size()];
    for (int i = 0; i < gridLines.size(); i++) {
      grid[i] = gridLines.get(i).toCharArray();
    }

    System.out.println(numSquares(grid));
  }

  public static ArrayList<String> readFile(String filePath) {
    ArrayList<String> lines = new ArrayList<>();

    File file = new File(filePath);
    try (Scanner sc = new Scanner(file)) {
      while (sc.hasNext()) {
       lines.add(sc.next());
      }
    } catch (FileNotFoundException e) {
      e.printStackTrace();
    }

    return lines;
  }

  private static int numSquares(char[][] grid) {
    int total = 0;
    
    for (int i = 0; i < grid.length; i++) {
      for (int j = 0; j < grid[i].length; j++) {
        if (grid[i][j] == '#') {
          // part 1
          // total += numSquaresFrom(grid, j, i);
          
          // part 2
          total += numSquaresFromWithRotations(grid, i, j);
        }
      }
    }

    return total;
  }

  private static int numSquaresFrom(char[][] grid, int topLeftX, int topLeftY) {
    int total = 0;
    
    int bottomRightX = topLeftX + 1;
    int bottomRightY = topLeftY + 1;
    while (bottomRightX < grid.length && bottomRightY < grid.length) {
      if (grid[bottomRightY][bottomRightX] == '#') {
        // we have the top left and the bottom right,
        // so check for the bottom left and top right
        char bottomLeft = grid[bottomRightY][topLeftX];
        char topRight = grid[topLeftY][bottomRightX];
        if (bottomLeft == '#' && topRight == '#') {
          total++;
        }
      }

      bottomRightX++;
      bottomRightY++;
    }

    return total;
  }

  // where a square is like:
  // a . b
  // . . .
  // c . d
  private static int numSquaresFromWithRotations(char[][] grid, int aY, int aX) {    
    int total = 0;
    
    for (int bY = aY; bY < grid.length; bY++) {
      for (int bX = aX + 1; bX < grid[aY].length; bX++) {
        if (grid[bY][bX] == '.') continue;
        
        // a -> b slope
        int abRise = bY - aY;
        int abRun = bX - aX;

        // find d from b
        int dY = bY + abRun;
        int dX = bX - abRise;
        if (!inBounds(grid, dY, dX)) continue;
        char d = grid[dY][dX];
        if (d != '#') continue;

        // find c from d
        int cY = dY - abRise;
        int cX = dX - abRun;
        if (!inBounds(grid, cY, cX)) continue;
        char c = grid[cY][cX];
        if (c != '#') continue;

        total++;
      }
    }

    return total;
  }

  private static boolean inBounds(char[][] grid, int y, int x) {
    boolean yInBounds = y > -1 && y < grid.length;
    if (!yInBounds) return false;
    return x > -1 && x < grid[y].length;
  }
}