package leakdetect;

import org.junit.Rule;
import org.junit.Test;

public class GeneratedUtilTest {

    @Rule
    public StaticLeakDetectorRule leakRule =
            new StaticLeakDetectorRule();

    @Test
    public void testStaticChange() {
        GeneratedUtil.bump();
    }
}