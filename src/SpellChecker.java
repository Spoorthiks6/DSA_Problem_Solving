public class SpellChecker {
    public static String spellCheck(String s1, String[] s2) {
        for (String dictWord : s2) {
            if (isOneEditDistance(s1, dictWord)) {
                return dictWord; 
            }
        }
        return s1; 
    }
    public static void main(String[] args) {
        String s1 = "cat";
        String[] s2= {"cut"};
        String correctedWord = spellCheck(s1, s2);
        System.out.println("Corrected Word: " + correctedWord);
    }
}
