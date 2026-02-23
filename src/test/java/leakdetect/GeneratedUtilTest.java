package leakdetect;

import org.junit.Rule;
import org.junit.Test;


public class GeneratedUtilTest {

    @Rule
    public StaticLeakDetectorRule staticLeakDetector = 
            new StaticLeakDetectorRule("leakdtect");

    @Test
    public void testGeneratedStatics() {
        // Run generated code that may modify statics
        GeneratedUtil.initialize();

        // Your normal assertions
        assert "READY".equals(GeneratedUtil.STATUS);
    }
}