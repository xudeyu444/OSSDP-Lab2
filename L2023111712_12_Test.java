import java.lang.reflect.Method;

import org.junit.Assert;
import org.junit.Test;

/*
 * 测试用例设计原则：采用等价类划分与边界值分析，覆盖最小输入、常规多位数乘法、
 * 较大进位场景以及乘数为零等关键场景，确保字符串乘法逻辑的正确性。
 */
public class L2023111712_12_Test {

    private final Solution solution = new Solution();

    public static void main(String[] args) throws Exception {
        L2023111712_12_Test testInstance = new L2023111712_12_Test();
        int passed = 0;
        int failed = 0;
        for (Method method : L2023111712_12_Test.class.getDeclaredMethods()) {
            if (method.isAnnotationPresent(Test.class)) {
                try {
                    method.invoke(testInstance);
                    passed++;
                } catch (Throwable throwable) {
                    failed++;
                    Throwable cause = throwable.getCause() == null ? throwable : throwable.getCause();
                    System.err.println(method.getName() + " failed: " + cause.getMessage());
                }
            }
        }
        System.out.println("Passed: " + passed + ", Failed: " + failed);
        if (failed > 0) {
            throw new AssertionError("存在失败的测试用例");
        }
    }

    /*
     * 测试目的：验证个位数相乘的基本功能；用例：2 × 3 = 6。
     */
    @Test
    public void testSingleDigitMultiplication() {
        Assert.assertEquals("6", solution.multiply("2", "3"));
    }

    /*
     * 测试目的：验证包含进位的多位数乘法；用例：123 × 456 = 56088。
     */
    @Test
    public void testMultiDigitMultiplication() {
        Assert.assertEquals("56088", solution.multiply("123", "456"));
    }

    /*
     * 测试目的：验证乘数包含相同的高位数字时的进位处理；用例：99 × 99 = 9801。
     */
    @Test
    public void testHighCarryMultiplication() {
        Assert.assertEquals("9801", solution.multiply("99", "99"));
    }

    /*
     * 测试目的：验证任一乘数为零时的返回值；用例：0 × 98765 = 0。
     */
    @Test
    public void testMultiplicationWithZero() {
        Assert.assertEquals("0", solution.multiply("0", "98765"));
    }
}
