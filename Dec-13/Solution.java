
public class Solution {
    public static void main(String[] args) {
        String s = "a1c1e1";
        System.out.println(replaceDigits(s));
    }

    public static String replaceDigits(String s) {

        char[] arr = s.toCharArray();
        for (int i = 1; i < arr.length; i += 2) {
            int x = arr[i] - '0';
            arr[i] = (char) (arr[i - 1] + x);
        }
        return new String(arr);
    }
}
