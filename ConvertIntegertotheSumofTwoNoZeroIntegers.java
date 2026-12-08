
class Solution {
    public int[] getNoZeroIntegers(int n) {

        for (int i = 1; i < n; i++) {
            int j = n - i;
            int a = i;
            int b = j;
            boolean check1 = true;
            boolean check2 = true;

            while (a > 0) {
                if (a % 10 == 0) {
                    check1 = false;
                    break;
                }
                a = a / 10;
            }

            while (b > 0) {
                if (b % 10 == 0) {
                    check2 = false;
                    break;
                }
                b = b / 10;
            }

            if (check1 && check2) {
                return new int[]{i, j};
            }
        }

        return new int[]{};
    }
}
