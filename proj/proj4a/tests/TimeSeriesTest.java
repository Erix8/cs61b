import main.TimeSeries;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static com.google.common.truth.Truth.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Unit Tests for the TimeSeries class.
 *  @author Josh Hug
 */
public class TimeSeriesTest {
    @Test
    public void testYearsBasic() {
        TimeSeries catPopulation = new TimeSeries();
        catPopulation.put(1994, 200.0);
        catPopulation.put(1991, 0.0);
        catPopulation.put(1992, 100.0);

        List<Integer> expectedCatYears = new ArrayList<>();
        expectedCatYears.add(1991);
        expectedCatYears.add(1992);
        expectedCatYears.add(1994);

        assertThat(catPopulation.years()).isEqualTo(expectedCatYears);
    }

    @Test
    public void testDataBasic() {
        TimeSeries catPopulation = new TimeSeries();
        catPopulation.put(1991, 0.0);
        catPopulation.put(1992, 100.0);
        catPopulation.put(1994, 200.0);

        List<Integer> expectedCatYears = new ArrayList<>();
        expectedCatYears.add(1991);
        expectedCatYears.add(1992);
        expectedCatYears.add(1994);

        List<Double> expectedCatData = new ArrayList<>();
        expectedCatData.add(0.0);
        expectedCatData.add(100.0);
        expectedCatData.add(200.0);

        for (int i = 0; i < expectedCatData.size(); i += 1) {
            // TimeSeries.data should be ascending order.
            assertThat(catPopulation.data().get(i)).isWithin(1E-10).of(expectedCatData.get(i));
            // TimeSeries.data should match the order of TimeSeries.years.
            assertThat(catPopulation.get(expectedCatYears.get(i))).isWithin(1E-10).of(expectedCatData.get(i));
        }
    }

    @Test
    public void testCopyBasic() {
        TimeSeries catPopulation = new TimeSeries();
        catPopulation.put(1991, 0.0);
        catPopulation.put(1992, 100.0);
        catPopulation.put(1994, 200.0);
        catPopulation.put(1993, 300.0);
        catPopulation.put(1990, 400.0);
        catPopulation.put(1995, 500.0);

        TimeSeries catPopulationCopy = new TimeSeries(catPopulation, 1991, 1994);

        for (int i = 1991; i < 1995; i += 1) {
            assertThat(catPopulationCopy.get(i)).isWithin(1E-10).of(catPopulation.get(i));
        }

        assertThat(catPopulationCopy.get(1990)).isNull();
        assertThat(catPopulation.get(1990)).isWithin(1E-10).of(400.0);
        assertThat(catPopulationCopy.get(1995)).isNull();
        assertThat(catPopulation.get(1995)).isWithin(1E-10).of(500.0);
    }

    @Test
    public void testCopyEdge() {
        TimeSeries catPopulation = new TimeSeries();
        catPopulation.put(1991, 0.0);
        catPopulation.put(1992, 100.0);
        catPopulation.put(1994, 200.0);

        TimeSeries catCopy = new TimeSeries(catPopulation, 1991, 1993);

        for (int i = 1991; i < 1993; i += 1) {
            assertThat(catCopy.get(i)).isWithin(1E-10).of(catPopulation.get(i));
        }
        assertThat(catCopy.get(1993)).isNull();
        assertThat(catPopulation.get(1993)).isNull();
        assertThat(catCopy.get(1994)).isNull();
        assertThat(catPopulation.get(1994)).isWithin(1E-10).of(200.0);

        catCopy.put(1993, 300.00);
        assertThat(catCopy.get(1993)).isWithin(1E-10).of(300.0);
        assertThat(catPopulation.get(1993)).isNull();

        catPopulation.put(1991, 50.0);
        assertThat(catCopy.get(1991)).isWithin(1E-10).of(0.0);
        assertThat(catPopulation.get(1991)).isWithin(1E-10).of(50.0);

        TimeSeries catCopyOne = new TimeSeries(catPopulation, 1991, 1991);
        assertThat(catCopyOne.get(1991)).isWithin(1E-10).of(catPopulation.get(1991));

        TimeSeries catCopyNull = new TimeSeries(catPopulation, 1995, 1997);
        assertThat(catCopyNull.years()).isEmpty();
        assertThat(catCopyNull.data()).isEmpty();
    }

    @Test
    public void testPlusBasic() {
        TimeSeries catPopulation = new TimeSeries();
        catPopulation.put(1991, 0.0);
        catPopulation.put(1992, 100.0);
        catPopulation.put(1994, 200.0);

        TimeSeries dogPopulation = new TimeSeries();
        dogPopulation.put(1991, 500.0);
        dogPopulation.put(1992, 400.0);
        dogPopulation.put(1994, 400.0);

        TimeSeries totalPopulation = catPopulation.plus(dogPopulation);

        List<Integer> expectedYears = new ArrayList<>();
        expectedYears.add(1991);
        expectedYears.add(1992);
        expectedYears.add(1994);

        assertThat(totalPopulation.years()).isEqualTo(expectedYears);

        List<Double> expectedTotal = new ArrayList<>();
        expectedTotal.add(500.0);
        expectedTotal.add(500.0);
        expectedTotal.add(600.0);

        for (int i = 0; i < expectedTotal.size(); i += 1) {
            assertThat(totalPopulation.data().get(i)).isWithin(1E-10).of(expectedTotal.get(i));
        }
    }

    @Test
    public void testPlusMissing() {
        TimeSeries catPopulation = new TimeSeries();
        catPopulation.put(1991, 0.0);
        catPopulation.put(1992, 100.0);
        catPopulation.put(1994, 200.0);

        TimeSeries dogPopulation = new TimeSeries();
        dogPopulation.put(1994, 400.0);
        dogPopulation.put(1995, 500.0);

        TimeSeries totalPopulation = catPopulation.plus(dogPopulation);

        List<Integer> expectedYears = new ArrayList<>();
        expectedYears.add(1991);
        expectedYears.add(1992);
        expectedYears.add(1994);
        expectedYears.add(1995);

        assertThat(totalPopulation.years()).isEqualTo(expectedYears);

        List<Double> expectedTotal = new ArrayList<>();
        expectedTotal.add(0.0);
        expectedTotal.add(100.0);
        expectedTotal.add(600.0);
        expectedTotal.add(500.0);

        for (int i = 0; i < expectedTotal.size(); i += 1) {
            assertThat(totalPopulation.data().get(i)).isWithin(1E-10).of(expectedTotal.get(i));
        }
    }

    @Test
    public void testRobustnessAfterPlus() {
        TimeSeries catPopulation = new TimeSeries();
        catPopulation.put(1994, 200.0);
        catPopulation.put(1991, 0.0);
        catPopulation.put(1992, 100.0);

        List<Integer> expectedCatYears = new ArrayList<>();
        expectedCatYears.add(1991);
        expectedCatYears.add(1992);
        expectedCatYears.add(1994);

        List<Double> expectedCatData = new ArrayList<>();
        expectedCatData.add(0.0);
        expectedCatData.add(100.0);
        expectedCatData.add(200.0);

        TimeSeries dogPopulation = new TimeSeries();
        dogPopulation.put(1995, 500.0);
        dogPopulation.put(1994, 400.0);

        List<Integer> expectedDogYears = new ArrayList<>();
        expectedDogYears.add(1994);
        expectedDogYears.add(1995);

        List<Double> expectedDogData = new ArrayList<>();
        expectedDogData.add(400.0);
        expectedDogData.add(500.0);

        TimeSeries result = catPopulation.plus(dogPopulation);
        result.put(1994, 900.00);

        // TimeSeries.years is robust after TimeSeries.plus
        assertThat(catPopulation.years()).isEqualTo(expectedCatYears);
        assertThat(dogPopulation.years()).isEqualTo(expectedDogYears);

        // TimeSeries.data is robust after TimeSeries.plus
        for (int i = 0; i < expectedCatData.size(); i += 1) {
            assertThat(catPopulation.data().get(i)).isWithin(1E-10).of(expectedCatData.get(i));
        }
        for (int i = 0; i < expectedDogData.size(); i += 1) {
            assertThat(dogPopulation.data().get(i)).isWithin(1E-10).of(expectedDogData.get(i));
        }
    }

    @Test
    public void testDivideByBasic() {
        TimeSeries catPopulation = new TimeSeries();
        catPopulation.put(1991, 200.0);
        catPopulation.put(1992, 400.0);
        catPopulation.put(1994, 800.0);

        TimeSeries dogPopulation = new TimeSeries();
        dogPopulation.put(1991, 10.0);
        dogPopulation.put(1992, 20.0);
        dogPopulation.put(1994, 40.0);

        TimeSeries dividedPopulation = catPopulation.dividedBy(dogPopulation);

        List<Integer> expectedYears = new ArrayList<>();
        expectedYears.add(1991);
        expectedYears.add(1992);
        expectedYears.add(1994);

        assertThat(dividedPopulation.years()).isEqualTo(expectedYears);

        for (int i = 0; i < expectedYears.size(); i += 1) {
            assertThat(dividedPopulation.data().get(i)).isWithin(1E-10).of(20.0);
        }
    }

    @Test
    public void testDivideByIllegal() {
        TimeSeries catPopulation = new TimeSeries();
        catPopulation.put(1991, 200.0);
        catPopulation.put(1992, 400.0);
        catPopulation.put(1994, 800.0);

        TimeSeries dogPopulation = new TimeSeries();
        dogPopulation.put(1991, 10.0);
        dogPopulation.put(1992, 20.0);

        assertThrows(IllegalArgumentException.class,
                () -> catPopulation.dividedBy(dogPopulation));
    }

    @Test
    public void testDivideByExtra() {
        TimeSeries catPopulation = new TimeSeries();
        catPopulation.put(1991, 200.0);
        catPopulation.put(1992, 400.0);
        catPopulation.put(1994, 800.0);

        TimeSeries dogPopulation = new TimeSeries();
        dogPopulation.put(1991, 10.0);
        dogPopulation.put(1992, 10.0);
        dogPopulation.put(1994, 10.0);
        dogPopulation.put(1990, 0.0);

        TimeSeries dividedPopulation = catPopulation.dividedBy(dogPopulation);

        List<Integer> expectedYears = new ArrayList<>();
        expectedYears.add(1991);
        expectedYears.add(1992);
        expectedYears.add(1994);

        assertThat(dividedPopulation.years()).isEqualTo(expectedYears);

        List<Double> expectedData = new ArrayList<>();
        expectedData.add(20.0);
        expectedData.add(40.0);
        expectedData.add(80.0);

        for (int i = 0; i < expectedYears.size(); i += 1) {
            assertThat(dividedPopulation.data().get(i)).isWithin(1E-10).of(expectedData.get(i));
        }
    }

    @Test
    public void testRobustnessAfterDivideBY() {
        TimeSeries catPopulation = new TimeSeries();
        catPopulation.put(1994, 200.0);
        catPopulation.put(1991, 0.0);
        catPopulation.put(1992, 100.0);

        List<Integer> expectedCatYears = new ArrayList<>();
        expectedCatYears.add(1991);
        expectedCatYears.add(1992);
        expectedCatYears.add(1994);

        List<Double> expectedCatData = new ArrayList<>();
        expectedCatData.add(0.0);
        expectedCatData.add(100.0);
        expectedCatData.add(200.0);

        TimeSeries dogPopulation = new TimeSeries();
        dogPopulation.put(1991, 500.0);
        dogPopulation.put(1994, 400.0);
        dogPopulation.put(1992, 400.0);

        List<Integer> expectedDogYears = new ArrayList<>();
        expectedDogYears.add(1991);
        expectedDogYears.add(1992);
        expectedDogYears.add(1994);

        List<Double> expectedDogData = new ArrayList<>();
        expectedDogData.add(500.0);
        expectedDogData.add(400.0);
        expectedDogData.add(400.0);

        TimeSeries result = catPopulation.dividedBy(dogPopulation);
        result.put(1991, 900.00);

        // TimeSeries.years is robust after TimeSeries.plus
        assertThat(catPopulation.years()).isEqualTo(expectedCatYears);
        assertThat(dogPopulation.years()).isEqualTo(expectedDogYears);

        // TimeSeries.data is robust after TimeSeries.plus
        for (int i = 0; i < expectedCatData.size(); i += 1) {
            assertThat(catPopulation.data().get(i)).isWithin(1E-10).of(expectedCatData.get(i));
        }
        for (int i = 0; i < expectedDogData.size(); i += 1) {
            assertThat(dogPopulation.data().get(i)).isWithin(1E-10).of(expectedDogData.get(i));
        }
    }

    @Test
    public void testEmptyBoth() {
        TimeSeries catPopulation = new TimeSeries();
        TimeSeries dogPopulation = new TimeSeries();

        assertThat(catPopulation.years()).isEmpty();
        assertThat(catPopulation.data()).isEmpty();

        TimeSeries totalPopulation = catPopulation.plus(dogPopulation);
        TimeSeries dividedPopulation = catPopulation.dividedBy(dogPopulation);

        assertThat(totalPopulation.years()).isEmpty();
        assertThat(totalPopulation.data()).isEmpty();
        assertThat(dividedPopulation.years()).isEmpty();
        assertThat(dividedPopulation.data()).isEmpty();
    }

    @Test
    public void testEmptyOne() {
        TimeSeries catPopulation = new TimeSeries();
        TimeSeries dogPopulation = new TimeSeries();
        dogPopulation.put(1991, 100.00);

        assertThat(catPopulation.years()).isEmpty();
        assertThat(catPopulation.data()).isEmpty();

        TimeSeries totalPopulation = catPopulation.plus(dogPopulation);
        TimeSeries totalPopulationReversed = dogPopulation.plus(catPopulation);
        TimeSeries dividedPopulation = catPopulation.dividedBy(dogPopulation);
        assertThrows(IllegalArgumentException.class,
                () -> dogPopulation.dividedBy(catPopulation));

        List<Integer> expectedYears = new ArrayList<>();
        expectedYears.add(1991);

        List<Double> expectedTotal = new ArrayList<>();
        expectedTotal.add(100.00);

        assertThat(totalPopulation.years()).isEqualTo(expectedYears);
        for (int i = 0; i < expectedTotal.size(); i += 1) {
            assertThat(totalPopulation.data().get(i)).isWithin(1E-10).of(expectedTotal.get(i));
            assertThat(totalPopulationReversed.data().get(i)).isWithin(1E-10).of(expectedTotal.get(i));
        }
        assertThat(dividedPopulation.years()).isEmpty();
        assertThat(dividedPopulation.data()).isEmpty();
    }
} 