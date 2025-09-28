import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LongerOnesZeros {

    public static boolean checkZeroOnes(String s) {
        int cont = 0;
        int cont2 = 0;
        List<Integer> stringToInt = new ArrayList<>();
        List<Integer> consecutiveOnes = new ArrayList<>();
        List<Integer> consecutiveZeros = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {
            stringToInt.add((int) s.charAt(i) - '0');
        }
        System.out.println(stringToInt);

        //Adicionar os 1 repetidos
        for (int i = 0; i < s.length(); i++) {
            if (stringToInt.get(i) == 1) {
                cont ++;
            }else {
                consecutiveOnes.add(cont);
                cont = 0;
            }
        }
        consecutiveOnes.add(cont);

        //Adicionar os 0 repetidos
        for (int i = 0; i < s.length(); i++) {
            if (stringToInt.get(i) == 0) {
                cont2 ++;
            }else {
                consecutiveZeros.add(cont2);
                cont2 = 0;
            }
        }
        consecutiveZeros.add(cont2);

        if (Collections.max(consecutiveOnes) > Collections.max(consecutiveZeros)) {
            return true;
        }
        else {
            return false;
        }

    }
}
