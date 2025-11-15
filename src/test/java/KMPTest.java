import org.example.KMP;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

public class KMPTest {

    @Test
    @DisplayName("Test basic pattern matching")
    public void testBasicMatching() {
        KMP kmp = new KMP("ABABCABABA", "ABABA");
        List<Integer> matches = kmp.search();

        assertEquals(1, matches.size());
        assertEquals(5, matches.get(0));
    }

    @Test
    @DisplayName("Test multiple occurrences")
    public void testMultipleOccurrences() {
        KMP kmp = new KMP("AABAACAADAABAABA", "AABA");
        List<Integer> matches = kmp.search();

        assertEquals(3, matches.size());
        assertTrue(matches.containsAll(Arrays.asList(0, 9, 12)));
    }

    @Test
    @DisplayName("Test no match found")
    public void testNoMatch() {
        KMP kmp = new KMP("ABCDEFGH", "XYZ");
        List<Integer> matches = kmp.search();

        assertTrue(matches.isEmpty());
    }
}