package com.yuanyuan.day2;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * ClassName: LRUCache
 * Project: JavaSECode
 * Description: 基于LinkedHashMap实现LRU缓存
 *
 * @Author 圆圆
 * @Create 2025/10/30 18:47
 * @Version 1.0
 */
public class LRUCache<K ,V> extends LinkedHashMap<K , V> {
    private final int capacity;//容量

    //capacity: 指定容量
    public LRUCache(int capacity){
        // 指定容量、加载因子（默认0.75）、访问顺序
        super(capacity,0.75f,true);// accessOrder=true按访问顺序排列
        this.capacity = capacity;
    }

    //重写淘汰策略，当容量超过capacity时，触发删除操作
    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size()> capacity;// 超过容量时返回true，触发删除
    }

    //加锁保证线程安全
    @Override
    public synchronized V get(Object key) {
        return super.get(key);
    }

    @Override
    public synchronized V put(K key, V value) {
        return super.put(key, value);
    }

    public static void main(String[] args) {
        LRUCache<Integer,String> lruCache = new LRUCache<>(5);
        lruCache.put(1,"第1个");
        lruCache.put(2,"第2个");
        lruCache.put(3,"第3个");
        lruCache.put(4,"第4个");
        lruCache.put(5,"第5个");
        System.out.println(lruCache.entrySet());
        System.out.println(lruCache.keySet());

        String s = lruCache.get(3);
        System.out.println("访问了"+s+"后的结构："+lruCache.entrySet());


        s = lruCache.get(1);
        System.out.println("访问了"+s+"后的结构："+lruCache.entrySet());

        lruCache.put(6,"我是刚加入的");
        System.out.println(lruCache.entrySet());


    }


}
