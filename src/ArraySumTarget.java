
// Retorna a posição de 2 elementos no vetor cuja a soma é igual ao inteiro Target.
// Recebe um vetor de inteiros e um inteiro.
class ArraySumTarget {
    public int[] twoSum(int[] nums, int target) {
        int i = 0;
        int j = 1;
        int[] output = {0,0};
        for(i = 0; i<nums.length; i++){
            for(j = 1; j<nums.length; j++){
                if (i != j) {
                    if(nums[i] + nums[j] == target){
                        output[0] = i;
                        output[1] = j;
                        return output;
                    }

                }


            }
        }

        return output;
    }
}


