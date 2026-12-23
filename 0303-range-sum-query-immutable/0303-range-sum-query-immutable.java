class NumArray {
  int[] pre;
  public NumArray(int[] nums) {
    pre = new int[nums.length + 1];
    for (int i = 0; i < nums.length; i++) pre[i+1] = pre[i] + nums[i];
  }
  public int sumRange(int l, int r) { return pre[r+1] - pre[l]; }
}