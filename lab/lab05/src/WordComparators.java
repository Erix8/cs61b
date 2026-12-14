import java.util.Comparator;
import java.util.List;

public class WordComparators {
    private static int countChar(String s, char c) {
        int count = 0;
        for (int i = 0; i < s.length(); ++i) {
            if (s.charAt(i) == c) {
                count += 1;
            }
        }
        return count;
    }


    /** Returns a comparator that orders strings by the number of lowercase 'x' characters (ascending). */
    public static Comparator<String> getXComparator() {
        class XComparator implements Comparator<String> {
            @Override
            public int compare(String a, String b) {
                return countChar(a, 'x') - countChar(b, 'x');
            }
        }
        return new XComparator();
    }

    /** Returns a comparator that orders strings by the count of the given character (ascending). */
    public static Comparator<String> getCharComparator(char c) {
        class CharComparator implements Comparator<String> {
            final char key;

            public CharComparator(char c) {
                key = c;
            }

            @Override
            public int compare(String a, String b) {
                return countChar(a, key) - countChar(b, key);
            }
        }
        return new CharComparator(c);
    }

    /** Returns a comparator that orders strings by the total count of the given characters (ascending). */
    public static Comparator<String> getCharListComparator(List<Character> chars) {
        // TODO: Implement this.
        class CharListComparator implements Comparator<String> {
            final List<Character> characterList;

            CharListComparator(List<Character> characterList) {
                this.characterList = characterList;
            }

            @Override
            public int compare(String a, String b) {
                int countA = 0, countB = 0;
                for (Character c: characterList) {
                    countA += countChar(a, c);
                    countB += countChar(b, c);
                }
                return countA - countB;
            }
        }
        return new CharListComparator(chars);
    }
}
