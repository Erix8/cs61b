import edu.princeton.cs.algs4.In;

import java.util.Comparator;
import java.util.List;

public class WordFinder {
    /**
     *  Returns the maximum string according to the provider comparator.
     *  If multiple strings are considered equal by c, return the first in
     *  the array.
     *  Use loops. Don't use Collections.max or similar.
     */
    public static String findMax(String[] strings, Comparator<String> c) {
        // TODO: Implement this.
        String maxString = "";
        for (String s: strings) {
            int result = c.compare(maxString, s);
            if(result < 0) {
                maxString = s;
            }
        }
        return maxString;
    }

    public static void main(String[] args) {
        In in = new In("data/mobydick.txt");
        String[] words = in.readAllStrings();
        Comparator<String> vowelComparator = WordComparators.getCharListComparator(List.of('a', 'e', 'i', 'o', 'u'));
        IO.println(findMax(words,vowelComparator));
        // Optional task: Play around with lists of words from Wikipedia articles.
        String[] zebraWords = ParseUtils.fetchWords("https://en.wikipedia.org/wiki/zebra");
        IO.println(findMax(zebraWords, vowelComparator));
    }
}
