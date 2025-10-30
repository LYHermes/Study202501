package com.yuanyuan.day2;

import java.util.HashMap;

/**
 * ClassName: HashMapTest2
 * Project: JavaSECode
 * Description: 断点调试HashMap，查看红黑树转换变化
 *
 * @Author 圆圆
 * @Create 2025/10/30 15:15
 * @Version 1.0
 */
public class HashMapTest2 {

    public static void main(String[] args) {
        HashMap hashMap = new HashMap();
        for (int i = 0; i < 12; i++) {
            hashMap.put(new Fruit2("小橘子"), i);
        }
        for (Object o : hashMap.entrySet()) {
            System.out.println(o);
        }

    }

}

class Fruit2 {

    String name;

    public Fruit2(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Fruit2{" + name + "}";
    }

    @Override
    public int hashCode() {
        return 400;
    }

}
