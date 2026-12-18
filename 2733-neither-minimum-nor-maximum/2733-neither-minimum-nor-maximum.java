class Solution {
  public int findNonMinOrMax(int[] nums) {
    if (nums.length < 3) return -1;
    int[] a = new int[]{nums[0], nums[1], nums[2]}; Arrays.sort(a); return a[1];
  }
}