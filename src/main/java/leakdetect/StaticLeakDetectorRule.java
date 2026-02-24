package leakdetect;

import org.junit.rules.TestRule;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;

import java.lang.reflect.Field;
import java.util.Set;

public class StaticLeakDetectorRule implements TestRule {

    @Override
    public Statement apply(Statement base, Description description) {

        return new Statement() {
            @Override
            public void evaluate() throws Throwable {

                Class<?> testClass = description.getTestClass();

                // find candidate statics via ASM
                Set<String> refs =
                        StaticFieldAccessScanner.findAccessedStatics(testClass);

                Set<Field> fields =
                        StaticFieldResolver.resolve(refs);

                // snapshot before
                StaticSnapshot snapshot = new StaticSnapshot();
                snapshot.capture(fields);

                // run test
                base.evaluate();

                // compare after
                snapshot.compareAndReport();
            }
        };
    }
}