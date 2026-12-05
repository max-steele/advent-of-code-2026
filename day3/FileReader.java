package day3;

import java.io.*;
import java.util.*;

public class FileReader {
  private File file;

  public FileReader(int day, String fileName) {
    this.file = new File("/Users/max/Documents/dev/advent-of-code-2026/day" + day + "/" + fileName);
  }

  public ArrayList<String> readFile() {
    ArrayList<String> lines = new ArrayList<>();

    try (Scanner sc = new Scanner(this.file)) {
      while (sc.hasNext()) {
       lines.add(sc.next());
      }
    } catch (FileNotFoundException e) {
      e.printStackTrace();
    }

    return lines;
  }
}
