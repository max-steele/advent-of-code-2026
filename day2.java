import java.util.*;

public class day2 {
  static final Map<Character, Integer> colorCounts = new HashMap<>();
  static final String pattern = "roygbv";
  static final String input = "brrgoooogrovgvrovoobovrrorogbbvbovrvvoobgvobrvorgbvorgbvooorrbbvbboorvrbrbbgoogorvogrgvvobvbovogvrogooobbgoggroorrobrvobvbborbboovobvgvgvobovrrovvgggrorobvrggorgoggrrovobgrborrorggrgvoborrbggvorgvgooobooogbrrgvvvgbovvbgrgobrvvogbrvvoggvgogbogbogvbrvorbvorvoobobvgobvgbvrgorbobrogggrgogovrobbrgrgrgogbgogvovbvboorgbvgbvvbogvrgggvorvoggvbrrrrgbvbgbboobborbovgogvoobgbgrborgooogvvrrbvovobbvgvgvbovovgbrvbggvrogrovvbgbvbgobobbrbrorrbobvbbgorogggoggggovrbbobvvrvvbbrogobgvrvrbrvgvvggoorrbbogbvrrrbbogrggoborgrobvoobbgvbgbgogvvbvbvbvrrvorbrbbbggvgbggggbvobobogrvvbrgrobvvgoggbbvrgbbrogrooobvoogoovbvovbvobovbgoobvogvovborvrvrorgooorbogggoooggogbrvvgovrbbvborovbbvrrbvvgoggrgvoggbrbobgoggorgbgvgggooovooroorobgooggbobogvoooggogorggorgovgovgoboooggbgoggbgogobrggrovgbrovrgvovvvorogoobgovbrvvogbvbrgborooogrbbovgrbborvorgvgbbooogrvgborvbgvvvrrboorggoggrorogbvroggobovvgbgvvbgrvrobovvrggbovvvrobboogovvgbgogvgbbgobbbbgbg";
  
  public static void main(String[] args) {
    System.out.println(distance());
  }
  
  private static int distance() {
      int total = 0;

      // count the number of each color is in the input
      for (char color : input.toCharArray()) {
        colorCounts.put(color, colorCounts.getOrDefault(colorCounts, 0) + 1);
      }

      char cur = 'r';
      for (int i = 0; i < input.length(); i++) {
        // part 1
        // char next = input.charAt(i);

        // part 2
        char next = getNext(cur);

        total += distanceTo(cur, next);
        cur = next;
      }

      return total;
  }

  private static char getNext(char cur) {
    int i = pattern.indexOf(cur); // 0
    for (int j = 0; j < pattern.length(); j++) {
      char c = pattern.charAt(i);
      if (colorCounts.containsKey(c)) {
        colorCounts.put(c, colorCounts.get(c) - 1);
        if (colorCounts.get(c) == 0) {
          colorCounts.remove(c);
        }
        return c;
      }
      i--;
      if (i < 0) i = pattern.length() - 1;
    }
    return 'o';
  }

  private static int distanceTo(char cur, char next) {
      if (cur == next) return pattern.length();
      
      int nextIndex = pattern.indexOf(next);
      int curIndex = pattern.indexOf(cur);

      if (curIndex > nextIndex) {
        return (pattern.length() - curIndex) + nextIndex;
      } else {
        return nextIndex - curIndex;
      }
  }
}