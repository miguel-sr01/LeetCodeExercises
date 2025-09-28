//Example 1:
//
//Input: nums = [3,2,3]
//Output: 3
//
//Example 2:
//
//Input: nums = [2,2,1,1,1,2,2]
//Output: 2

import java.awt.*;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class MajorityElement {
    public static int majorityElement(int[] nums) {
        Arrays.sort(nums);
        // O elemento na posição n/2 é o majority element
        System.out.println(nums[nums.length / 2]);
        return nums[nums.length / 2];
    }

}