//Example 1:
//
//        Input: nums = [1,1,0,1,1,1]
//        Output: 3
//        Explanation: The first two digits or the last three digits are consecutive 1s. The maximum number of consecutive 1s is 3.
//
//

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MaxConsecutiveOnes {
    public static int findMaxConsecutiveOnes(int[] nums) {
        int cont = 0;
        List<Integer> consecutiveOnes = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                cont ++;

            }else {
                consecutiveOnes.add(cont);
                cont = 0;

            }

        }
        consecutiveOnes.add(cont);

        return Collections.max(consecutiveOnes);
    }


}
