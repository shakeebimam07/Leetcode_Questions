class Solution {
    static int removeDuplicates(int[] a) {

        int j = 1;
        for (int i = 1; i < a.length; i++) {
            if (a[i] != a[i - 1]) {
                a[j] = a[i];
                j++;
            }
        }
        return j;
    }

    public static void main(String[] args) {
        int a[] = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int ans = removeDuplicates(a);
        System.out.print(ans);
    }
}