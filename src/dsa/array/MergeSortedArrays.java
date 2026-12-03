
package dsa.array;

import java.util.Arrays;

public class MergeSortedArrays {

    public static int[] merge(int[] arr1, int[] arr2) {

        int[] ans = new int[arr1.length + arr2.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < arr1.length && j < arr2.length) {

            if (arr1[i] <= arr2[j]) {
                ans[k++] = arr1[i++];
            } else {
                ans[k++] = arr2[j++];
            }
        }

        // Copy remaining elements from arr1
        while (i < arr1.length) {
            ans[k++] = arr1[i++];
        }

        // Copy remaining elements from arr2
        while (j < arr2.length) {
            ans[k++] = arr2[j++];
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] arr1 = {2, 2, 3};
        int[] arr2 = {2, 2, 3};

        System.out.println(Arrays.toString(merge(arr1, arr2)));
    }
}
