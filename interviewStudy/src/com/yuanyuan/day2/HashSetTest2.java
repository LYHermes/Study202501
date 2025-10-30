package com.yuanyuan.day2;

import java.util.HashSet;

/**
 * ClassName: HashSetTest2
 * Project: JavaSECode
 * Description: 断点调试HashSet，查看扩容情况
 *
 * @Author 圆圆
 * @Create 2025/10/29 16:38
 * @Version 1.0
 */
public class HashSetTest2 {
    public static void main(String[] args) {
        HashSet hashSet = new HashSet();

        for (int i = 0; i < 12; i++) {
            hashSet.add(i);
        }
        hashSet.add("这是hashSet第十三个元素");

        for (int i = 14; i < 25; i++) {
            hashSet.add(i);
        }
        hashSet.add("这是hashSet第二十五个元素");
    }
}
