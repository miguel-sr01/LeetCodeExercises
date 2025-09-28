
// Retorna quantos numeros possuem uma quantidade PAR de algarismos.
// Recebe um vetor de inteiros.
public class EvenNumberOfDigits {
    public int findNumbers(int[] nums) {
        int count = 0;
        int num = 0;
        int i = 0 ;
        for (i =0; i< nums.length; i++){
            num = nums[i];
            int digits = String.valueOf(num).length(); //Quantos digitos em cada numero
            System.out.println(digits);
            if (digits % 2 == 0) {
                count++;
            }
        }
        return count;
    }
}

