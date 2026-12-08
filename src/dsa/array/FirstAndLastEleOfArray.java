package dsa.array;

import java.util.Arrays;

public class FirstAndLastEleOfArray {
    static int[] nums;
    static int target;

    public static void main(String[] args) {
// Test 1
        //nums = new int[]{2, 2, 8, 8, 8, 8};
        //target = 8;
// Expected: [2, 5]

// Test 2
        //nums = new int[]{1, 2, 3, 4, 5};
        //target = 3;
// Expected: [2, 2]

// Test 3
        nums = new int[]{1, 2, 3, 4, 5};
        target = 6;
// Expected: [-1, -1]

// Test 4
        //nums = new int[]{};
        //target = 5;
// Expected: [-1, -1]
        System.out.println("First and Last Ele of Array is: " + Arrays.toString(findFirstAndLastEle(nums, target)));
    }

    public static int[] findFirstAndLastEle(int[] a, int t) {
        int[] ans = new int[2];
        if (a == null || a.length == 0) {
            return new int[]{-1, -1};
        }
        ans[0] = first(a, t);
        ans[1] = last(a, t);
        return ans;
    }

    public static int first(int[] a, int t) {
        int s = 0;
        int e = a.length - 1;
        int ans = -1;
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (a[mid] == t) {
                ans = mid;
                e = mid - 1;
            } else if (a[mid] > t) {
                e = mid - 1;
            } else {
                s = mid + 1;
            }
        }
        return ans;
    }

    public static int last(int[] a, int t) {
        int s = 0;
        int e = a.length - 1;
        int ans = -1;
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (a[mid] == t) {
                ans = mid;
                s = mid + 1;
            } else if (a[mid] < t) {
                s = mid + 1;
            } else {
                e = mid - 1;
            }
        }
        return ans;
    }
}
