import java.util.HashMap;
import java.util.Map;

class Node {
  String name;
  Node parent;
  int profit;

  public Node(String name) {
    this.name = name;
    this.parent = null;
    this.profit = 0;
  }
}

class Solution {
  public int[] solution(String[] enroll, String[] referral, String[] seller, int[] amount) {
    Map<String, Node> nodes = new HashMap<>();
    for (int i = 0; i < enroll.length; i++) {
      String name = enroll[i];
      String referrer = referral[i];
      Node node = new Node(name);
      nodes.put(name, node);
      if (!referrer.equals("-")) {
        Node parentNode = nodes.get(referrer);
        node.parent = parentNode;
      }
    }

    for (int i = 0; i < seller.length; i++) {
      String name = seller[i];
      int profit = amount[i] * 100;
      Node node = nodes.get(name);
      while (node != null && profit > 0) {
        int commission = profit / 10;
        node.profit += profit - commission;
        profit = commission;
        node = node.parent;
      }
    }

    int[] answer = new int[enroll.length];
    for (int i = 0; i < enroll.length; i++) {
      answer[i] = nodes.get(enroll[i]).profit;
    }
    return answer;
  }
}