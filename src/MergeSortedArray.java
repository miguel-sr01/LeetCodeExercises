
//Input: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
//Output: [1,2,2,3,5,6]

import java.util.Arrays;

public class MergeSortedArray {
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int cont = 0;
        for (int i = m; i < nums1.length; i++) {
            if (nums1[i] == 0) {
                nums1[i] = nums2[cont];
                cont ++;

            }
        }

        Arrays.sort(nums1);

        System.out.println(Arrays.toString(nums1));
    }
}
