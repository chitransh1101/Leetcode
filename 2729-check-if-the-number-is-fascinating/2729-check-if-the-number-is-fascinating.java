class Solution {
  public boolean isFascinating(int n) {
    String s = "" + n + (2*n) + (3*n);
    char[] a = s.toCharArray(); Arrays.sort(a);
    return new String(a).equals("123456789");
  }
}