import main.NGramMap;
import main.TimeSeries;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static main.Main.*;
import static com.google.common.truth.Truth.assertThat;

/** Unit Tests for the NGramMap class.
 *  @author Josh Hug
 */
public class NGramMapTest {
    @TempDir
    Path tempDir;

    private NGramMap smallMap() throws IOException {
        Path words = tempDir.resolve("words.txt");
        Path totals = tempDir.resolve("totals.txt");
        Files.write(words, Arrays.asList(
                "cat\t2002\t30\t1", "dog\t2001\t20\t1",
                "cat\t2000\t10\t1", "cat\t2001\t20\t1",
                "dog\t2002\t10\t1", "Cat\t2000\t5\t1"));
        Files.write(totals, Arrays.asList(
                "2000,100,1,1", "2001,200,1,1", "2002,100,1,1", "2003,500,1,1"));
        return new NGramMap(words.toString(), totals.toString());
    }

    @Test
    public void testCountHistoryBoundariesAndMissing() throws IOException {
        NGramMap map = smallMap();
        assertThat(map.countHistory("cat").years()).containsExactly(2000, 2001, 2002).inOrder();
        assertThat(map.countHistory("cat").data()).containsExactly(10.0, 20.0, 30.0).inOrder();
        assertThat(map.countHistory("cat", 2001, 2002).data())
                .containsExactly(20.0, 30.0).inOrder();
        assertThat(map.countHistory("cat", 2001, 2001).years()).containsExactly(2001);
        assertThat(map.countHistory("cat", 2003, 2004)).isEmpty();
        assertThat(map.countHistory("missing")).isEmpty();
        assertThat(map.countHistory("missing", 2000, 2002)).isEmpty();
        assertThat(map.countHistory("Cat").get(2000)).isEqualTo(5.0);
    }

    @Test
    public void testCountAndTotalDefensiveCopies() throws IOException {
        NGramMap map = smallMap();
        TimeSeries bounded = map.countHistory("cat", 2000, 2001);
        bounded.put(2000, 999.0);
        TimeSeries all = map.countHistory("cat");
        all.clear();
        TimeSeries totals = map.totalCountHistory();
        assertThat(totals.years()).containsExactly(2000, 2001, 2002, 2003).inOrder();
        assertThat(totals.data()).containsExactly(100.0, 200.0, 100.0, 500.0).inOrder();
        totals.put(2000, 999.0);
        assertThat(map.countHistory("cat").get(2000)).isEqualTo(10.0);
        assertThat(map.totalCountHistory().get(2000)).isEqualTo(100.0);
    }

    @Test
    public void testWeightHistoryRangesAndMissing() throws IOException {
        NGramMap map = smallMap();
        TimeSeries all = map.weightHistory("cat");
        assertThat(all.years()).containsExactly(2000, 2001, 2002).inOrder();
        assertThat(all.get(2000)).isWithin(1E-10).of(0.1);
        assertThat(all.get(2001)).isWithin(1E-10).of(0.1);
        assertThat(all.get(2002)).isWithin(1E-10).of(0.3);
        TimeSeries bounded = map.weightHistory("cat", 2001, 2002);
        assertThat(bounded.years()).containsExactly(2001, 2002).inOrder();
        assertThat(bounded.get(2002)).isWithin(1E-10).of(0.3);
        assertThat(map.weightHistory("cat", 2003, 2003)).isEmpty();
        assertThat(map.weightHistory("missing")).isEmpty();
        assertThat(map.weightHistory("missing", 2000, 2002)).isEmpty();
        all.clear();
        bounded.clear();
        assertThat(map.weightHistory("cat").get(2000)).isWithin(1E-10).of(0.1);
    }

    @Test
    public void testSummedWeightHistory() throws IOException {
        NGramMap map = smallMap();
        List<String> words = Arrays.asList("cat", "dog", "missing");
        TimeSeries all = map.summedWeightHistory(words);
        assertThat(all.years()).containsExactly(2000, 2001, 2002).inOrder();
        assertThat(all.get(2000)).isWithin(1E-10).of(0.1);
        assertThat(all.get(2001)).isWithin(1E-10).of(0.2);
        assertThat(all.get(2002)).isWithin(1E-10).of(0.4);
        TimeSeries bounded = map.summedWeightHistory(words, 2001, 2002);
        assertThat(bounded.years()).containsExactly(2001, 2002).inOrder();
        assertThat(bounded.get(2001)).isWithin(1E-10).of(0.2);
        assertThat(bounded.get(2002)).isWithin(1E-10).of(0.4);
        assertThat(map.summedWeightHistory(words, 2003, 2003)).isEmpty();
        assertThat(map.summedWeightHistory(Collections.emptyList())).isEmpty();
        assertThat(map.summedWeightHistory(Collections.singletonList("missing"), 2000, 2002))
                .isEmpty();
        all.clear();
        assertThat(map.summedWeightHistory(words).get(2002)).isWithin(1E-10).of(0.4);
    }
    @Test
    public void testCountHistory() {
        NGramMap ngm = new NGramMap(WORD_HISTORY_SIZE3_FILE, YEAR_HISTORY_FILE);
        List<Integer> expectedYears = new ArrayList<>();
        expectedYears.add(2005);
        expectedYears.add(2006);
        expectedYears.add(2007);
        expectedYears.add(2008);

        List<Double> expectedCounts = new ArrayList<>();
        expectedCounts.add(646179.0);
        expectedCounts.add(677820.0);
        expectedCounts.add(697645.0);
        expectedCounts.add(795265.0);

        TimeSeries request2005to2008 = ngm.countHistory("request");
        assertThat(request2005to2008.years()).isEqualTo(expectedYears);

        for (int i = 0; i < expectedCounts.size(); i += 1) {
            assertThat(request2005to2008.data().get(i)).isWithin(1E-10).of(expectedCounts.get(i));
        }

        expectedYears = new ArrayList<>();
        expectedYears.add(2006);
        expectedYears.add(2007);
        expectedCounts = new ArrayList<>();
        expectedCounts.add(677820.0);
        expectedCounts.add(697645.0);

        TimeSeries request2006to2007 = ngm.countHistory("request", 2006, 2007);

        assertThat(request2006to2007.years()).isEqualTo(expectedYears);

        for (int i = 0; i < expectedCounts.size(); i += 1) {
            assertThat(request2006to2007.data().get(i)).isWithin(1E-10).of(expectedCounts.get(i));
        }
    }

    @Test
    public void testOnShortFile() {
        // creates an NGramMap from a large dataset
        NGramMap ngm = new NGramMap(WORD_HISTORY_SIZE4_FILE, YEAR_HISTORY_FILE);

        // returns the count of the number of occurrences of economically per year between 2000 and 2010.
        TimeSeries econCount = ngm.countHistory("economically", 2000, 2010);
        assertThat(econCount.get(2000)).isWithin(1E-10).of(294258.0);
        assertThat(econCount.get(2010)).isWithin(1E-10).of(222744.0);

        TimeSeries totalCounts = ngm.totalCountHistory();
        assertThat(totalCounts.get(1999)).isWithin(1E-10).of(22668397698.0);

        // returns the relative weight of the word academic in each year between 1999 and 2010.
        TimeSeries academicWeight = ngm.weightHistory("academic", 1999, 2010);
        assertThat(academicWeight.get(1999)).isWithin(1E-7).of(969087.0 / 22668397698.0);
    }

    @Test
    public void testOnLargeFile() {
        // creates an NGramMap from a large dataset
        NGramMap ngm = new NGramMap(WORD_HISTORY_SIZE14377_FILE, YEAR_HISTORY_FILE);

        // returns the count of the number of occurrences of fish per year between 1850 and 1933.
        TimeSeries fishCount = ngm.countHistory("fish", 1850, 1933);
        assertThat(fishCount.get(1865)).isWithin(1E-10).of(136497.0);
        assertThat(fishCount.get(1922)).isWithin(1E-10).of(444924.0);

        TimeSeries totalCounts = ngm.totalCountHistory();
        assertThat(totalCounts.get(1865)).isWithin(1E-10).of(2563919231.0);

        // returns the relative weight of the word fish in each year between 1850 and 1933.
        TimeSeries fishWeight = ngm.weightHistory("fish", 1850, 1933);
        assertThat(fishWeight.get(1865)).isWithin(1E-7).of(136497.0 / 2563919231.0);

        TimeSeries dogCount = ngm.countHistory("dog", 1850, 1876);
        assertThat(dogCount.get(1865)).isWithin(1E-10).of(75819.0);

        List<String> fishAndDog = new ArrayList<>();
        fishAndDog.add("fish");
        fishAndDog.add("dog");
        TimeSeries fishPlusDogWeight = ngm.summedWeightHistory(fishAndDog, 1865, 1866);

        double expectedFishPlusDogWeight1865 = (136497.0 + 75819.0) / 2563919231.0;
        assertThat(fishPlusDogWeight.get(1865)).isWithin(1E-10).of(expectedFishPlusDogWeight1865);
    }

}
