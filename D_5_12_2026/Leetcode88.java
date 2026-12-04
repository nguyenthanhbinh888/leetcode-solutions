package D_5_12_2026;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Arrays;

public class Leetcode88 {

    // CACH 1: TWO POINTERS (TOI UU)
    public static void merge(int[] nums1, int m, int[] nums2, int n) {

        int i = m - 1;     // Con tro cuoi cua nums1
        int j = n - 1;     // Con tro cuoi cua nums2
        int k = m + n - 1; // Vi tri cuoi cung cua nums1

        while (j >= 0) {

            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }

            k--;
        }
    }

    // CACH 2: ARRAYLIST + COLLECTIONS.SORT
    public static ArrayList<Integer> mergeWithArrayList(
            int[] nums1, int m, int[] nums2, int n) {

        ArrayList<Integer> list = new ArrayList<>();

        // Them m phan tu that cua nums1
        for (int i = 0; i < m; i++) {
            list.add(nums1[i]);
        }

        // Them n phan tu cua nums2
        for (int i = 0; i < n; i++) {
            list.add(nums2[i]);
        }

        // Sap xep tang dan
        Collections.sort(list);

        return list;
    }

    public static void main(String[] args) {

        // TEST CACH 1: TWO POINTERS
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int[] nums2 = {2, 5, 6};

        int m = 3;
        int n = 3;

        System.out.println("=== CACH 1: TWO POINTERS ===");

        System.out.println("Truoc khi merge:");
        System.out.println("nums1: " + Arrays.toString(nums1));
        System.out.println("nums2: " + Arrays.toString(nums2));

        merge(nums1, m, nums2, n);

        System.out.println("Sau khi merge:");
        System.out.println("nums1: " + Arrays.toString(nums1));


        // TEST CACH 2: ARRAYLIST + SORT
        System.out.println("\n=== CACH 2: ARRAYLIST + SORT ===");

        int[] arr1 = {1, 2, 3, 0, 0, 0};
        int[] arr2 = {2, 5, 6};

        ArrayList<Integer> result =
                mergeWithArrayList(arr1, 3, arr2, 3);

        System.out.println("Ket qua: " + result);
    }
}
