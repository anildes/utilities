package leakdetect;

import org.junit.rules.TestRule;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;

public class StaticLeakDetectorRule implements TestRule {

    private final String basePackage;

    public StaticLeakDetectorRule(String basePackage) {
        this.basePackage = basePackage;
    }

    @Override
    public Statement apply(Statement base, Description description) {
        return new Statement() {
            @Override
            public void evaluate() throws Throwable {
                try {
                    System.out.println("\n=== Scanning for static fields ===");
                    PackageStaticScanner.scanPackage(basePackage);
                    base.evaluate();
                } finally {
                    System.out.println("=== Resetting detector ===");
                    PackageStaticScanner.reset();
                }
            }
        };
    }
}