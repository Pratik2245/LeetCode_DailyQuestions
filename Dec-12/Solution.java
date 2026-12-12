
public class Solution {
    public static void main(String[] args) {
        int[] nums = { -5, 7, 0 };
        System.out.println(maxProduct(nums));
    }

    public static long maxProduct(int[] nums) {

        long first = 0;
        long second = 0;

        for (int num : nums) {
            long val = Math.abs((long) num);

            if (val >= first) {
                second = first;
                first = val;
            } else if (val > second) {
                second = val;
            }
        }

        return first * second * 100000L;
    }
}
