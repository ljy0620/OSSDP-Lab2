import org.junit.Test;
import static org.junit.Assert.*;

/**
 * 测试用例设计原则：
 * - 等价类划分：将输入划分为有效等价类和无效等价类
 * - 边界值分析：测试边界条件
 * - 路径覆盖：覆盖所有代码执行路径
 */
public class L2023113366_18_Test {
    
    /**
     * 测试目的：验证正常情况下的功能
     * 测试用例：正常输入数组 [1,2,3,4]
     */
    @Test
    public void testNormalCase() {
        Solution solution = new Solution();
        int[] nums = {1, 2, 3, 4};
        int[] expected = {24, 12, 8, 6};
        int[] result = solution.productExceptSelf(nums);
        assertArrayEquals("正常情况测试失败", expected, result);
    }
    
    /**
     * 测试目的：验证包含0元素的情况
     * 测试用例：包含0的数组 [-1,1,0,-3,3]
     */
    @Test
    public void testWithZero() {
        Solution solution = new Solution();
        int[] nums = {-1, 1, 0, -3, 3};
        int[] expected = {0, 0, 9, 0, 0};
        int[] result = solution.productExceptSelf(nums);
        assertArrayEquals("包含0元素测试失败", expected, result);
    }
    
    /**
     * 测试目的：验证边界条件 - 两个元素的数组
     * 测试用例：最小有效数组 [2, 3]
     */
    @Test
    public void testTwoElements() {
        Solution solution = new Solution();
        int[] nums = {2, 3};
        int[] expected = {3, 2};
        int[] result = solution.productExceptSelf(nums);
        assertArrayEquals("两个元素数组测试失败", expected, result);
    }
    
    /**
     * 测试目的：验证边界条件 - 单个元素的数组
     * 测试用例：单元素数组 [5]
     */
    @Test
    public void testSingleElement() {
        Solution solution = new Solution();
        int[] nums = {5};
        int[] expected = {1};  // 根据算法逻辑，单个元素时应该返回[1]
        int[] result = solution.productExceptSelf(nums);
        assertArrayEquals("单元素数组测试失败", expected, result);
    }
    
    /**
     * 测试目的：验证空数组处理
     * 测试用例：空数组 []
     */
    @Test
    public void testEmptyArray() {
        Solution solution = new Solution();
        int[] nums = {};
        int[] expected = {};
        int[] result = solution.productExceptSelf(nums);
        assertArrayEquals("空数组测试失败", expected, result);
    }
    
    /**
     * 测试目的：验证包含负数的数组
     * 测试用例：负数数组 [2, -3, 4, -5]
     */
    @Test
    public void testWithNegativeNumbers() {
        Solution solution = new Solution();
        int[] nums = {2, -3, 4, -5};
        int[] expected = {60, -40, 30, -24};  // 验证：(-3*4*-5)=60, (2*4*-5)=-40, 等等
        int[] result = solution.productExceptSelf(nums);
        assertArrayEquals("负数数组测试失败", expected, result);
    }
}