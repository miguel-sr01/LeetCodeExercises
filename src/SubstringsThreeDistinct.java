import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SubstringsThreeDistinct {
    public static int countGoodSubstrings(String s) {
        List<String> stringOf3 = new ArrayList<>();
        int cont = 0;

        for (int i = 0; i < s.length(); i++) {
            stringOf3.add(String.valueOf(s.charAt(i)));
        }

        for (int i = 0; i < stringOf3.size() - 2; i++) {
            if (!Objects.equals(stringOf3.get(i), stringOf3.get(i + 1)) && !Objects.equals(stringOf3.get(i), stringOf3.get(i + 2)) && !Objects.equals(stringOf3.get(i + 1), stringOf3.get(i + 2))) {
                cont++;
            }

        }

        System.out.println(stringOf3);

        return cont;
    }
}
