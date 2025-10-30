package com.yuanyuan.day2;

import java.util.HashSet;

/**
 * ClassName: HashSetTest3
 * Project: JavaSECode
 * Description: 断点调试HashSet，查看红黑树转换变化
 *
 * @Author 圆圆
 * @Create 2025/10/29 17:09
 * @Version 1.0
 */
public class HashSetTest3 {
    public static void main(String[] args) {
        HashSet hashSet = new HashSet();

        for (int i = 1; i < 9; i++) {
            hashSet.add(new Fruit("水果"));
        }

        for (int i = 9; i < 17; i++) {
            hashSet.add(new Fruit("水果"));
        }
    }
}

class Fruit{
    private String name;

    public Fruit(String name){
        this.name = name;
    }

    @Override
    public int hashCode() {
        return 233;
    }
}
