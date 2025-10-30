package com.yuanyuan.day2;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * ClassName: ListCompareTest
 * Project: JavaSECode
 * Description: 比较ArrayListList和LinkedList
 *
 * @Author 圆圆
 * @Create 2025/10/30 17:18
 * @Version 1.0
 */
public class ListCompareTest {
    public static void main(String[] args) {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        for (int i = 0; i < 100000; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        //随机访问测试
        long startTime = System.nanoTime();
        arrayList.get(50000);
        long endTime = System.nanoTime();
        System.out.println("ArrayList查询耗时："+(endTime-startTime)+"ns\t"+arrayList.size());

        long startTimeLinked = System.nanoTime();
        linkedList.get(50000);
        long endTimeLinked = System.nanoTime();
        System.out.println("LinkedList查询耗时："+(endTimeLinked-startTimeLinked)+"ns\t"+linkedList.size());

        //中间插入元素
        startTime = System.nanoTime();
        arrayList.add(50000,99999);
        endTime = System.nanoTime();
        System.out.println("ArrayList插入耗时："+(endTime-startTime)+"ns\t"+arrayList.size());//30200ns

        startTimeLinked = System.nanoTime();
        linkedList.add(50000,99999);//在通过索引进行中间插入时，LinkedList 定位位置的遍历成本远高于 ArrayList 移动元素的成本
        endTimeLinked = System.nanoTime();
        System.out.println("LinkedList插入耗时："+(endTimeLinked-startTimeLinked)+"ns\t"+linkedList.size());//546500ns

        startTime = System.nanoTime();
        arrayList.add(1000,99999);//76400ns
        endTime = System.nanoTime();
        System.out.println("ArrayList插入耗时："+(endTime-startTime)+"ns\t"+arrayList.size());

        startTimeLinked = System.nanoTime();
        linkedList.add(1000,99999);//30900ns
        endTimeLinked = System.nanoTime();
        System.out.println("LinkedList插入耗时："+(endTimeLinked-startTimeLinked)+"ns\t"+linkedList.size());

    }
}
