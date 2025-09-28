


public class AddBinary {

    public static String addBinary(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int decimalA = 0;
        int decimalB = 0;
        int potenciaA = 0;
        int potenciaB = 0;
        int result = 0;

        // Decimal do binario a
        for (int i = a.length() - 1; i >= 0; i--) {
            char bit = a.charAt(i);
            if (bit == '1') {
                decimalA += Math.pow(2, potenciaA);
            }
            potenciaA++;
        }

        // Decimal do binario b
        for (int i = b.length() - 1; i >= 0; i--) {
            char bit = b.charAt(i);
            if (bit == '1') {
                decimalB += Math.pow(2, potenciaB);
            }
            potenciaB++;
        }

        result = decimalA + decimalB;


        // Binario para decimal
        while (result > 0) {
            sb.append(result % 2); // pega o bit menos significativo
            result = result / 2;       // divide o número por 2
        }


        System.out.println(sb);
        return sb.reverse().toString(); // inverte pra ordem correta



    }
}
