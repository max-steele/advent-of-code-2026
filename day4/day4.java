package day4;

import day3.FileReader;

import java.util.*;

public class day4 {
  public static void main(String[] args) {
    FileReader fr = new FileReader(4, "input.txt");
    ArrayList<String> barcodes = fr.readFile();

    int total = 0;
    for (String barcode : barcodes) {
      total += numInstructions(barcode);
    }
    System.out.println(total);
  }

  // o??v???y (length 8)
  // opt[0] = 1 (o -> o)
  // opt[1] = 1 (o? -> o)
  // opt[2] = 1 (o?? -> o) 
  // opt[3] = 2 (o??v -> ov)
  // opt[4] = 2 (o??v? -> ov)
  // opt[5] = 2 (o??v?? -> ov)
  // opt[6] = 2 (o??v??? -> ov)
  // opt[7] = 5 (o??v???y -> o??vy)

  // opt[i] = longest repeating subsequence in the first i + 1 characters
  private static int numInstructions(String barcode) {
    String[] opt = new String[barcode.length()];

    for (int i = 0; i < barcode.length(); i++) {
      if (i == 0) {
        opt[i] = barcode.substring(0, i + 1);
        continue;
      }

      String prev = opt[i - 1];
      char cur = barcode.charAt(i);
      
      if (cur == '?') {
        opt[i] = prev;
      } else {

      }
    }

    return opt[barcode.length() - 1].length();
  }
}
