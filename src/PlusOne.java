

public class PlusOne {
    public static int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            // Se o dígito for menor que 9, só soma 1 e retorna
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            // Se for 9, vira 0 e continua o loop (vai 1 para a próxima casa)
            digits[i] = 0;
        }

        // Se chegou aqui, todos eram 9 (ex: 999 → 1000)
        int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;
    }

}
