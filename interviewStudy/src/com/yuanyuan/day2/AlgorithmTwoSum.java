package com.yuanyuan.day2;

import java.util.Arrays;
import java.util.HashMap;

/**
 * ClassName: AlgorithmTwoSum
 * Project: JavaSECode
 * Description:
 * 给定一个整数数组 nums 和一个整数目标值 target，
 * 请你在该数组中找出 “和 ”为目标值 target的那两个整数，并返回它们的数组下标。
 * <p>
 * 你可以假设每种输入只会对应一个答案，并且你不能使用两次相同的元素。
 * 你可以按任意顺序返回答案。
 * <p>
 * 示例 1：
 * 输入：nums = [2,7,11,15], target = 9
 * 输出：[0,1]
 * 解释：因为 nums[0] + nums[1] == 9 ，返回 [0, 1] 。
 * 示例 2：
 * <p>
 * 输入：nums = [3,2,4], target = 6
 * 输出：[1,2]
 * 示例 3：
 * <p>
 * 输入：nums = [3,3], target = 6
 * 输出：[0,1]
 *
 * @Author 圆圆
 * @Create 2025/10/30 19:25
 * @Version 1.0
 */
public class AlgorithmTwoSum {

    public static void main(String[] args) {
        AlgorithmTwoSum algorithmTwoSum = new AlgorithmTwoSum();

        //[2,7,11,15] , 9
        int[] nums = new int[]{2, 7, 11, 15};
        int target = 9;
        int[] twoSum = algorithmTwoSum.twoSum(nums, target);
        algorithmTwoSum.outputPrint(nums ,target ,twoSum);
        //[3,2,4] , 6
        nums = new int[]{3, 2, 4};
        target = 6;
        twoSum = algorithmTwoSum.twoSum(nums, target);
        algorithmTwoSum.outputPrint(nums ,target ,twoSum);
        //[3,3] , 6
        nums = new int[]{3, 3};
        target = 6;
        twoSum = algorithmTwoSum.twoSum(nums, target);
        algorithmTwoSum.outputPrint(nums ,target ,twoSum);
    }

    /*
 一个整数数组 nums
 一个整数目标值 target
 * 请你在nums中找出 “和 ”为目标值 "target"的那两个整数，并返回它们的数组下标。
  */
    public int[] twoSum(int[] nums, int target) {

        //方法1：使用数组并遍历
//        int tempSum;
//        int[] twoSum = new int[0];
//        for (int i = 0; i < nums.length - 1; i++) {
//            for (int j = i + 1; j < nums.length; j++) {
//                tempSum = nums[i] + nums[j];
//                if (target == tempSum) {
//                    twoSum = new int[]{i, j};
//                    return twoSum;
//                }
//            }
//        }
//        return twoSum;

        //方法2
//        int[] twoSum = new int[0];
//        HashMap<Integer, Integer> hashMap = new HashMap<>();
//        HashMap<Integer, Integer> originalMap = new HashMap<>();
//        for (int i = 0; i < nums.length; i++) {
//            originalMap.put(i, nums[i]);
//        }
//        for (int i = 0; i < nums.length; i++) {
//            hashMap.put(nums[i], i);
//        }
//
//        for (Map.Entry<Integer, Integer> map : originalMap.entrySet()) {
//            int value1 = map.getValue();
//            int index1 = map.getKey();
//
//            int value2 = target - value1;
//            Integer index2 = hashMap.get(value2);
//            if (index2 != null && index2.intValue()!=index1) {
//                if (index1 > index2) {
//                    twoSum = new int[]{index2, index1};
//                } else {
//                    twoSum = new int[]{index1, index2};
//                }
//
//            }
//        }

        //方法3
//        int[] twoSum = new int[0];
//        HashMap<Integer, Integer> hashMap = new HashMap<>();
//        for (int i = 0; i < nums.length; i++) {
//            hashMap.put(nums[i], i);
//        }
//        for (int i = 0; i < nums.length; i++) {
//            int key = target - nums[i];
//            Integer index = hashMap.get(key);
//            if (index != null && index != i) {
//                twoSum = new int[]{i, index};
//                break;
//            }
//        }


        //方法4
        int[] twoSum = new int[0];
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int key = target - nums[i];
            Integer index = hashMap.get(key);
            if (index != null && index != i) {
                twoSum = new int[]{index, i};
                break;
            }
            hashMap.put(nums[i], i);
        }
        return twoSum;
    }


    public void outputPrint(int[] nums , int target , int[] twoSum){

        System.out.println("原数组nums:" + Arrays.toString(nums) + ",target=" + target + " , 结果：" + Arrays.toString(twoSum));
    }

}
