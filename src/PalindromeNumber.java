
// Retorna true se o numero for palindrome e false caso contrario.
// Recebe um inteiro.
public class PalindromeNumber {
    public static boolean isPalindrome(int x) {
        int digits = String.valueOf(x).length();
        String digits_string = String.valueOf(x);
        int i = 0;
        int cont = digits -1;
        for (i = 0; i < digits; i++) {
            if (digits_string.charAt(i) != digits_string.charAt(cont)) {
                System.out.println("Não é Palindromo!");
                return false;
            }
            else {
                cont = cont -1;
            }

        }
        System.out.println("É Palindromo!");
        return true;
    }

}
