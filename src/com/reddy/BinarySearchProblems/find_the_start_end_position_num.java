package com.reddy.BinarySearchProblems;
import java.util.*;
import java.util.Arrays;

public class find_the_same_num {

    static int searchRange(int[] a, int target, boolean firstPosition) {
        int ans = -1;
        int low = 0;
        int high = a.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (target < a[mid]) {
                high = mid - 1;
            }
            else if (target > a[mid]) {
                low = mid + 1;
            }
            else {
                ans = mid; // ⭐ store answer
                if (firstPosition) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
        }
        return ans;
    }

    static void search(int[] a, int target) {
        int[] ans = { -1, -1 };

        ans[0] = searchRange(a, target, true);   // first position
        if (ans[0] != -1) {
            ans[1] = searchRange(a, target, false); // last position
        }

        System.out.println(Arrays.toString(ans));
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 6, 8, 8, 8, 8,9,9,9, 10};
        search(a, 10);
    }
}
