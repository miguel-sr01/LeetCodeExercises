import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LengthLastWord{
    public static int lengthOfLastWord(String s) {
        int length = 0;
        int i = s.length() - 1;

        // Ignora os espaços no final
        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }

        // Conta os caracteres da última palavra
        while (i >= 0 && s.charAt(i) != ' ') {
            length++;
            i--;
        }

        return length;
    }
}
