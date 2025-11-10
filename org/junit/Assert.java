package org.junit;

/**
 * 极简断言工具，满足项目内的基本断言需求。
 */
public final class Assert {
    private Assert() {
        // utility class
    }

    public static void assertEquals(Object expected, Object actual) {
        if (expected == null && actual == null) {
            return;
        }
        if (expected != null && expected.equals(actual)) {
            return;
        }
        throw new AssertionError("Expected: " + expected + ", but was: " + actual);
    }
}
