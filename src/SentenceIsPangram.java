//Example 1:
//
//Input: sentence = "thequickbrownfoxjumpsoverthelazydog"
//Output: true
//Explanation: sentence contains at least one of every letter of the English alphabet.


public class SentenceIsPangram {
    public static boolean checkIfPangram(String sentence) {
        String[] alphabet = new String[]{"a","b","c","d","e","f","g","h","i","j","k","l","m","n","o","p","q","r","s","t","u","v","w","x","y","z"};
        for (String c : alphabet) {
            if (!sentence.contains(c)) {
                return false;
            }
        }
        return true;
    }
}
