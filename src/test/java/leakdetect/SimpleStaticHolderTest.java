package leakdetect;

import org.junit.Rule;
import org.junit.Test;

public class SimpleStaticHolderTest {

    @Rule
    public StaticLeakDetectorRule rule =
            new StaticLeakDetectorRule("leakdetect");

    @Test
    public void testStaticChange() {

        System.out.println("Before: " + SimpleStaticHolder.STATUS);

        // IMPORTANT: must actually change value
        SimpleStaticHolder.changeStatus();

        System.out.println("After: " + SimpleStaticHolder.STATUS);
    }
}