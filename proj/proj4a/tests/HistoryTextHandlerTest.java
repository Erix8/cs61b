import browser.NgordnetQuery;
import main.HistoryTextHandler;
import main.NGramMap;

import org.junit.jupiter.api.Test;
import java.util.List;

import static main.Main.*;
import static com.google.common.truth.Truth.assertThat;

public class HistoryTextHandlerTest {
    @Test
    public void testHandleBasic() {
        NGramMap ngm = new NGramMap(WORD_HISTORY_SIZE3_FILE, YEAR_HISTORY_FILE);
        HistoryTextHandler handler = new HistoryTextHandler(ngm);
        NgordnetQuery query = new NgordnetQuery(List.of("request", "airport"), 2006, 2007, 0);
        String actual = handler.handle(query);
        String expected = """
                request: {2006=2.44740192927834E-5, 2007=2.464488338318067E-5}
                airport: {2007=6.2068176510855946E-6}
                """;
        assertThat(actual).isEqualTo(expected);
    }

    @Test
    public void testHandleInvalid() {
        NGramMap ngm = new NGramMap(WORD_HISTORY_SIZE3_FILE, YEAR_HISTORY_FILE);
        HistoryTextHandler handler = new HistoryTextHandler(ngm);
        NgordnetQuery query = new NgordnetQuery(List.of("invalid", "airport"), 2005, 2006, 0);
        String actual = handler.handle(query);
        String expected = """
                invalid: {}
                airport: {}
                """;
        assertThat(actual).isEqualTo(expected);
    }
}
