

public class ValidPalindrome {
    public static boolean isPalindrome(String s) {

        s = s.toLowerCase(); // Converte para minúsculas

        String limpa = s.replaceAll("[^a-zA-Z0-9]", "");

        int j = limpa.length()-1;
        for (int i = 0; i < limpa.length(); i++) {
            if (limpa.charAt(i) != limpa.charAt(j)) {
                return false;
            }
            j--;
        }

        return true;
    }

}
