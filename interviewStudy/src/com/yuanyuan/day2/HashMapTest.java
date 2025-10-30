package com.yuanyuan.day2;

import java.util.HashMap;
import java.util.Map;

/**
 * ClassName: HashMapTest
 * Project: JavaSECode
 * Description: 断点调试HashMap，查看put流程
 *
 * @Author 圆圆
 * @Create 2025/10/29 21:52
 * @Version 1.0
 */
public class HashMapTest {

    public static void main(String[] args) {
        Map hashMap = new HashMap();

        hashMap.put("aabb", "第一个");
        hashMap.put("ccdd", "第二个");
        hashMap.put("aabb", "第三个");


        System.out.println(hashMap);
    }
}
