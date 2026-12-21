class Solution {
  public int finalValueAfterOperations(String[] ops) {
    int x = 0;
    for (String o : ops) x += (o.charAt(1) == '+') ? 1 : -1;
    return x;
  }
}